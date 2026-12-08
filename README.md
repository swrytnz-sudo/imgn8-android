# IMGN8N Android Launcher

This repository contains the native Android launcher project and the selected product-planning and AI handoff documents. The preserved Windows implementation is not part of this repository.

## Project layout

- `launcher/` - Kotlin and Jetpack Compose Android application.
- `os/IMGN8N/00_ADMIN/Roadmaps/` - Android product roadmap and working development schedule.
- `os/DATA.IMGN/Inbox/CopilotBridge/PDFHandoffs/` - Current reverse-split task handoff packet.

## Build

Open `launcher/` in Android Studio and configure a local Android SDK. The project-specific `local.properties` file is machine-local and must not be committed.

From Windows PowerShell, run the unit tests with:

```powershell
.\gradlew.bat testDebugUnitTest
```

Device tests and launching the app on the Moto require the owner's approval. This repository does not imply that IMGN8N is the default Home app.

## Planning

- [Current project handoff and cross-device workflow](workspace/PROJECT_HANDOFF.md)
- [Android launcher roadmap](os/IMGN8N/00_ADMIN/Roadmaps/IMGN8N_Android_Launcher_Roadmap_v1.0.md)
- [Android development schedule](os/IMGN8N/00_ADMIN/Roadmaps/IMGN8N_Android_Development_Schedule_v1.1.md)
- [Reverse-split handoff](os/DATA.IMGN/Inbox/CopilotBridge/PDFHandoffs/20261115-202115-android-split/HANDOFF.md)
