# PHASE 2 EXECUTION GUIDE
**Programming & Design Timeline**

**Date Created:** 2026-12-03  
**Status:** Ready to Execute (Waiting on Owner Approval)  
**Duration:** 1-2 weeks (from approval)

---

## 🎯 OVERVIEW

This guide breaks down HOW to execute the programming and design work for Phase 2 (Profile System) in a concurrent, efficient workflow using 3 tools:
- **Krita** (UI Design & Mockups)
- **ChatGPT** (Research & Strategy)
- **Copilot** (Backend Implementation)

---

## 📋 PRE-EXECUTION CHECKLIST

Before starting Phase 2, ensure:

- [ ] Owner has approved all 5 product decisions (see PROGRESS_REPORT.md)
- [ ] All team members have access to workspace folder structure
- [ ] Krita installed and working
- [ ] ChatGPT browser access ready
- [ ] Copilot connected to this codebase
- [ ] Android project compiles (or is ready to code)
- [ ] Git branch created: `feature/phase2-profiles`

**Estimated setup time:** 15 minutes

---

## 🏗️ ARCHITECTURE: WHAT WE'RE BUILDING

### Profile System Components

```
UserProfile (Data Model)
├── id: String (UUID)
├── name: String (Creator, Student, Gamer, etc.)
├── description: String (What is this profile about)
├── themePreference: ThemeMode (LIGHT/DARK/SYSTEM)
├── appCategories: List<AppCategory> (which apps to show)
├── appRecommendations: List<String> (recommended apps)
├── firstRunComplete: Boolean (track onboarding)
└── createdAt: Long (timestamp)

ProfilePicker UI
├── Dialog component (bottom sheet or full screen)
├── ProfileCard (clickable, shows name + description)
├── Selection animation (highlight chosen profile)
└── Confirmation flow (confirm before saving)

Data Layer
├── UserProfileRepository (single source of truth)
├── DataStore (persists selected profile)
├── First-run detection (check if profile chosen)
└── Theme bridge (load theme based on profile)
```

---

## 📅 PHASE 2 TIMELINE: WEEK-BY-WEEK

### WEEK 1: Research + Design + Backend Prep (Concurrent)

#### **Day 1-2: RESEARCH PHASE (ChatGPT)**
**Goal:** Understand user personas, messaging, and UX patterns

**ChatGPT Tasks:**
1. Research the target profile type (e.g., "Student profile")
   - User needs & pain points
   - Typical app usage patterns
   - Motivation for using this profile
   
2. Research profile picker UI patterns
   - How do other apps do profile selection?
   - Best practices for first-run flows
   - Recommended messaging & copy

3. Research onboarding strategy
   - Should profiles be selectable multiple times?
   - Skip option or required?
   - Educational messaging?

**Output Locations:**
- Save all research to: `workspace/prompts/Phase2-Research/`
- Create: `Profile-Strategy.md`
- Create: `UX-Patterns.md`
- Create: `Messaging-Guide.md`

**Time Estimate:** 4-6 hours

---

#### **Day 1-2: DESIGN PHASE (Krita) [PARALLEL with ChatGPT]**
**Goal:** Create 3 visual concepts for profile picker

**Krita Tasks:**
1. Create 3 different design concepts for profile picker dialog
   - Concept A: Horizontal scrolling cards
   - Concept B: Vertical list with icons
   - Concept C: Grid 2x3 layout

2. For each concept, create:
   - Light mode variant (default)
   - Dark mode variant
   - Focus/hover states

3. Create interaction flow mockup
   - Initial state (all profiles available)
   - Hovering state (highlight effect)
   - Selected state (checkmark/highlight)
   - Confirmation (dialog close animation)

**Output Locations:**
- Save all designs to: `workspace/designs/Phase2-ProfilePicker/`
- Create: `Concepts-A-B-C.xcf` (Krita project file)
- Export PNGs: `Concept-A-Light.png`, `Concept-A-Dark.png`, etc.
- Create: `Interaction-Flow.png`
- Create: `Design-Decision.md` (which concept won and why)

