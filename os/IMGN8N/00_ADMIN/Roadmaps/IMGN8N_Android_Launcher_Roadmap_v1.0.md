# IMGN8N Android Launcher Roadmap

**Document type:** Initial mobile product and engineering roadmap  
**Version:** 1.0  
**Status:** Marketing direction approved 2026-11-05; design, feature scope, and device validation pending  
**Created:** 2026-11-05  
**Related documents:** [Product Charter](../Governance/IMGN8N_OS_Product_Charter_PG1_v1.0.md), [Decision Log](../Governance/IMGN8N_OS_Decision_Log_v1.0.md), [Windows Desktop Roadmap](IMGN8N_OS_Table_of_Contents_v1.0.md), [Android Development Schedule](IMGN8N_Android_Development_Schedule_v1.1.md)

## Direction and boundary

Build IMGN8N first as a cellphone launcher that runs as an ordinary application on Android. Android remains the operating system and provides the kernel, device drivers, security model, app lifecycle, and system services. This milestone is not a custom Android ROM, a replacement OS, or a standalone kernel.

Preserve the existing Windows desktop implementation, scripts, data, and roadmap. Pause active desktop development rather than deleting or converting those assets. The Windows checklist remains a record of desktop work and is not a measure of Android progress.

The existing implementation is PowerShell and directly uses Windows APIs. Treat mobile as a new native application: carry over approved product concepts, documentation, and tested workflow requirements where useful, but reimplement behavior using Android APIs. Do not promise parity with Windows file operations or integrity tools.

## Immediate boundary

For now, limit investigation and initial work to the minimum Android app and launcher foundations required for IMGN8N to run as a launcher. Do not assume or commit to a broader feature list yet. The owner plans to discuss features and timelines on 2026-11-06. This means building an app that runs on Android, not converting Android's underlying OS or replacing it.

## Product design comes first

Before implementation scope or launch estimates are treated as commitments, return to the product-design and feature-selection table with the owner. Define the intended audience, core phone jobs, visual design, and which expected launcher basics are essential for the first release. The experience should be understandable to children from about fourth grade through adults: use familiar patterns, plain labels, clear feedback, and avoid requiring technical knowledge. Validate those choices with people in the intended age range.

**Owner's engineering principle:** IMGN8N should combine impressive engineering with a user-friendly experience. Sophisticated capabilities should remain approachable and easy to use.

Because users already know and trust their phone's existing launcher, evaluate the proposed experience against familiar Android launcher behavior. Decide what must feel immediately familiar, what IMGN8N improves, and what should not be changed. Do not equate feature count with competitiveness or assume that a minimal app-list screen is the agreed MVP.

The owner recalls an early Windows launcher experience as fun and customizable, but somewhat technical and complicated. Treat that memory as inspiration to explore—not a requirement to copy a specific product. Design for playful personalization with clear defaults, plain-language controls, and a simple path back when users experiment.

**Non-negotiable product requirement:** IMGN8N remains character-driven in its Android form. The character's look, personality, and how it helps people navigate or understand features are design questions; whether the experience is character-driven is not.

### First prototype direction

The owner selected the Moto as the first test device and finding and launching apps as the first everyday task. The initial prototype scope is app search and launching, theme choice, and a basic character presence. The character is a Rubik's-cube-inspired cube, with one side serving as an assistant that helps the user. For the first version, tapping it offers a helpful prompt or search shortcut. Its detailed appearance and interactions remain to be designed.

## Initial outcome

Deliver a usable IMGN8N Home experience on the selected Moto phone. A first-time user should be able to set the app as the Home launcher, see and launch installed apps, and find an app using search. The visual design, target Android version, and supported device range remain open decisions.

### Candidate areas for design review

- A native Android Home screen with IMGN8N identity and clear navigation.
- App listing/search and launching through supported Android launcher APIs.
- A small set of useful, demonstrable launcher actions selected after observing phone users.
- Settings for the launcher's own appearance and behavior.
- Clear permission requests, resilient behavior when permissions are declined, and no claim of privileged system access.
- Automated tests plus hands-on validation on the selected phone.

