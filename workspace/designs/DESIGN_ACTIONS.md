# IMGN8N Design Actions

Use this list to revisit design choices and find the files to edit. Add a dated
entry whenever a design decision or implementation changes; distinguish ideas
from approved decisions and verified behavior.

## Current direction

- **First task:** Find and launch an app on the Moto.
- **Character:** A cube-inspired assistant; its detailed appearance and
  interactions still need design.
- **Prototype scope:** App search and launching, theme choice, and a basic
  character presence.
- **Source:** [Android launcher roadmap](../../os/IMGN8N/00_ADMIN/Roadmaps/IMGN8N_Android_Launcher_Roadmap_v1.0.md).
  Its current changes are uncommitted.

## Action list

| Action | Status | Edit or review |
| --- | --- | --- |
| Review the existing home screen and cube assistant together | Ready | [Home screen code](../../launcher/app/src/main/kotlin/com/imgn8/launcher/ui/main/MainScreen.kt); [text labels](../../launcher/app/src/main/res/values/strings.xml) |
| Choose the cube's appearance, personality, and first interaction | Needs owner decision | Add sketches in this folder; update the roadmap when approved |
| Choose home-screen layout and familiar launcher basics | Needs owner decision | [Roadmap](../../os/IMGN8N/00_ADMIN/Roadmaps/IMGN8N_Android_Launcher_Roadmap_v1.0.md); [home screen code](../../launcher/app/src/main/kotlin/com/imgn8/launcher/ui/main/MainScreen.kt) |
| Review light, dark, and system theme behavior | Ready | [Theme code](../../launcher/app/src/main/kotlin/com/imgn8/launcher/ui/theme/Theme.kt); [preferences](../../launcher/app/src/main/kotlin/com/imgn8/launcher/data/PreferencesRepository.kt) |
| Decide whether profile selection belongs in the first prototype | Needs owner decision | [Phase 2 proposal](../../QUICK_START_PHASE2.md) |
| Create a Moto-camera / REVVL editing sketchpad | Prototype; OpenAI suggestions require API setup and validation | [Sketchpad prototype](sketchpad/README.md) |
| Test the selected design on the Moto | Awaiting owner approval and build setup | [Android tests](../../launcher/app/src/androidTest/kotlin/com/imgn8/launcher/ui/main/MainScreenTest.kt) |

## Change history

| Date | Change | Status and location |
| --- | --- | --- |
| 2026-12-05 | Created this design action list to make decisions and edits traceable. | This file |
| 2026-12-05 | Began a local sketchpad with Moto camera capture and REVVL editing; photos remain tracing references. | [Sketchpad](sketchpad/README.md); AI recognition not implemented |
| 2026-12-05 | Added opt-in ChatGPT shape suggestions for a saved photo, with review before applying. | [Sketchpad](sketchpad/README.md); requires an OpenAI API key |
| Before 2026-12-05 | Cube assistant, app-search shortcut, and roadmap direction are present in the working tree. | Existing uncommitted work; not verified on a device in this session. See the roadmap and home screen links above. |

## How to record a change

Add a row with the date, what changed, whether it is proposed or approved, and
links to the editable design files and affected code. Keep prior entries so
earlier choices can be revisited. Use Git history for committed versions.