**Time Estimate:** 6-8 hours

---

#### **Day 1-2: BACKEND PREP (Copilot) [PARALLEL with both]**
**Goal:** Implement data layer ready for UI integration

**Copilot Tasks:**

1. Create UserProfile data model
   - File: `launcher/app/src/main/kotlin/com/imgn8/launcher/domain/model/UserProfile.kt`
   - Define data class with all fields
   - Add Serializable if needed

2. Create Profile Repository
   - File: `launcher/app/src/main/kotlin/com/imgn8/launcher/data/repository/ProfileRepository.kt`
   - Interface: get profile, save profile, get all profiles
   - Implementation: use DataStore

3. Create Profile DataStore preferences
   - File: `launcher/app/src/main/kotlin/com/imgn8/launcher/data/preferences/ProfilePreferences.kt`
   - Store: current profile ID
   - Store: first-run flag
   - Store: profile theme preference

4. Write comprehensive tests
   - File: `launcher/app/src/test/kotlin/com/imgn8/launcher/data/repository/ProfileRepositoryTest.kt`
   - Test: save & retrieve profile
   - Test: persistence across app restarts
   - Test: first-run detection

**Output Locations:**
- Code: `launcher/app/src/main/kotlin/com/imgn8/launcher/data/`
- Tests: `launcher/app/src/test/kotlin/com/imgn8/launcher/data/`

**Time Estimate:** 6-8 hours

---

### WEEK 2: Implementation + Testing + Polish

#### **Day 3-4: UI IMPLEMENTATION (Copilot)**
**Goal:** Build the profile picker dialog and components

**Copilot Tasks:**

1. Create ProfileCard composable
   - File: `launcher/app/src/main/kotlin/com/imgn8/launcher/ui/profile/ProfileCard.kt`
   - Shows profile name, description, icon
   - Clickable, with selected state
   - Material Design 3 styling

2. Create ProfilePicker dialog/screen
   - File: `launcher/app/src/main/kotlin/com/imgn8/launcher/ui/profile/ProfilePickerDialog.kt`
   - Shows list of ProfileCards
   - Selection logic (track selected ID)
   - Confirm/Cancel buttons
   - Smooth animations

3. Create ProfilePickerViewModel
   - File: `launcher/app/src/main/kotlin/com/imgn8/launcher/ui/profile/ProfilePickerViewModel.kt`
   - Load profiles from repository
   - Handle user selection
   - Save selected profile
   - Handle first-run flow

4. Integrate with MainActivity
   - File: `launcher/app/src/main/kotlin/com/imgn8/launcher/MainActivity.kt`
   - Show profile picker on first run
   - Load profile-specific theme
   - Persist theme preference

**Output Locations:**
- UI Code: `launcher/app/src/main/kotlin/com/imgn8/launcher/ui/profile/`

**Time Estimate:** 8-10 hours

---

#### **Day 3-4: DESIGN REVIEW & REFINEMENT (Krita) [PARALLEL with Copilot]**
**Goal:** Refine chosen design based on implementation

**Krita Tasks:**

1. Compare Copilot implementation with design mockups
   - Take screenshot of running app
   - Compare colors, spacing, fonts
   - Identify gaps or improvements needed

2. Create final design specification
   - File: `workspace/designs/Phase2-ProfilePicker/Design-Spec.md`
   - Colors (hex codes)
   - Font sizes and families
   - Spacing & padding rules
   - Animation timings
   - Dark mode specifications

3. Create design for edge cases
   - Profile with long name
   - Scrolling (if many profiles)
   - Hover states on desktop
   - Loading state (while fetching profiles)

**Output Locations:**
- Design spec: `workspace/designs/Phase2-ProfilePicker/Design-Spec.md`
- Edge case mockups: `workspace/designs/Phase2-ProfilePicker/Edge-Cases/`

**Time Estimate:** 4-6 hours

---

#### **Day 5: TESTING & POLISH (Copilot)**
**Goal:** Ensure everything works correctly

**Copilot Tasks:**

