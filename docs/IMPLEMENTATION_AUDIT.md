# IMGN8N Android Launcher Implementation Audit

**Date:** 2026-12-08
**Status:** Current source audit; build and device verification pending
**Related:** [Master Dossier](../IMGN8N_Plan_Archive.md), [Roadmap](os/IMGN8N/00_ADMIN/Roadmaps/IMGN8N_Android_Launcher_Roadmap_v1.0.md)

## Mission Alignment

**Core Purpose:** Diversity and Availability  
**Tagline:** Everyone has an IMGN8N

IMGN8N is a cloud-connected Android launcher focused on device freedom, customization, compatibility, trust, and user ownership.

## Current Implementation Status

### ✓ Completed (Baseline)
- **Build system:** Gradle + Kotlin + Jetpack Compose configured for Android 36 (API level)
- **Minimum SDK:** 26 (Android 8.0); Target: 36
- **Home screen:** Compose canvas with app title, theme control, and cube assistant
- **App drawer:** Searchable lazy list of installed apps filtered by label
- **App launch:** Intent-based launch with error handling (unavailable/blocked feedback)
- **Theme preferences:** LIGHT/DARK/SYSTEM modes are persisted locally with Preferences DataStore
- **UI framework:** Material Design 3 with light/dark theme support and dynamic color on Android 12+
- **Tests:** Search, preference-model, and UI test sources are present; current-source test results are unverified
- **Device verification:** A prior build was tested on the Moto; that does not verify the current source

### ⏳ Pending Product Decisions
1. **First user profile** — Creator, Student, Gamer, Entrepreneur, Parent, or Minimalist
2. **Core phone job** — One everyday task IMGN8N will improve
3. **Character & personality** — Visual identity and guidance role
4. **First-release scope** — Essential launcher basics vs. extended features
5. **Privacy & data model** — What launcher stores, where, and for how long
6. **Distribution path** — Private sideload vs. public app store

### ⏳ Deferred (Gated by Product Approval)
- **Cloud identity layer** — IMGN8N account, settings sync, backup
- **Theming system expansion** — Seasonal colorways (Carbon Ghost, Crimson Pulse, etc.)
- **Safety network** — Caller ID, spam blocking, malware detection, phishing protection
- **Curated app ecosystem** — F-Droid, GitHub Releases, direct developer submissions
- **Hardware freedom** — Extended device testing and optimization

## Architecture

### File Organization
```
launcher/                          # Android application (Gradle)
├── app/
│   ├── src/main/kotlin/          # Compose UI + app launch logic
│   ├── src/test/kotlin/          # Unit tests (search filtering)
│   ├── src/androidTest/kotlin/   # Device tests (UI interactions)
│   └── src/main/res/             # Resources (colors, strings, icons, theme XML)
└── gradle/                        # Gradle wrapper + version catalog

docs/                             # Documentation (this phase)
├── IMPLEMENTATION_AUDIT.md       # This file
├── diagrams/                     # Architecture, flow diagrams
├── design/                       # UI mockups, style guides
└── build/                        # Build notes, release checklists

os/IMGN8N/00_ADMIN/Roadmaps/      # Planning & schedules (preserved)
├── IMGN8N_Android_Launcher_Roadmap_v1.0.md
└── IMGN8N_Android_Development_Schedule_v1.1.md

os/DATA.IMGN/Inbox/CopilotBridge/ # Handoff packets (preserved)
└── PDFHandoffs/20261115-202115-android-split/
```

### Core Components

| Component | Location | Purpose |
|-----------|----------|---------|
| **MainActivity** | `launcher/app/src/main/kotlin/com/imgn8/launcher/MainActivity.kt` | Launcher entry point; loads apps on resume; handles app launch intents |
| **LauncherScreen** | `launcher/app/src/main/kotlin/com/imgn8/launcher/ui/main/MainScreen.kt` | Compose UI: home canvas + app drawer; manages state |
| **LaunchableApp** | `launcher/app/src/main/kotlin/com/imgn8/launcher/LaunchableApp.kt` | Data model: app label, package name, activity name |
| **Theme** | `launcher/app/src/main/kotlin/com/imgn8/launcher/ui/theme/Theme.kt` | Material Design 3 light/dark + dynamic color support |
| **Colors** | `launcher/app/src/main/kotlin/com/imgn8/launcher/ui/theme/Color.kt` | Partial IMGN8N color palette (primary, secondary, tertiary) |

### Key Behaviors

1. **Home Canvas:** Displays app title centered; button to open app drawer
2. **App Drawer:** Keyboard search field + filtered list of installed apps
3. **Search:** Case-insensitive label matching; empty string returns all apps
4. **App Launch:** Attempts to start app via ACTION_MAIN + category LAUNCHER
5. **Error Handling:** Toast notifications for unavailable or permission-blocked apps
6. **Lifecycle:** Reloads app list on resume (reflects system changes)

