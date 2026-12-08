# IMGN8N project handoff

Read this alongside the [Android roadmap](../os/IMGN8N/00_ADMIN/Roadmaps/IMGN8N_Android_Launcher_Roadmap_v1.0.md)
and [design actions](designs/DESIGN_ACTIONS.md) when starting a session.

## Current direction

- The first Android prototype is a launcher, not a replacement operating
  system. The Moto is the first test device; finding and launching apps is
  the first task. A cube-inspired assistant is part of the design.
- The weekly focus is [engineering Monday and Tuesday, design and editing
  Wednesday through Friday](WEEKLY_SCHEDULE.md).
- A separate discussion explored a longer-term vision of "diversity through
  availability", alternative services and broad device support. These are
  ideas for review, not approved implementation scope. Banking compatibility,
  security services and custom OS capabilities need separate validation.

## What is available

- `launcher/` contains Android launcher source. The cube assistant and theme
  changes have not been built or tested from the current source on the Moto.
- On December 6, 2026, the older installed Moto build passed two screen tests;
  its app search found Settings, and a manual selection opened Calculator.
  Those results do not verify the newer source or the cube assistant.
- [The sketchpad](designs/sketchpad/README.md) is a local prototype for Moto
  camera capture and REVVL editing, with optional, user-confirmed OpenAI
  suggestions. It does not update launcher code or connect live to Krita.
  Connecting it to the existing Krita Moto design workspace remains future
  work.
- Java and the Android SDK were unavailable when current-source tests were
  attempted. The owner approved setup, but installation was interrupted.
  Device tests and launching the app require owner approval; never change the
  default launcher without explicit approval.

## Working across devices and sessions

1. Before editing, fetch the latest changes and check the branch and working
   tree. Integrate changes from other work carefully; do not overwrite them.
2. Save decisions and project progress in repository files. A chat session
   does not automatically transfer its history or edits to other sessions.
3. Commit and push reviewed project changes at a stopping point, then pull
   them on the next device. GitHub does not automatically sync uncommitted
   files. Resolve conflicts before continuing; do not force-push.
4. The repository is public. Do not commit credentials, private photos or
   saved sketches. The local Krita Moto template, sketchpad design data,
   device services and desktop shortcuts are outside this repository and are
   not included in Git sync.

Use VS Code or GitHub's browser editor to open the repository files. Browser
editing does not itself provide the Android SDK or run device tests. ChatGPT
or another tool can use the repository only if given its own authorized access;
GitHub does not automatically connect or sync every chat.
