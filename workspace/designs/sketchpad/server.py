#!/usr/bin/env python3
"""Local, USB-accessible sketchpad server."""

import json
import os
from pathlib import Path
import tempfile
import time
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer
from threading import Lock
from urllib.parse import urlparse

from openai_vision import AnalysisError, analyze

ROOT = Path(__file__).resolve().parent
DATA_DIR = Path(os.environ.get("XDG_DATA_HOME", Path.home() / ".local/share")) / "imgn8n-sketchpad"
DATA_FILE = DATA_DIR / "design.json"
LIMIT = 8 * 1024 * 1024
PORT = 8765


class Store:
    def __init__(self, path):
        self.path = path
        self.lock = Lock()
        self.state = {"revision": 0, "objects": [], "background": None}
        self.frame = None
        self.frame_updated = 0.0
        if path.exists():
            self.state = json.loads(path.read_text())
            self.validate(self.state)

    @staticmethod
    def validate(state):
        if (not isinstance(state, dict) or type(state.get("revision")) is not int
                or not isinstance(state.get("objects"), list)
                or not (state.get("background") is None
                        or isinstance(state.get("background"), str))):
            raise ValueError("Invalid design data")

    def update(self, proposal):
        self.validate(proposal)
        with self.lock:
            if proposal["revision"] != self.state["revision"]:
                return False
            proposal["revision"] += 1
            self.path.parent.mkdir(parents=True, exist_ok=True, mode=0o700)
            fd, name = tempfile.mkstemp(dir=self.path.parent, prefix=".design-")
            try:
                with os.fdopen(fd, "w") as out:
                    json.dump(proposal, out)
                    out.flush()
                    os.fsync(out.fileno())
                os.replace(name, self.path)
            finally:
                if os.path.exists(name):
                    os.unlink(name)
            self.state = proposal
            return True


STORE = Store(DATA_FILE)


class Handler(BaseHTTPRequestHandler):
    def respond(self, status, data, content_type="application/json"):
        self.send_response(status)
        self.send_header("Content-Type", content_type)
        self.send_header("Cache-Control", "no-store")
        self.send_header("X-Content-Type-Options", "nosniff")
        self.send_header("Content-Length", str(len(data)))
        self.end_headers()
        self.wfile.write(data)

    def send_json(self, status, value):
        self.respond(status, json.dumps(value).encode())

    def do_GET(self):
        path = urlparse(self.path).path
        if path == "/api/state":
            with STORE.lock:
                self.send_json(200, STORE.state)
        elif path == "/api/frame":
            with STORE.lock:
                current = STORE.frame if time.monotonic() - STORE.frame_updated < 5 else None
                self.send_json(200, {"frame": current})
        elif path in ("/", "/app.js", "/style.css"):
            file = ROOT / ("index.html" if path == "/" else path[1:])
            kind = {"/": "text/html; charset=utf-8", "/app.js": "text/javascript; charset=utf-8",
                    "/style.css": "text/css; charset=utf-8"}[path]
            self.respond(200, file.read_bytes(), kind)
        else:
            self.send_error(404)

    def do_POST(self):
        origin = self.headers.get("Origin", "")
        if origin not in (f"http://localhost:{PORT}", f"http://127.0.0.1:{PORT}"):
            self.send_error(403, "Local sketchpad origin required")
            return
        try:
            length = int(self.headers.get("Content-Length", "0"))
            if length <= 0 or length > LIMIT:
                self.send_error(413, "Request too large")
                return
            data = json.loads(self.rfile.read(length))
            if self.path == "/api/state":
                if not STORE.update(data):
                    self.send_json(409, {"error": "Design changed on another screen"})
                    return
            elif self.path == "/api/frame":
                frame = data.get("frame")
                if frame is not None and (not isinstance(frame, str)
                                          or not frame.startswith("data:image/jpeg;base64,")):
                    raise ValueError("Invalid camera frame")
                with STORE.lock:
                    STORE.frame = frame
                    STORE.frame_updated = time.monotonic()
            elif self.path == "/api/analyze":
                self.send_json(200, {"objects": analyze(data.get("image"))})
                return
            else:
                self.send_error(404)
                return
            self.send_json(200, {"ok": True})
        except (ValueError, TypeError, json.JSONDecodeError) as error:
            self.send_json(400, {"error": str(error)})
        except OSError as error:
            self.send_json(500, {"error": f"Could not save design: {error}"})
        except AnalysisError as error:
            self.send_json(502, {"error": str(error)})


if __name__ == "__main__":
    print(f"Sketchpad: http://127.0.0.1:{PORT}", flush=True)
    ThreadingHTTPServer(("127.0.0.1", PORT), Handler).serve_forever()