1. Write UI tests
   - File: `launcher/app/src/androidTest/kotlin/com/imgn8/launcher/ui/profile/ProfilePickerTest.kt`
   - Test: Profile cards render correctly
   - Test: Selection updates UI
   - Test: Confirm saves profile

2. Integration tests
   - Test: Theme loads based on profile selection
   - Test: Profile persists across app restart
   - Test: First-run flow only shows once

3. Manual testing checklist
   - [ ] Launch app first time → profile picker shows
   - [ ] Select a profile → card highlights
   - [ ] Confirm selection → picker closes
   - [ ] Kill app, relaunch → same profile still selected
   - [ ] Check theme changes with profile selection
   - [ ] Test on both light and dark system theme
   - [ ] Test all 6 profiles
   - [ ] Check accessibility (font sizes, contrast, focus)

4. Code cleanup
   - Remove any debug logs
   - Add proper comments
   - Ensure lint passes
   - Check code style

**Output Locations:**
- Tests: `launcher/app/src/androidTest/kotlin/com/imgn8/launcher/ui/profile/`

**Time Estimate:** 6-8 hours

---

## 🔄 HANDOFF POINTS (How Tools Communicate)

### Design → Code Handoff (Day 2 → Day 3)
**What Copilot needs from Krita:**
- Exact color hex codes
- Typography (font family, size, weight)
- Spacing & padding measurements
- Animation specifications
- Component states (normal, hover, selected, disabled)

**How to provide:**
1. Create `workspace/designs/Phase2-ProfilePicker/Design-Handoff.md`
2. Document all visual specifications
3. Export high-resolution mockups (1x, 2x, 4x)
4. Create a "Design vs Implementation" checklist

### Code → Design Feedback (Day 4)
**What Krita needs from Copilot:**
- Screenshots of working UI
- Questions about ambiguous designs
- Feasibility notes ("this animation might need X")

**How to provide:**
1. Post screenshots in workspace
2. Add comments: "Design shows X, implemented Y, should we adjust?"
3. Quick turnaround (same day feedback)

### Research → Both Handoff (Day 1-2)
**What both Krita and Copilot need from ChatGPT:**
- User persona descriptions
- Recommended messaging & copy
- UX patterns research
- Interaction flow suggestions

**How to provide:**
1. Create `workspace/prompts/Phase2-Research/Profile-Strategy.md`
2. Include personas, messaging, and patterns
3. Add recommendations for which design concept fits best
4. Both teams reference before starting their work

---

## 💡 PARALLEL WORK STRATEGY

This is designed for TRUE parallelization (not waiting):

```
DAY 1-2:
┌─────────────────────────────────────────────────┐
│ ChatGPT: Research              (4-6 hours)      │
│ Krita: Design concepts         (6-8 hours)      │
│ Copilot: Backend implementation (6-8 hours)     │
└─────────────────────────────────────────────────┘
  ↓ Output handoff documents ↓

DAY 3-4:
┌─────────────────────────────────────────────────┐
│ Copilot: UI implementation     (8-10 hours)     │
│ Krita: Design refinement       (4-6 hours)      │
│ (ChatGPT: Can start copy/messaging)             │
└─────────────────────────────────────────────────┘
  ↓ Compare implementation to design ↓

DAY 5:
┌─────────────────────────────────────────────────┐
│ Copilot: Testing & polish      (6-8 hours)      │
│ Krita: Final edge cases        (1-2 hours)      │
│ ChatGPT: Help with copy review (1-2 hours)      │
└─────────────────────────────────────────────────┘
  ↓ Everything ready to merge ↓

RESULT: Phase 2 ✅ COMPLETE
```

---

## 🧪 TESTING STRATEGY

### Unit Tests (Day 4-5)
**What to test:**
- Save profile → retrieve same profile ✓
- First-run flag behavior ✓
- Theme preference per profile ✓
- Profile list loading ✓

**Target:** 80%+ code coverage

### UI Tests (Day 4-5)
**What to test:**
- Profile cards render with correct text ✓
- Selection highlights card ✓
- Confirm button saves profile ✓
- Animations run smoothly ✓

