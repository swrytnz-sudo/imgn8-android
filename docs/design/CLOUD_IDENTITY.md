# IMGN8N Cloud Identity — Design & Specification

**Status:** Phase 2 (Deferred — blocked by product decisions)  
**Version:** 0.1-draft  
**Related:** [Master Dossier](../../IMGN8N_Plan_Archive.md), [Implementation Audit](../IMPLEMENTATION_AUDIT.md)

## Overview

The IMGN8N Cloud Identity layer provides a unified account and sync mechanism for user data, app lists, theme preferences, and device-linked settings. This document sketches the data model and integration approach; implementation is deferred until product and privacy decisions are approved.

## Why Cloud Identity

From the Master Dossier:

> **Pillar 10: IMGN8N Identity**  
> Cloud account storing settings, themes, app lists, backups, and launcher configuration.

The cloud identity system serves three goals:
1. **Continuity** — User can restore launcher state on a new device or fresh install
2. **Personalization** — Each profile stores theme, app categories, favorites, and app order
3. **Trust** — User controls what data is stored and can audit or delete it at any time

## Data Model (Draft)

### IMGNIdentity

Represents a single IMGN8N user account and linked device profiles.

```kotlin
data class IMGNIdentity(
  val id: String,                           // Unique account ID (UUID or hash)
  val displayName: String,                   // User's chosen display name
  val email: String?,                        // Optional email for recovery
  val avatar: String?,                       // Optional avatar URL
  val created: Long,                         // Timestamp (milliseconds)
  val profiles: Map<String, DeviceProfile>,  // Device-linked profiles
)

data class DeviceProfile(
  val deviceId: String,                     // Device identifier (Android ID or hash)
  val deviceName: String,                   // User-facing device name
  val themeMode: ThemeMode,                 // Persisted theme preference
  val appOrder: List<String>,               // Ordered package names (favorites)
  val hiddenApps: Set<String>,              // Package names hidden from app drawer
  val lastModified: Long,                   // Last change timestamp
)
```

### Storage Locations

**Local (Device):**
- Theme preference: `SharedPreferences` or `DataStore` (implemented in Phase 1)
- App order: Future—DataStore serialization
- Hidden apps: Future—DataStore serialization

**Remote (Cloud):**
- Full identity profile: IMGN8N backend (server not yet designed or deployed)
- Encryption: TBD—end-to-end or server-side?
- Sync policy: Push on change, pull on app start, manual sync button

## Privacy & Trust Model (Draft)

**Non-negotiable principles:**

1. **User owns their data.** Cloud storage is optional; local-only operation must work.
2. **No tracking.** Device IDs are hashed; app lists are not sold or analyzed for marketing.
3. **Transparent sync.** User explicitly opts in; a toggle controls cloud features.
4. **Right to delete.** Account deletion removes all cloud records within 30 days.
5. **Audit trail.** User can view what was synced and when.

**Open questions for owner approval:**

- Should app list / app order be synced by default, or opt-in only?
- Is theme preference sync essential, or is it enough to restore only on explicit backup restore?
- Should IMGN8N support multi-device profiles (same account, different devices) or one profile per account?
- Should hidden apps and app order sync, or stay local-only?
- Is there a business model for cloud features (free tier vs. paid)?

## Integration Approach (Future)

### Phase 2a: Local-Only Foundation (No Backend)
- Implement `IMGNIdentity` data classes and serialization
- Create UI for linking/unlinking an account (placeholder—no actual auth)
- Save identity to local storage only
- Document future backend contract

### Phase 2b: Backend & Authentication (Requires Approval)
- Design authentication scheme (OAuth, JWT, password manager integration?)
- Build IMGN8N account service (server, API, database)
- Implement device linking and profile sync
- Add encryption and privacy controls

### Phase 2c: Multi-Device Continuity
- Cross-device restore workflow
- Conflict resolution (which device's profile wins if both have changes?)
- Offline-first sync using local change log

## Deferred Features (Phase 3+)

- **App Ecosystem Integration**: Recommend apps from F-Droid or curated sources based on user's device profile
- **Safety Network**: Track app reputation using community or third-party data
- **Social Sharing**: Share app collections or themes (requires new privacy review)

## Related Architecture

### Data Flow (Future)

```
User Input → Launcher UI
           ↓
Theme Toggle → PreferencesRepository (Phase 1)
           ↓
Save to local DataStore
           ↓
(Future: Sync to Cloud via IMGNIdentityService)
           ↓
Server-side storage (not yet designed)
```

### File Dependencies

- `launcher/app/src/main/kotlin/com/imgn8/launcher/data/IMGNIdentity.kt` (not yet created)
- `launcher/app/src/main/kotlin/com/imgn8/launcher/data/IMGNIdentityService.kt` (future)
- `launcher/app/src/main/kotlin/com/imgn8/launcher/ui/account/` (future UI module)

## Next Steps

1. **Owner review:** Confirm data model and privacy principles above.
2. **Product decisions:** Which profile fields are essential for first release? Multi-device or single-device?
3. **Backend design:** Define REST API, authentication, and storage schema.
4. **Phase 2a:** Implement local serialization and account linking UI.
5. **Phase 2b:** Stand up backend and enable cloud sync.

## Glossary

| Term | Definition |
|------|-----------|
| **Device Profile** | App list, theme, and preferences for one device linked to a user's account |
| **Cloud Identity** | Server-side storage of profiles and sync state |
| **Sync Policy** | Rule determining when and how data is pushed to or pulled from cloud |
| **End-to-End Encryption** | Encryption/decryption happens on device; server never sees plaintext |
| **Device ID** | Unique identifier for a phone (Android ID, IMEI, or hashed value) |

---

**Status:** Awaiting owner approval before implementation. This specification is a draft and may change substantially.
