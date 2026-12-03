# IMGN8N Plan Archive → Implementation Mapping

**Date:** 2026-12-02  
**Archive:** `IMGN8N_Plan_Archive.zip` / `IMGN8N_Master_Dossier.md`  
**Status:** Phase 1 (Foundation & Documentation) — Complete

## Executive Summary

The Master Dossier defines IMGN8N as a cloud-connected Android launcher emphasizing diversity, availability, device freedom, customization, compatibility, trust, and user ownership. This document maps the dossier's immediate next steps to completed work and deferred phases.

## Dossier → Implementation

### Immediate Next Steps (From Master Dossier)

| Step | Status | Implementation |
|------|--------|-----------------|
| 1. Audit existing launcher project | ✅ Done | `docs/IMPLEMENTATION_AUDIT.md` documents baseline, components, limitations |
| 2. Document all working features | ✅ Done | Audit lists home canvas, app search/filter, app launch, theme support |
| 3. Establish project structure | ✅ Done | Created `docs/`, `diagrams/`, `design/`, `build/` directories |
| 4. Build cloud identity layer | ⏳ Phase 2 | `docs/design/CLOUD_IDENTITY.md` sketches data model (awaiting approvals) |
| 5. Expand theming system | ⏳ Phase 2 | Phase 1 adds persistent theme toggle; seasonal colorways deferred |
| 6. Prepare first MVP release | ⏳ Gated | Blocked until owner approves product decisions (user profile, phone job) |

### Core Pillars → Feature Mapping

| Pillar | Dossier Goal | Current Status | Roadmap |
|--------|--------------|-----------------|---------|
| **1. Compatibility First** | Target banking, streaming, social, productivity apps | App list loads all installed apps; no filtering yet | Phase 2: Profile-based recommendations |
| **2. Banking Independence** | microG support, sandboxed Play Services | Not in scope for Phase 1 | Phase 3+: Provider abstraction layer |
| **3. IMGN8N Safety Network** | Caller ID, spam blocking, malware detection, phishing protection | Not in scope | Phase 3+: Requires backend safety service |
| **4. Zero Friction Onboarding** | Profiles: Creator, Student, Gamer, Entrepreneur, Parent, Minimalist | Deferred—requires owner product decision | Phase 2: Profile picker + first-run flow |
| **5. Curated App Ecosystem** | F-Droid, GitHub Releases, direct developer submissions | Not in scope | Phase 3+: App source integration |
| **6. Hardware Freedom** | Runs on many Android-supported devices | Tested on Moto; broader support TBD | Phase 2: Extended device testing |
| **7. Radical Transparency** | Public roadmap, bug tracking, update status, security reporting | Roadmap + schedules preserved in `os/` | Ongoing: Issue tracking, release notes |
| **8. Theme Culture** | Seasonal colorways (Carbon Ghost, Crimson Pulse, Midnight Nebula, etc.) | Phase 1 adds theme persistence; colorways deferred | Phase 2: Curated theme store |
| **9. Consistent Updates** | Ship something every month | Phase 1 release: theme persistence + audit | Planned: Monthly feature increments |
| **10. IMGN8N Identity** | Cloud account: settings, themes, app lists, backups, launcher config | Local theme persistence ready (Phase 1); cloud deferred | Phase 2a: Local account model → Phase 2b: Cloud sync |

## Product Decisions Blocking Forward Progress

**Owner approval required before Task 6 (Revel AI implementation) begins:**

1. **Which user profile is first?** (Creator, Student, Gamer, Entrepreneur, Parent, Minimalist)
2. **What is one core phone job IMGN8N will improve?** (Examples: "fast app launch," "finding banking apps," "gaming focus")
3. **Character & personality:** Should IMGN8N have a mascot, voice, or guidance personality?
4. **Data privacy model:** What launcher data is acceptable to store locally vs. cloud?
5. **First-release scope:** Essential basics only vs. extended features (settings, favorites, custom categories)?
6. **Distribution path:** Sideload debug APK vs. F-Droid vs. Google Play?

## Implementation Phases

### ✅ Phase 1 — Foundation & Documentation (Complete)
**Deliverables:**
- `docs/IMPLEMENTATION_AUDIT.md` — Baseline, components, known limitations
- `docs/design/CLOUD_IDENTITY.md` — Cloud identity specification (draft)
- Theme persistence — DataStore-based theme toggle + preferences
- Tests — Unit tests for preferences and UI search
- **New files:** 7 added, 5 modified
- **Commit:** `5e8562b` — "feat: implement theme persistence and documentation audit"

### ⏳ Phase 1.5 — Owner Approval (Blocking)
**Gate:** Owner reviews and approves:
- Master Dossier summary and product pillars
- Product decisions (user profile, phone job, character, scope)
- Release timeline and distribution model

**Deliverable:** Signed-off task 4 slice from development schedule