## Known Limitations & Risks

### UI/UX
- Home canvas is sparse and minimal; lacks visual personality or character
- Text-only app list; no icons or visual differentiation
- No sorting or categorization beyond alphabetical
- Search lacks visual feedback (no "no matches" count or result grouping)
- Empty state message is plain text, not character-driven

### Accessibility
- Screen-reader support not validated
- Touch target sizes not explicitly verified
- No explicit focus management or keyboard navigation testing
- Color contrast not measured against WCAG standards

### Device Compatibility
- Tested on Moto only; broader device behavior unverified
- Rotation, screen sizes, and form factors not systematically tested
- No testing on devices with notches, punch-holes, or gesture navigation

### Functionality
- App launch errors are generic; no retry or troubleshooting guidance
- No app pinning, favorites, or custom ordering
- No settings panel (beyond system theme)
- No integration with Google Play, microG, or alternative app sources
- Theme mode is persisted locally; app list order and favorites are not persisted

### Security & Privacy
- Only theme preferences currently use local storage; the app list lives in memory
- No authentication or encryption; not multi-user aware
- No privacy boundaries or permission auditing
- Cloud sync and account system not yet designed

## Next Steps: Verify Foundation, Then Product-Gated Identity

### Task 1 — Verify Current Source
Theme persistence is implemented in `LauncherPreferences` and `PreferencesRepository`, and the home screen exposes a three-mode theme control. The existing `LauncherPreferencesTest` checks model defaults and construction, but does not test DataStore save/restore.

Before treating the foundation as verified:
- Configure Java 17 and the Android SDK, then build and run the current unit tests
- Add or run a repository-level test that verifies theme preference persistence
- Verify the current app on the Moto only with owner approval; do not change the default Home app without explicit approval

The current-source build and device verification were not complete according to `workspace/PROJECT_HANDOFF.md`.

### Task 2 — IMGN8N Identity Data Model
**Goal:** Sketch the cloud identity structure without backend implementation  
**Scope:**
- Define `IMGNIdentity` data class (ID, display name, avatar, theme preference, app list order)
- Create interface for future cloud sync (not implemented; documented as deferred)
- Add documentation in `docs/design/CLOUD_IDENTITY.md`
- Label as Phase 2 work; block until product decisions are made

**Files to create:**
- `launcher/app/src/main/kotlin/com/imgn8/launcher/data/IMGNIdentity.kt` (interface + placeholder)
- `docs/design/CLOUD_IDENTITY.md` (specification)

## Decision Points for Owner

Before broad feature work:
1. **Which user profile is first?** (Creator, Student, Gamer, Entrepreneur, Parent, Minimalist)
2. **What is the primary phone job?** (e.g., "find and launch any installed app," "quick access to banking," "gaming on this device")
3. **Character presence?** Should IMGN8N have a mascot, voice, or personality that guides the user?
4. **Data privacy model?** What is acceptable to store locally vs. cloud? (Theme, app list order, backups, etc.)
5. **First release exclusions?** What features are intentionally NOT in the first version?

## Related Documents
- **[Master Dossier](../IMGN8N_Plan_Archive.md)** — Full product vision and pillars
- **[Android Launcher Roadmap](os/IMGN8N/00_ADMIN/Roadmaps/IMGN8N_Android_Launcher_Roadmap_v1.0.md)** — Detailed stages and exit evidence
- **[Development Schedule](os/IMGN8N/00_ADMIN/Roadmaps/IMGN8N_Android_Development_Schedule_v1.1.md)** — 8-week split task plan
- **[Reverse-Split Handoff](os/DATA.IMGN/Inbox/CopilotBridge/PDFHandoffs/20261115-202115-android-split/HANDOFF.md)** — Task descriptions and blockers

## Glossary

| Term | Definition |
|------|-----------|
| **Launcher** | Home app; replaces Android's default home screen |
| **App Drawer** | List of installed apps available for launch |
| **Home Canvas** | Main screen shown when launcher starts; not an app drawer |
| **Intent** | Android message to perform an action (launch, open, etc.) |
| **Compose** | Modern Android UI toolkit (declarative, Kotlin-based) |
| **Material Design 3** | Google's design system; includes theme, colors, typography |
| **Rendezvous Server** | RustDesk-style remote connection registry (future feature) |
| **microG** | Open-source implementation of Google Play Services |
| **F-Droid** | Open-source Android app store/repository |

---

**Next checkpoint:** Verify the current launcher source and theme persistence. Keep identity and profile work gated on the owner product decisions listed above.
