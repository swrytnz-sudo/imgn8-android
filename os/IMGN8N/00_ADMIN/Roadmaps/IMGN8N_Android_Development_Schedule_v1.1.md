# IMGN8N Android Development Schedule

**Version:** 1.1  
**Status:** Proposed parallel schedule; dates and scope require owner review  
**Created:** 2026-11-15  
**Related roadmap:** [IMGN8N Android Launcher Roadmap](IMGN8N_Android_Launcher_Roadmap_v1.0.md)

## Purpose and current baseline

This schedule advances the native Android launcher in `imgn8\launcher`. The Windows implementation in `imgn8\os` remains preserved and is not being converted into Android code.

The Android project already has a Compose home canvas and searchable app drawer, builds successfully, and has passed unit and Moto instrumentation tests. Its debug APK is installed on the Moto, but it has not been selected as the default Home app. This schedule does not authorize launching it, changing the default launcher, or doing other hands-on device testing; those require the owner's go-ahead.

This is an eight-week planning window, not a release promise. Work is divided into ten tasks and proceeds from both ends toward a shared midpoint. It aims to produce an owner-approved product direction and one reviewed implementation increment. The roadmap's estimate for a broader first release remains 6-12 months full-time after scope is defined, or roughly 12-24+ months for part-time solo work.

## Team and device roles

| Role | Responsibility |
| --- | --- |
| Owner | Sets product direction, chooses what to test, reviews the Revel handoffs, and approves any app launch or default-Home change. |
| Asus + Copilot | Owns tasks 1-5, the canonical project, integration, builds, and automated checks. Aim for about half of the coding work. |
| Second AI agent via Revel | Takes tasks 10-6 in descending order. Tasks 10-7 are bounded review/planning outputs; task 6 is an implementation contribution after the midpoint scope and interface are approved. Aim for about half of the coding work. |
| Moto | Test device for an owner-approved review session; no device interaction is scheduled without approval. |

The first contributor works forward (1, 2, 3, 4, 5); the second works backward (10, 9, 8, 7, 6). They meet at the 5/6 implementation boundary. Task 6 must not begin coding until task 4's scope is approved and task 5 defines the complementary interface/files. Split coding effort roughly 50/50 by effort, not by ticket count, and never edit the same files concurrently.

## PDF handoff for Revel

Use the PDF bridge as the clipboard-independent handoff for the second AI agent. The current progress and full task list are recorded in the bridge packet at `DATA.IMGN\Inbox\CopilotBridge\PDFHandoffs`. PDFs carry instructions and review context; the project files remain the source of truth. Code changes return through the agreed project sync/review path, not by treating PDF text as code.

The existing IMGN8N `CopilotBridge` task importer is a separate local pipeline that accepts PNG task images and limits its prompt workflow to documentation. The PDF handoff folder is an adjacent manual lane for engineering coordination; this schedule does not change the PNG importer or claim that it accepts PDFs.

Current handoff packet: [PDF](../../../DATA.IMGN/Inbox/CopilotBridge/PDFHandoffs/20261115-202115-android-split/IMGN8N_Android_Reverse_Split_Handoff.pdf) and [Markdown instructions](../../../DATA.IMGN/Inbox/CopilotBridge/PDFHandoffs/20261115-202115-android-split/HANDOFF.md).

## Ten-task split and progress

| Task | Owner and direction | Work and completion evidence | Status |
| --- | --- | --- | --- |
| 1. Record baseline and boundaries | Asus + Copilot; forward | Existing Compose MVP, build/test results, Moto install state, and product boundaries recorded. | Done |
| 2. Choose first user and phone job | Owner, supported by Asus + Copilot | Decide intended first user, one everyday phone task, and target-device priorities. | Pending |
| 3. Define character and interaction flow | Asus + Copilot; forward | Owner-reviewed character role, familiar behaviors, and a small end-to-end flow. | Pending |
| 4. Freeze the first vertical slice | Asus + Copilot; forward, with owner approval | Prioritized scope, acceptance criteria, and non-overlapping file/role assignments. | Pending; gate |
| 5. Build the Asus-owned half | Asus + Copilot; forward | Implement the agreed foundation/integration side and publish the interface and file boundary for task 6. | Blocked by task 4 |
| 6. Build the Revel AI-owned half | Second AI agent; backward sequence ends here | Implement only the complementary, approved slice; return a reviewable change set and test evidence. | Blocked by tasks 4-5 |
| 7. Review usability and accessibility | Second AI agent; backward | Review the current UI and task 3 flow; return prioritized findings, not unapproved design changes. | Ready |
| 8. Draft the regression/device test matrix | Second AI agent; backward | Map automated checks and owner-approved Moto checks to task 4 acceptance criteria. Do not launch the app. | Ready |
| 9. Record risks and current gaps | Second AI agent; backward | Compare the existing implementation with the approved scope and roadmap; separate verified gaps from assumptions. | Ready |
| 10. Draft release-readiness checklist | Second AI agent; backward, start here | Map the existing roadmap's release evidence to a checklist; do not claim the app is release-ready. | Ready |

### Calendar alignment

| Window | Forward work | Backward work | Checkpoint |
| --- | --- | --- | --- |
| Nov 16-20 | Confirm task 1 baseline; owner starts task 2. | Start task 10, then task 9. | PDF handoff is available; no design or release claims are assumed. |
| Nov 23-27 | Complete task 2; draft task 3. | Complete task 9; work on task 8. | Share design questions and provisional risks. |
| Nov 30-Dec 4 | Complete task 3 and prepare task 4. | Complete task 8, then task 7. | Review both halves' findings. |
| Dec 7-11 | Owner approves task 4; start task 5. | Finish task 7; stop at task 6 until the task 5 interface is supplied. | Midpoint: confirm scope, interfaces, file ownership, and checks. |
| Dec 14-18 | Continue task 5 and integrate. | Start task 6 only after the midpoint handoff; implement the complementary slice. | Review both contributions; no overlapping edits. |
| Dec 21-25 | Finish approved work and run relevant automated checks. | Return task 6 changes and test evidence. | Light holiday buffer; do not skip checks to meet dates. |
| Dec 28-Jan 1 | Stabilize and document findings. | Resolve review feedback; finalize tasks 7-10. | No new feature expansion. |
| Jan 4-8, 2027 | Owner reviews and decides next scope. | Provide complete handoff results. | Re-plan using actual pace. Moto review only with explicit owner approval. |

## Weekly operating rhythm

1. **Start:** The second AI agent opens the bridge packet and begins at task 10, moving down to task 7. Asus + Copilot continue from task 1 upward.
2. **Meet:** Both contributors pause at tasks 5/6 until task 4 is approved. Asus issues a task-specific PDF defining task 6's exact files, interface, and acceptance checks.
3. **Integrate:** Asus reviews returned changes, merges them into the canonical project, and runs the smallest relevant build/test set.
4. **Close:** Record the result, blockers, and next tasks. Do not mark a feature done based only on a mockup or a successful build.

## Guardrails and adjustment rules

- Design choices in the existing roadmap remain open until the owner approves them; the current simple launcher is a working starting point, not a final product definition.
- Do not add a standalone Android OS, Windows feature parity, cloud sync, privileged device management, or broad customization to this schedule.
- Do not launch the app, set it as default Home, or start a hands-on Moto session without the owner's explicit approval.
- If an approval or dependency slips, move the affected task; do not silently reduce testing or broaden scope.
- Re-estimate after Week 8 using the actual weekly availability and completed work. This schedule is not a commitment to a public release date.