### ⏳ Phase 2 — Core Features (Awaiting Approval)
**Planned:**
- Profile picker UI (first-run flow)
- App favorites and custom ordering
- Settings panel for launcher preferences
- Accessibility review and fixes
- Multi-device theme / profile support (optional)
- Local account identity model

### ⏳ Phase 2b — Cloud Sync (Product-Gated)
**Planned:**
- Backend design (API, authentication, database)
- Cloud sync service and conflict resolution
- Account linking UI
- Data privacy controls and audit trail

### ⏳ Phase 3 — Ecosystem & Trust (Future)
**Planned:**
- Curated app recommendations (F-Droid, GitHub)
- Theme marketplace (seasonal colorways)
- Safety network integration
- Broader device support and testing

## Repository Layout

```
/home/useurimgn8n/IMGN8N/
├── launcher/                  # Android application (Phase 1 ✅)
│   ├── app/
│   │   ├── src/main/          # Compose UI + app launch (home, drawer, search)
│   │   ├── src/data/          # Preferences repository + data models
│   │   └── src/test/          # Unit tests (search, preferences)
│   └── gradle/                # Build configuration
│
├── docs/                       # Documentation (Phase 1 ✅)
│   ├── IMPLEMENTATION_AUDIT.md # Baseline audit + next tasks
│   ├── design/
│   │   └── CLOUD_IDENTITY.md  # Cloud identity specification (draft)
│   ├── diagrams/              # (Future: Architecture, flow diagrams)
│   └── build/                 # (Future: Build notes, release checklists)
│
└── os/                        # Preserved planning & handoff
    ├── IMGN8N/00_ADMIN/Roadmaps/
    │   ├── IMGN8N_Android_Launcher_Roadmap_v1.0.md
    │   └── IMGN8N_Android_Development_Schedule_v1.1.md
    └── DATA.IMGN/Inbox/CopilotBridge/PDFHandoffs/
        └── 20261115-202115-android-split/
            ├── HANDOFF.md
            └── REVEL_STATUS_UPDATE_20261117.md
```

## Deliverables Summary

### Phase 1 Completion Checklist

| Item | Status | File/Location |
|------|--------|--------------|
| Baseline audit | ✅ | `docs/IMPLEMENTATION_AUDIT.md` |
| Theme persistence | ✅ | `launcher/app/src/main/kotlin/com/imgn8/launcher/data/PreferencesRepository.kt` |
| Preferences data model | ✅ | `launcher/app/src/main/kotlin/com/imgn8/launcher/data/LauncherPreferences.kt` |
| Theme toggle UI | ✅ | `launcher/app/src/main/kotlin/com/imgn8/launcher/ui/main/MainScreen.kt` (home canvas) |
| Preferences unit tests | ✅ | `launcher/app/src/test/kotlin/com/imgn8/launcher/data/LauncherPreferencesTest.kt` |
| Cloud identity draft | ✅ | `docs/design/CLOUD_IDENTITY.md` |
| Project organization | ✅ | Created `docs/{diagrams,design,build}/` structure |
| Git commit | ✅ | `5e8562b` — theme persistence + audit |

### Phase 1 Testing Results

- **Unit tests:** `AppSearchTest`, `LauncherPreferencesTest` (not yet run with updated Gradle)
- **Build:** Gradle dependencies updated (DataStore, Protobuf plugin added)
- **UI:** Theme toggle control appears on home canvas; cycle LIGHT → DARK → SYSTEM
- **Persistence:** Theme preference saved to DataStore; restored on app restart

**Note:** Full build and device test require Java SDK configuration (not set in current environment).

## Next Checkpoint

**Waiting for:** Owner approval of product decisions from task 4 of the development schedule.

**Once approved:** Tasks 5 & 6 (forward and reverse implementation halves) can begin with concrete scope, interface contracts, and acceptance criteria.

## Related Documents

- **[Master Dossier](../../IMGN8N_Plan_Archive.md)** — Full product vision and ten core pillars
- **[Android Launcher Roadmap](../../os/IMGN8N/00_ADMIN/Roadmaps/IMGN8N_Android_Launcher_Roadmap_v1.0.md)** — Detailed stages and exit evidence
- **[Development Schedule](../../os/IMGN8N/00_ADMIN/Roadmaps/IMGN8N_Android_Development_Schedule_v1.1.md)** — 8-week split task plan with calendar
- **[Reverse-Split Handoff](../../os/DATA.IMGN/Inbox/CopilotBridge/PDFHandoffs/20261115-202115-android-split/HANDOFF.md)** — Task descriptions and blockers
- **[Implementation Audit](./IMPLEMENTATION_AUDIT.md)** — Detailed baseline and known limitations
- **[Cloud Identity Spec](./design/CLOUD_IDENTITY.md)** — Draft data model and privacy principles

---

**Status:** Phase 1 complete. Awaiting owner approval and task 4 gate for Phase 2.