**Target:** All happy paths + error states

### Integration Tests (Day 5)
**What to test:**
- Profile selection → theme changes ✓
- App restart → profile persists ✓
- First-run shows only on first launch ✓
- Profile switching works multiple times ✓

**Target:** End-to-end workflows validated

### Manual Testing Checklist
See "Day 5: Testing & Polish" section above.

---

## 📊 PROGRESS TRACKING

### Daily Standup Template
```
📅 DATE: [Day X]

✅ COMPLETED TODAY:
- [Task name] (Tool: who did it)
- [Task name] (Tool: who did it)

🔄 IN PROGRESS:
- [Task name] (Tool: who, expected completion)

🚧 BLOCKERS:
- [Issue] (Impact, resolution)

📈 % COMPLETE: X%

⏭️ TOMORROW:
- [Task 1]
- [Task 2]
```

### Overall Phase 2 Completion Tracking
```
Day 1-2 (Research & Design & Backend):  __% (target: 40%)
Day 3-4 (UI & Polish):                  __% (target: 80%)
Day 5 (Testing):                        __% (target: 100%)
```

---

## 🔴 RISKS & MITIGATION

| Risk | Impact | Mitigation |
|------|--------|-----------|
| Design changes after Day 2 | 1-2 day delay | Lock design before Day 3 starts |
| Backend doesn't match design | Full rebuild | Daily handoff meetings |
| Test coverage gaps discovered | Quality risk | Write tests same day as code |
| Lint/format issues | Merge blocker | Configure IDE linter early |
| Performance issues late | 1-2 day fix | Profile with real data Day 4 |

---

## ✨ QUALITY GATES (Before Merging)

Before Phase 2 is considered complete:

**Code Quality:**
- [ ] All lints pass (`./gradlew lint`)
- [ ] All tests pass (`./gradlew test`)
- [ ] Code coverage ≥80%
- [ ] No warnings in logcat
- [ ] No unused imports

**Design Quality:**
- [ ] Implementation matches design mockups
- [ ] Dark/light modes both tested
- [ ] Animations smooth and responsive
- [ ] Edge cases handled (long text, etc.)

**Documentation:**
- [ ] Code comments for complex logic
- [ ] Design handoff documented
- [ ] Research findings archived
- [ ] Decisions logged in git commit

**Testing:**
- [ ] All manual tests pass
- [ ] No regressions in Phase 1 features
- [ ] Accessibility guidelines met
- [ ] Performance acceptable

---

## 📝 GIT WORKFLOW

### Branching Strategy
```
main (Phase 1 complete)
  └─ feature/phase2-profiles (this phase)
     ├─ commit: feat: add UserProfile data model
     ├─ commit: feat: add ProfileRepository & DataStore
     ├─ commit: feat: add ProfilePicker UI components
     ├─ commit: feat: add first-run flow detection
     ├─ commit: test: add ProfilePicker tests
     └─ commit: docs: add Phase 2 implementation details
```

### Commit Message Format
```
feat: add ProfileCard composable with selection state

- Implements Material Design 3 styling
- Supports dark/light theme variants
- Includes accessibility features (focus states)
- Tested with ProfileCardTest

Design spec: workspace/designs/Phase2-ProfilePicker/Design-Spec.md
Related: phase2-profiles feature branch
```

### PR Review Checklist
- [ ] Code follows style guide
- [ ] All tests passing
- [ ] Design review completed
- [ ] Documentation updated
- [ ] No regressions in Phase 1

---

## 📚 FILE STRUCTURE (What Gets Created)

