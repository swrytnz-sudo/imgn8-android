# Local sketchpad prototype

Run `python3 server.py` from this folder on the ASUS. The server listens only
on `127.0.0.1:8765` and stores the current design in
`~/.local/share/imgn8n-sketchpad/design.json` (or `$XDG_DATA_HOME`).
Back up this file if the design must be retained. No cloud service is used.

Use USB debugging and an authorized ADB connection, then forward just this
port for each device (replace each serial with the device's serial from
`adb devices -l`):

```sh
adb -s MOTO_SERIAL reverse tcp:8765 tcp:8765
adb -s REVVL_SERIAL reverse tcp:8765 tcp:8765
```

Open `http://127.0.0.1:8765/?view=camera` on the Moto, the base address on
the REVVL, and `http://127.0.0.1:8765/?view=display` on the ASUS monitor.
Grant camera permission on the Moto and tap **Start camera**. Tap **Capture
sketch** to save a still; the live feed is temporary. On the REVVL, draw,
create rectangles and ovals, or select and move marks. Undo applies to edits
made in the current browser session. The monitor view is read-only.

## ChatGPT shape suggestions

The editor can send the **saved photo** to OpenAI using the Responses API and
`gpt-4.1-mini`. Each request requires confirmation, may incur API charges, and
sends the photo off the ASUS. Do not send sensitive material. Live video and
existing editable marks are not sent. ChatGPT subscriptions and API billing
are separate. The request sets `store: false`; OpenAI's API data policies still
apply.

Start the server with `OPENAI_API_KEY` set in its environment; never put the
key in the repository or paste it into chat. For the currently running
`imgn8n-sketchpad` user service, enter the following in a private ASUS
terminal and type the API key when prompted (it will not echo):

```bash
read -rs -p "OpenAI API key: " OPENAI_API_KEY
echo
export OPENAI_API_KEY
systemctl --user import-environment OPENAI_API_KEY
systemctl --user restart imgn8n-sketchpad.service
systemctl --user unset-environment OPENAI_API_KEY
unset OPENAI_API_KEY
```

The key remains in the running server's environment, not the repository; it
must be supplied again after the server is restarted. Other processes running
as the same user may be able to inspect process environments.

Capture a photo, then choose
**Suggest shapes with ChatGPT**. Review the dashed suggestions and choose
**Add shapes** or **Discard**. The original photo remains, and adding shapes
can be undone in the current editor session. Suggestions are approximate;
unsupported details may need manual tracing. The feature does not update
launcher code or automatically analyze video.

Input edits sync
between views, but a simultaneous conflicting edit is rejected rather than
merged. Camera access and background behavior depend on the Android browser;
keep the Moto camera page open. This prototype does not replace MouseDroid or
modify other ADB forwarding rules.

Run focused tests with `python3 -m unittest -v test_server.py`.
