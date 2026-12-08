import json
import io
import os
import tempfile
import unittest
from pathlib import Path
from unittest.mock import patch

from openai_vision import AnalysisError, analyze, extract_shapes
from server import Store


class StoreTest(unittest.TestCase):
    def test_saves_and_reloads_design(self):
        with tempfile.TemporaryDirectory() as directory:
            path = Path(directory) / "design.json"
            store = Store(path)
            self.assertTrue(store.update({
                "revision": 0, "objects": [{"type": "rect", "x": 1}],
                "background": None,
            }))
            self.assertEqual(1, Store(path).state["revision"])
            self.assertEqual([{"type": "rect", "x": 1}], json.loads(path.read_text())["objects"])
            self.assertEqual(0o600, path.stat().st_mode & 0o777)

    def test_stale_edit_does_not_overwrite_newer_work(self):
        with tempfile.TemporaryDirectory() as directory:
            store = Store(Path(directory) / "design.json")
            self.assertTrue(store.update({"revision": 0, "objects": [1], "background": None}))
            self.assertFalse(store.update({"revision": 0, "objects": [2], "background": None}))
            self.assertEqual([1], store.state["objects"])

    def test_save_failure_does_not_change_live_state(self):
        with tempfile.TemporaryDirectory() as directory:
            store = Store(Path(directory) / "design.json")
            with patch("server.os.replace", side_effect=OSError("disk error")):
                with self.assertRaises(OSError):
                    store.update({"revision": 0, "objects": [1], "background": None})
            self.assertEqual(0, store.state["revision"])
            self.assertEqual([], list(Path(directory).iterdir()))


def response(shapes):
    return {"status": "completed", "output": [{
        "type": "message",
        "content": [{"type": "output_text", "text": json.dumps({"shapes": shapes})}],
    }]}


class AnalysisTest(unittest.TestCase):
    def test_analysis_sends_only_selected_image_and_returns_editable_shapes(self):
        body = response([
            {"kind": "rectangle", "points": [{"x": 10, "y": 20}, {"x": 60, "y": 90}]},
            {"kind": "path", "points": [{"x": 5, "y": 6}, {"x": 7, "y": 8}]},
        ])
        image = "data:image/jpeg;base64," + "YWJj"
        with patch.dict(os.environ, {"OPENAI_API_KEY": "test-key"}), \
                patch("openai_vision.urlopen") as mock_urlopen:
            mock_urlopen.return_value.__enter__.return_value = io.BytesIO(json.dumps(body).encode())
            objects = analyze(image)
        request = mock_urlopen.call_args.args[0]
        payload = json.loads(request.data)
        self.assertFalse(payload["store"])
        self.assertEqual(image, payload["input"][0]["content"][1]["image_url"])
        self.assertEqual(["rect", "pen"], [item["type"] for item in objects])
        self.assertEqual((50, 70), (objects[0]["w"], objects[0]["h"]))

    def test_invalid_or_incomplete_suggestions_are_rejected(self):
        invalid = response([{"kind": "ellipse", "points": [{"x": 1, "y": 2}, {"x": 1001, "y": 4}]}])
        with self.assertRaises(AnalysisError):
            extract_shapes(invalid)
        with self.assertRaises(AnalysisError):
            extract_shapes({"status": "incomplete", "output": []})
        with self.assertRaises(AnalysisError):
            extract_shapes({"status": "completed", "output": [{
                "type": "message", "content": [{"type": "refusal", "refusal": "No"}],
            }]})

    def test_missing_key_never_sends_image(self):
        with patch.dict(os.environ, {}, clear=True), patch("openai_vision.urlopen") as mock_urlopen:
            with self.assertRaises(AnalysisError):
                analyze("data:image/jpeg;base64,YWJj")
            mock_urlopen.assert_not_called()


if __name__ == "__main__":
    unittest.main()
