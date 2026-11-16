# IMGN8N Android: Reverse-Split Development Handoff

**Handoff ID:** `20261115-202115-android-split`  
**Prepared:** 2026-11-15  
**For:** Second AI agent working through the Revel Tab 2 handoff  
**Canonical schedule:** `H:\CommandSpace\imgn8\os\IMGN8N\00_ADMIN\Roadmaps\IMGN8N_Android_Development_Schedule_v1.1.md`

## What is already done

- The native Android Compose launcher has a sparse home canvas and searchable app drawer.
- The project builds; unit tests and two Moto instrumentation tests passed.
- The debug APK is installed on the Moto, but it is not the default Home app.
- The owner most recently said not to run it. Do not launch it, change the default Home app, or perform a hands-on Moto test unless the owner explicitly approves.
- The Windows IMGN8N tree is preserved separately in `imgn8\os`; Android work belongs in `imgn8\launcher`.
- Product choices remain open: intended first user, everyday phone task, character design/personality, and first-release scope.

## How to work this split

There are ten tasks. Asus + Copilot works forward on tasks 1-5. You work backward, starting with task 10, then 9, 8, 7, and finally 6. This is a reverse-order collaboration plan, not permission to assume unfinished requirements.

For tasks 10-7, return concise findings and draft checklists in your response. These tasks are planning/review only: do not modify source code, governance documents, or the canonical schedule. Use the existing code and roadmap as evidence, and label assumptions.

Task 6 is the midpoint implementation handoff. It is blocked until the owner approves task 4 and the forward contributor supplies task 5's exact interface, files, and acceptance criteria. Stop at task 6 if those are not available. Do not guess the feature or edit overlapping files.

The PDF is a clipboard-independent brief, not the source of truth. Return recommendations or changes for owner review; do not publish or merge anything yourself.

## Shared task list

| Task | Owner / direction | Deliverable | Status |
| --- | --- | --- | --- |
| 1. Record baseline and boundaries | Asus + Copilot; forward | Existing MVP/build/test/install state and Android/Windows boundary. | Done |
| 2. Choose first user and phone job | Owner with Asus + Copilot | Intended first user, one everyday phone task, target-device priorities. | Pending |
| 3. Define character and interaction flow | Asus + Copilot; forward | Owner-reviewed character role, familiar behaviors, and one small end-to-end flow. | Pending |
| 4. Freeze first vertical slice | Asus + Copilot; forward, owner gate | Prioritized scope, acceptance criteria, code owners, and non-overlapping file boundaries. | Pending |
| 5. Build Asus-owned half | Asus + Copilot; forward | Implement the approved foundation and provide task 6's exact interface/files/checks. | Blocked by task 4 |
| 6. Build Revel AI-owned half | You; last task in your reverse sequence | Complementary implementation change set and relevant test evidence. Start only after tasks 4-5 are approved and handed off. | Blocked by tasks 4-5 |
| 7. Review usability and accessibility | You; reverse | Prioritized findings against current UI and task 3 flow; no unapproved redesign. | Ready for review |
| 8. Draft regression/device test matrix | You; reverse | Automated and owner-approved Moto checks tied to task 4 criteria. Do not launch the app. | Ready for review |
| 9. Record risks and current gaps | You; reverse | Verified gaps vs. roadmap requirements; separate facts from assumptions. | Ready for review |
| 10. Draft release-readiness checklist | You; start here | Checklist mapped to the roadmap; do not claim release readiness. | Ready for review |

## Your starting order

1. **Task 10:** Draft the release-evidence checklist from the Android roadmap and current status above.
2. **Task 9:** Identify current implementation gaps and risks without changing code.
3. **Task 8:** Draft test coverage for the future approved slice; distinguish automated checks from owner-approved device interaction.
4. **Task 7:** Review the existing launcher UI and roadmap for usability/accessibility concerns; list findings and rationale.
5. **Task 6:** Wait for the task 4 approval and task 5 implementation contract. If not included with this handoff, report that you are paused at the midpoint.

## Return format

Return each task number, result, evidence/file references, assumptions, and blockers. Do not make a release claim. Do not sync to devices, launch the app, change Android settings, publish drafts, commit, or merge.
