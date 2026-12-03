# IMGN8N Android Launcher — Documentation

This folder contains design, audit, and planning documentation for the IMGN8N Android launcher project.

## Quick Start

**New to the project?** Start here:
1. [Plan Mapping](PLAN_MAPPING.md) — Links the Master Dossier to current implementation
2. [Implementation Audit](IMPLEMENTATION_AUDIT.md) — Current baseline, known limitations, and next phase

**Want to understand the architecture?**
- [Implementation Audit](IMPLEMENTATION_AUDIT.md) — Components and file organization

**Interested in cloud features?**
- [Cloud Identity Spec](design/CLOUD_IDENTITY.md) — Draft data model and privacy principles (Phase 2)

## Folder Structure

```
docs/
├── README.md                    # This file
├── PLAN_MAPPING.md             # Map Master Dossier → implementation
├── IMPLEMENTATION_AUDIT.md     # Baseline, components, next phase
├── design/                     # Design specifications and UI mockups
│   └── CLOUD_IDENTITY.md       # Cloud identity data model (draft)
├── diagrams/                   # Architecture and flow diagrams (future)
└── build/                      # Build notes, release checklists (future)
```

## Document Guide

### PLAN_MAPPING.md
**What it is:** Bridge between the Master Dossier (product vision) and the implementation roadmap.  
**Who should read it:** Product owners, project managers, anyone asking "which features are planned?"  
**Key sections:**
- Dossier → Implementation mapping table
- Product decisions blocking forward progress
- Phase breakdown (1-3) and timelines

### IMPLEMENTATION_AUDIT.md
**What it is:** Technical baseline of what's built, what's missing, and what's risky.  
**Who should read it:** Developers, QA engineers, architects.  
**Key sections:**
- Current implementation status (✓ completed, ⏳ pending, ⏳ deferred)
- Architecture and file organization
- Known limitations (UI/UX, accessibility, device compatibility, security)
- Next phase: theme persistence and cloud identity design

### CLOUD_IDENTITY.md
**What it is:** Data model and privacy specification for the cloud sync layer (Phase 2).  
**Who should read it:** Developers planning Phase 2+, security/privacy reviewers.  
**Key sections:**
- Data model (IMGNIdentity, DeviceProfile)
- Privacy principles and open questions for owner approval
- Integration approach (phases 2a, 2b, 2c)
- Deferred features (Phase 3+)

## Project Status

| Phase | Status | Key Deliverables |
|-------|--------|------------------|
| **1** | ✅ Done | Theme persistence, audit, documentation, project structure |
| **1.5** | ⏳ Blocking | Owner approval of product decisions (user profile, phone job, scope) |
| **2** | ⏳ Planned | Profile picker, app favorites, settings, accessibility review |
| **2b** | ⏳ Planned | Cloud sync, backend, account linking |
| **3** | ⏳ Future | App ecosystem (F-Droid, GitHub), theme marketplace, safety network |

## Owner Decision Points

Before implementing Phase 2, the owner must approve:
1. Which user profile is first? (Creator, Student, Gamer, Entrepreneur, Parent, Minimalist)
2. What is one core phone job IMGN8N will improve?
3. Should IMGN8N have a character/personality?
4. What launcher data is acceptable to store locally vs. cloud?
5. What is the first-release scope?

**Related:** See task 4 approval gate in [Development Schedule](../os/IMGN8N/00_ADMIN/Roadmaps/IMGN8N_Android_Development_Schedule_v1.1.md).

## For External Contributors

- Master Dossier and product vision: `IMGN8N_Plan_Archive.zip` (provided at project start)
- Roadmap and development schedule: `os/IMGN8N/00_ADMIN/Roadmaps/`
- Handoff packets and status updates: `os/DATA.IMGN/Inbox/CopilotBridge/PDFHandoffs/`

## Common Questions

**Q: Where is the Master Dossier?**  
A: `IMGN8N_Plan_Archive.zip` was extracted to this workspace. See [Plan Mapping](PLAN_MAPPING.md) for a summary.

**Q: How do I build and test the launcher?**  
A: See [Implementation Audit](IMPLEMENTATION_AUDIT.md) under "Next Phase: Theme Persistence." Requires Android SDK and Java. Device tests require Moto and owner approval.

**Q: When will cloud sync be ready?**  
A: Phase 2b, after owner approval and backend design. Local-only operation works in Phase 1.

**Q: Can I add features or customize the UI?**  
A: Yes, once Phase 2 is unblocked. Product decisions about character, user profile, and scope must be approved first.

**Q: How is privacy handled?**  
A: See [Cloud Identity Spec](design/CLOUD_IDENTITY.md). Local data is on-device only. Cloud sync is optional and transparent.

## Contacts & Escalation

- **Product decisions:** Owner (see development schedule)
- **Technical issues:** File an issue in the GitHub repository
- **Security concerns:** See Radical Transparency pillar in Master Dossier

---

**Last updated:** 2026-12-02  
**Status:** Phase 1 complete, Phase 2 awaiting owner approval  
**Version:** 1.0