Possible later work includes Android document access using user-mediated system pickers, mobile-friendly versions of selected IMGN8N workspace workflows, and optional synchronization. These are not assumed to be part of the first release. Content indexing, background monitoring, device-wide management, and privileged OS integration need separate design, permission, privacy, and platform review.

## Rough delivery estimate

These are deliberately broad planning ranges, not commitments. The feature set and design have not been chosen, so a reliable estimate for "all the basics" is not yet possible. They assume one experienced developer working full-time and timely access to a test phone:

- **Design and feature discovery:** roughly 3-6 weeks, including user conversations, competitor/familiarity review, and scope selection.
- **Design-tested prototype:** roughly 6-10 weeks total from project start, depending on feedback rounds.
- **Credible first launcher release with the agreed core basics:** roughly 6-12 months full-time after scope is defined; broader customization, polish, accessibility, and device coverage may take longer.
- **Part-time solo effort:** likely 12-24+ months for a comparable first release, depending on weekly availability.

The prior 3-6 month estimate assumed a deliberately narrow launcher MVP and should not be used as an estimate for the owner's broader design-led scope. A limited beta by February-March 2027 may be possible only if design and feature decisions are made quickly and the release is explicitly limited; a complete, polished first release by that date is not a safe assumption. The estimate excludes a standalone OS, custom ROM, extensive Windows feature parity, and a mature production support/update operation. User research, feature choices, design iterations, accessibility, and device coverage can change it substantially.

## Stages and exit evidence

| Stage | Work | Exit evidence |
| --- | --- | --- |
| 0. Design and choose features | Review the product with the owner; interview or observe representative users; compare familiar launcher conventions; define age-inclusive language, core basics, first workflow, privacy boundaries, and release exclusions. | Owner-approved design direction, prioritized feature list, testable first workflow, and test device. |
| 1. Design validation and native foundation | Prototype the main interactions and test comprehension; then create the Android app, declare and verify Home/launcher eligibility, and handle app lifecycle. | Users across the intended audience understand the prototype; app can be selected as Home and recovers cleanly when started, stopped, or replaced. |
| 2. Core daily launcher | Implement the owner-approved basics for Home, app discovery, search/launch, navigation, and settings. | First-time users can complete the agreed tasks on the target device; permission prompts and failures are understandable. |
| 3. One IMGN8N phone workflow | Build one validated workflow using Android-supported APIs and explicit user consent. Keep document access user-mediated unless a separately approved design says otherwise. | Repeated manual runs succeed; denied, revoked, or unavailable permissions fail safely and explain what the user can do. |
| 4. Reliability and release decision | Test lifecycle changes, screen sizes, accessibility basics, data handling, upgrade/uninstall behavior, and distribution requirements. | Known limitations and release checklist are documented; owner approves whether to broaden device support. |

## Open decisions before implementation

- What minimum Android version should be supported on the selected Moto?
- Who is the first intended user for the app-search workflow?
- Which familiar launcher behaviors must be present for users to feel at home, and which features should make IMGN8N meaningfully better?
- Which words, visual choices, and interactions will be understandable to children from about fourth grade through adults?
- Which launcher features are essential for the first release, and which should wait?
- Should any existing desktop files be available on the phone? If so, through which user-controlled transfer or sync path?
- What data may the launcher store, where, and for how long?
- Is the first deliverable a private sideloaded prototype or a store-distributed app?

## Preservation and status rules

- Keep the Windows desktop files and their history intact; do not migrate over or remove them as part of Android work.
- Track Android tasks and completion separately from the Windows roadmap checklist.
- Label unimplemented Android behaviors as planned; Windows tests and integrity passes are not evidence of Android readiness.
- Revisit the estimate after the target phone and first workflow are chosen and a working native skeleton is measured.