```
launcher/
├── app/
│   ├── src/
│   │   ├── main/kotlin/com/imgn8/launcher/
│   │   │   ├── domain/
│   │   │   │   └── model/
│   │   │   │       └── UserProfile.kt [NEW]
│   │   │   ├── data/
│   │   │   │   ├── preferences/
│   │   │   │   │   └── ProfilePreferences.kt [NEW]
│   │   │   │   └── repository/
│   │   │   │       └── ProfileRepository.kt [NEW]
│   │   │   └── ui/
│   │   │       ├── profile/
│   │   │       │   ├── ProfileCard.kt [NEW]
│   │   │       │   ├── ProfilePickerDialog.kt [NEW]
│   │   │       │   └── ProfilePickerViewModel.kt [NEW]
│   │   │       └── MainActivity.kt [MODIFIED]
│   │   ├── test/kotlin/com/imgn8/launcher/
│   │   │   └── data/repository/
│   │   │       └── ProfileRepositoryTest.kt [NEW]
│   │   └── androidTest/kotlin/com/imgn8/launcher/
│   │       └── ui/profile/
│   │           └── ProfilePickerTest.kt [NEW]

workspace/
├── prompts/
│   └── Phase2-Research/
│       ├── Profile-Strategy.md [NEW]
│       ├── UX-Patterns.md [NEW]
│       └── Messaging-Guide.md [NEW]
├── designs/
│   └── Phase2-ProfilePicker/
│       ├── Concept-A-Light.png [NEW]
│       ├── Concept-A-Dark.png [NEW]
│       ├── Concept-B-Light.png [NEW]
│       ├── Concept-B-Dark.png [NEW]
│       ├── Concept-C-Light.png [NEW]
│       ├── Concept-C-Dark.png [NEW]
│       ├── Interaction-Flow.png [NEW]
│       ├── Design-Spec.md [NEW]
│       ├── Design-Decision.md [NEW]
│       ├── Design-Handoff.md [NEW]
│       └── Edge-Cases/
│           ├── Long-Profile-Name.png [NEW]
│           ├── Scrolling-State.png [NEW]
│           └── Loading-State.png [NEW]
└── archive/
    └── Phase2-Complete/
        ├── Designs/ [MOVED from workspace/designs/]
        └── Prompts/ [MOVED from workspace/prompts/]
```

---

## ✅ SIGN-OFF CHECKLIST

When Phase 2 is complete:

**Code:**
- [ ] All files created as specified above
- [ ] All tests passing
- [ ] Git branch ready to merge
- [ ] Lint/format clean

**Design:**
- [ ] All mockups finalized
- [ ] Design spec documented
- [ ] Comparison with implementation documented
- [ ] Moved to archive folder

**Research:**
- [ ] All findings documented
- [ ] Moved to archive folder
- [ ] Key insights summarized

**Testing:**
- [ ] Manual test checklist completed
- [ ] Integration tests all green
- [ ] No regressions in Phase 1
- [ ] Accessibility verified

**Documentation:**
- [ ] Code comments added
- [ ] Git commit messages descriptive
- [ ] Design handoff complete
- [ ] Archive summary created

---

## 🎯 SUCCESS CRITERIA

Phase 2 is considered **COMPLETE** when:

1. ✅ Profile picker dialog shows on first run
2. ✅ User can select from 6 profiles
3. ✅ Selection persists across app restart
4. ✅ Theme changes based on selected profile
5. ✅ All tests pass (80%+ coverage)
6. ✅ Design and implementation match
7. ✅ No regressions in Phase 1 features
8. ✅ Accessibility standards met
9. ✅ Code is merged to main branch
10. ✅ Archive contains all design/research artifacts

**Estimated Time:** 1-2 weeks (concurrent work)
**Target Completion:** One week after owner approval

---

## 📞 COMMUNICATION CHANNELS

**Daily Sync:**
- Time: 9 AM UTC
- Format: Standup in workspace
- File: `workspace/DAILY_STANDUP.md`

**Design → Code Handoffs:**
- File: `workspace/designs/Phase2-ProfilePicker/Design-Handoff.md`
- Review: Daily at end of work

**Code → Design Feedback:**
- Format: Screenshot + comment in workspace
- Review: Same day

**Blockers:**
- Immediate flag in `workspace/BLOCKERS.md`
- Resolution within 2 hours

---

**Last Updated:** 2026-12-03  
**Next Review:** After owner approval  
**Status:** Ready to execute
