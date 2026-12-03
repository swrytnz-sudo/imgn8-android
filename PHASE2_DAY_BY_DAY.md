# PHASE 2: DAY-BY-DAY EXECUTION CALENDAR

**Start Date:** [After owner approval]  
**Duration:** 5 business days (1 week)  
**Team:** Copilot (Code) + Krita (Design) + ChatGPT (Research)

---

## 📅 QUICK TIMELINE VIEW

```
WEEK 2: RESEARCH + DESIGN + BACKEND
─────────────────────────────────────────────────────────────

DAY 1 (Monday)         DAY 2 (Tuesday)        DAY 3 (Wednesday)
🔍 RESEARCH            🎨 DESIGN              💻 UI CODE
🎨 DESIGN STARTS       🔍 RESEARCH ENDS       🎨 DESIGN REVIEW
💻 BACKEND STARTS      💻 BACKEND ENDS        🧪 TESTING STARTS

DAY 4 (Thursday)       DAY 5 (Friday)
💻 UI CODE ENDS        🧪 FINAL TESTS
🧪 TESTING             ✅ POLISH & MERGE
🎨 FINAL DESIGNS       📦 PHASE 2 COMPLETE

TOTAL HOURS: ~45 hours split across 3 tools

HANDOFF POINTS:
Research → (Day 2) → Design + Code
Design → (Day 3) → Code implementation  
Code → (Day 4) → Design review
Everything → (Day 5) → Testing & merge
```

---

## 🕐 DETAILED HOURLY BREAKDOWN

### DAY 1 (MONDAY): Research Launch + Design Kickoff + Backend Foundation

#### **Morning (9 AM - 12 PM): 3 hours**

**ChatGPT (1-1.5 hrs)**
- [ ] 09:00 - Research the owner-approved profile type
  - What are this profile's needs?
  - What problems do they face?
  - What apps do they use?
- [ ] 09:30 - Document initial findings in `workspace/prompts/Phase2-Research/Profile-Strategy.md`

**Krita (1-1.5 hrs)**
- [ ] 09:00 - Set up new project file: `Concepts-A-B-C.xcf`
- [ ] 09:15 - Create artboards for 3 concepts (Concept A, B, C)
- [ ] 09:30 - Rough out Concept A: horizontal scrolling cards
- [ ] 10:00 - Rough out Concept B: vertical list
- [ ] 10:30 - Rough out Concept C: grid layout

**Copilot (1-1.5 hrs)**
- [ ] 09:00 - Create git branch: `git checkout -b feature/phase2-profiles`
- [ ] 09:15 - Create UserProfile data model file
- [ ] 09:30 - Write UserProfile.kt with all fields defined
- [ ] 10:00 - Create ProfilePreferences.kt for DataStore

**11 AM Standup:**
- [ ] ChatGPT: "Research phase 30% complete"
- [ ] Krita: "3 concepts roughed out, refining"
- [ ] Copilot: "Data models created, testing started"

---

#### **Afternoon (1 PM - 5 PM): 4 hours**

**ChatGPT (1.5-2 hrs)**
- [ ] 13:00 - Research UX patterns from competitors
  - How do Android apps handle profile selection?
  - What patterns are most intuitive?
  - Animation best practices?
- [ ] 14:00 - Document in `workspace/prompts/Phase2-Research/UX-Patterns.md`
- [ ] 14:30 - Start messaging research ("How should we describe profiles?")

**Krita (2-2.5 hrs)**
- [ ] 13:00 - Refine Concept A with colors and typography
- [ ] 13:45 - Refine Concept B with colors and typography
- [ ] 14:30 - Refine Concept C with colors and typography
- [ ] 15:15 - Create dark mode variants for all 3 concepts

**Copilot (2-2.5 hrs)**
- [ ] 13:00 - Write ProfileRepository.kt interface and DataStore implementation
- [ ] 14:00 - Write comprehensive tests: ProfileRepositoryTest.kt
- [ ] 14:30 - Add test cases for persistence and first-run detection
- [ ] 15:00 - Verify all tests pass with `./gradlew test`

**4:30 PM Standup:**
- [ ] All teams: Post progress screenshots/files to workspace
- [ ] Copilot: "50 unit tests written and passing"
- [ ] Krita: "3 concepts with light/dark variants done"
- [ ] ChatGPT: "Research findings documented, ready for handoff"

**Day 1 End State:**
✅ Research started
✅ 3 design concepts drafted
✅ Backend data models complete with tests
📊 Progress: **30%**

---

### DAY 2 (TUESDAY): Research Complete + Design Refined + Backend Tested

#### **Morning (9 AM - 12 PM): 3 hours**

**ChatGPT (1-1.5 hrs)**
- [ ] 09:00 - Complete messaging research
  - What copy should profiles have?
  - How to describe each profile type?
- [ ] 10:00 - Create final `workspace/prompts/Phase2-Research/Messaging-Guide.md`
  - Profile descriptions
  - Recommended messaging
  - UX copy (button labels, etc.)

**Krita (1.5-2 hrs)**
- [ ] 09:00 - Review all 3 concepts side-by-side
- [ ] 09:30 - Add interaction flow mockup (untouched → hover → selected → confirmed)
- [ ] 10:30 - Create decision document: Which concept is best? Why?
- [ ] 11:00 - Export high-res PNGs (1x, 2x, 4x) for handoff to Copilot

**Copilot (1-1.5 hrs)**
- [ ] 09:00 - Run full test suite: `./gradlew test`
- [ ] 09:15 - Check code coverage (target: >70%)
- [ ] 09:30 - Add ProfilePreferences persistence tests
- [ ] 10:00 - Integration test: profile → theme loading
- [ ] 10:30 - All tests passing ✅

**11 AM Standup:**
- [ ] ChatGPT: "Research phase 100% COMPLETE ✅"
- [ ] Krita: "Design concepts finalized, interaction flow added"
- [ ] Copilot: "All backend tests passing (95+ tests)"

---

#### **Afternoon (1 PM - 5 PM): 4 hours**

**ChatGPT (0.5-1 hr)**
- [ ] 13:00 - Review Krita designs and provide UX feedback
  - Does chosen concept match best practices from research?
  - Messaging alignment with profile descriptions?
- [ ] 13:30 - Create summary in workspace: Research → Design → Copy alignment

**Krita (1.5-2 hrs)**
- [ ] 13:00 - Create final design specification: `workspace/designs/Phase2-ProfilePicker/Design-Spec.md`
  - Exact hex color codes
  - Font sizes and weights
  - Spacing and padding (dp values)
  - Animation timings (ms)
  - States (normal, hover, selected, disabled)
- [ ] 14:30 - Create edge-case mockups folder and add mockups for:
  - Long profile names (truncation handling)
  - Loading state (skeleton screens)
  - Scrolling (many profiles)

**Copilot (1.5-2 hrs)**
- [ ] 13:00 - Review Krita design exports
  - Extract color palette
  - Extract typography specifications
  - Identify all component states
- [ ] 13:30 - Create `workspace/designs/Phase2-ProfilePicker/Design-Handoff.md`
  - All visual specs in code-ready format
  - Components breakdown (ProfileCard structure)
  - Animation specifications (timing functions, durations)
  - Accessibility requirements
- [ ] 14:30 - Ask clarifying questions in workspace (resolved same day)

**4:30 PM Standup:**
- [ ] ChatGPT: "Research → Design alignment verified ✅"
- [ ] Krita: "Design spec complete, ready for implementation ✅"
- [ ] Copilot: "Design handoff documented, ready to code ✅"

**Day 2 End State:**
✅ Research 100% complete
✅ Design concepts finalized
✅ Design specification documented
✅ Design → Code handoff ready
📊 Progress: **50%**

---

### DAY 3 (WEDNESDAY): UI Implementation Starts + Design Review Prep

#### **Morning (9 AM - 12 PM): 3 hours**

**Copilot (3 hrs)**
- [ ] 09:00 - Create `ProfileCard.kt` composable
  - Renders profile name, description, icon
  - Styled according to Design-Spec.md
  - Clickable with selected state highlighting
  - Material Design 3 ripple effect
  - Supports dark/light modes
- [ ] 10:00 - Create `ProfilePickerDialog.kt` composable
  - Container for ProfileCards
  - Displays 6 profiles (or fewer)
  - Confirm/Cancel buttons
  - Smooth animations (card selection animation)
- [ ] 11:00 - Compile and check for errors (should compile cleanly)

**Krita (3 hrs)**
- [ ] 09:00 - Review Copilot's compiled APK screenshots (or emulator)
  - Compare to design mockups
  - Check colors, fonts, spacing
  - Identify any discrepancies
- [ ] 10:00 - Document findings in `workspace/designs/Phase2-ProfilePicker/Implementation-Review.md`
  - What matches ✅
  - What needs adjustment 🔄
  - Quick fixes vs. redesign items
- [ ] 11:00 - Create feedback mockup annotated with changes needed

**11 AM Standup:**
- [ ] Copilot: "ProfileCard + ProfilePickerDialog components built"
- [ ] Krita: "Design review 50% complete, feedback being compiled"
- [ ] Status: Handoff successful, no blockers

---

#### **Afternoon (1 PM - 5 PM): 4 hours**

**Copilot (3-3.5 hrs)**
- [ ] 13:00 - Create `ProfilePickerViewModel.kt`
  - Load profiles from repository
  - Handle user selection (track selected ID)
  - Save selection to DataStore
  - Emit theme changes
  - Handle first-run detection
- [ ] 14:00 - Modify `MainActivity.kt`
  - Detect first-run scenario
  - Show ProfilePickerDialog when needed
  - Load theme based on selected profile
  - Apply theme to entire app
- [ ] 14:45 - Test: Select profile → theme changes ✅
- [ ] 15:00 - Compile and check for errors

**Krita (1-1.5 hrs)**
- [ ] 13:00 - Review additional screenshots from Copilot
- [ ] 13:30 - Finalize feedback: Document all adjustments
- [ ] 14:30 - Create final design comparison chart (Design vs. Implementation)

**4:30 PM Standup:**
- [ ] Copilot: "ViewModel + MainActivity integration done, theme loading works"
- [ ] Krita: "Design review complete, minor tweaks recommended"
- [ ] Status: Implementation 70% complete, design feedback ready

**Day 3 End State:**
✅ ProfileCard component built
✅ ProfilePickerDialog component built
✅ ViewModel state management implemented
✅ MainActivity integration started
✅ Design review feedback compiled
📊 Progress: **70%**

---

### DAY 4 (THURSDAY): UI Complete + Testing Starts + Final Polish

#### **Morning (9 AM - 12 PM): 3 hours**

**Copilot (3 hrs)**
- [ ] 09:00 - Implement any design adjustments from Krita feedback
  - Color tweaks, spacing adjustments
  - Animation timing refinements
  - Accessibility improvements (focus states, contrast)
- [ ] 09:45 - Create UI test file: `ProfilePickerTest.kt`
  - Test: ProfileCards render correctly
  - Test: Selection updates UI state
  - Test: Confirm button saves profile
- [ ] 11:00 - Run UI tests in emulator
- [ ] 11:30 - All tests passing ✅

**Krita (1.5-2 hrs)**
- [ ] 09:00 - Create final edge-case mockups
  - Profile with very long name (truncation example)
  - Loading skeleton state
  - Multiple profiles scroll view
- [ ] 10:30 - Add all edge-case mockups to `workspace/designs/Phase2-ProfilePicker/Edge-Cases/`

**11 AM Standup:**
- [ ] Copilot: "UI implementation complete, design feedback implemented"
- [ ] Krita: "Edge-case designs finalized"

---

#### **Afternoon (1 PM - 5 PM): 4 hours**

**Copilot (4 hrs)**
- [ ] 13:00 - Full manual testing checklist:
  ```
  ✅ App launch (first time) → ProfilePicker shows
  ✅ Select profile A → card highlights
  ✅ Change to profile B → card updates, theme changes
  ✅ Confirm selection → picker closes
  ✅ Kill app, relaunch → same profile selected
  ✅ Switch system theme (light/dark) → app theme updates correctly
  ✅ Test all 6 profiles
  ✅ Check font sizes (accessibility)
  ✅ Check color contrast (WCAG AA standard)
  ✅ Check focus states (keyboard navigation)
  ```
- [ ] 14:00 - Write integration tests: `ProfileIntegrationTest.kt`
  - Profile selection → persistence
  - Profile → theme loading
  - First-run detection
- [ ] 14:45 - Code cleanup:
  - Remove debug logs
  - Add comments to complex logic
  - Run linter: `./gradlew lint`
  - Check code style
- [ ] 15:30 - Final compilation check: `./gradlew build` (or compile command)

**ChatGPT (1-1.5 hrs)**
- [ ] 13:00 - Review all copy and messaging in the UI
  - Are profile descriptions accurate?
  - Is button labeling clear?
  - Is help text sufficient?
- [ ] 14:00 - Document any copy suggestions in workspace

**4:30 PM Standup:**
- [ ] Copilot: "✅ All tests passing (unit + UI + integration)"
- [ ] Copilot: "✅ Manual testing complete, all scenarios verified"
- [ ] Copilot: "✅ Code lints cleanly, no warnings"
- [ ] ChatGPT: "✅ Copy review complete, messaging accurate"
- [ ] Overall: "Phase 2 implementation 95% complete"

**Day 4 End State:**
✅ All UI components complete
✅ All tests passing (100+ tests total)
✅ Design feedback implemented
✅ Manual testing complete
✅ No regressions in Phase 1
✅ Code lints cleanly
📊 Progress: **95%**

---

### DAY 5 (FRIDAY): Final Polish + Merge + Archive

#### **Morning (9 AM - 12 PM): 3 hours**

**Copilot (1.5-2 hrs)**
- [ ] 09:00 - Final code review (self-review):
  - Read through all new code
  - Check for any missed edge cases
  - Verify test coverage (should be ≥80%)
  - Review commit messages
- [ ] 09:45 - Create comprehensive git commit(s):
  ```
  feat: add UserProfile data model and repository
  
  - Implement UserProfile data class with 7 fields
  - Create ProfileRepository interface
  - Implement DataStore-based ProfileRepository
  - Add comprehensive tests (50+ test cases)
  - Test coverage: 95%
  
  Design spec: workspace/designs/Phase2-ProfilePicker/Design-Spec.md
  Related to: feature/phase2-profiles

  feat: add ProfilePicker UI components and ViewModel
  
  - Implement ProfileCard composable
  - Implement ProfilePickerDialog composable
  - Implement ProfilePickerViewModel
  - Add Material Design 3 styling
  - Support light/dark themes
  - Add ProfilePickerTest (20+ test cases)
  - Accessibility: AA standard
  
  Design spec: workspace/designs/Phase2-ProfilePicker/Design-Spec.md
  Related to: feature/phase2-profiles

  feat: integrate ProfilePicker with MainActivity and theme system
  
  - Detect first-run scenario
  - Show ProfilePicker dialog on first launch
  - Load profile-specific theme
  - Persist profile selection
  - Add integration tests
  - Zero regressions in Phase 1 features
  
  Design spec: workspace/designs/Phase2-ProfilePicker/Design-Spec.md
  Related to: feature/phase2-profiles
  ```
- [ ] 11:00 - Push to git: `git push origin feature/phase2-profiles`

**Krita (2-2.5 hrs)**
- [ ] 09:00 - Prepare all design files for archival
- [ ] 09:30 - Create final summary: `workspace/designs/Phase2-ProfilePicker/Design-Summary.md`
  - What was designed
  - Design decisions made
  - Final concept chosen and why
  - Key iterations
  - Files generated
- [ ] 10:30 - Move all Phase 2 design files to archive:
  - From: `workspace/designs/Phase2-ProfilePicker/`
  - To: `workspace/archive/Phase2-Complete/Designs/`
- [ ] 11:00 - Verify all files moved and organized

**ChatGPT (1 hr)**
- [ ] 09:00 - Create research summary: `workspace/archive/Phase2-Complete/Research-Summary.md`
  - What was researched
  - Key findings
  - UX patterns identified
  - Messaging recommendations used
- [ ] 10:00 - Provide final sign-off on copy/messaging in Phase 2

**11 AM Standup:**
- [ ] Copilot: "Code ready for merge"
- [ ] Krita: "Designs archived"
- [ ] ChatGPT: "Research archived"

---

#### **Afternoon (1 PM - 5 PM): 2-3 hours**

**Copilot (1-1.5 hrs)**
- [ ] 13:00 - Create Pull Request (GitHub)
  - Title: "Phase 2: Implement Profile System and Identity"
  - Description:
    - What was added (components, features, tests)
    - Design spec link
    - Testing done (95+ tests passing)
    - Screenshots (before/after)
    - Design vs. Implementation comparison
  - Request review
- [ ] 13:30 - If self-review approves, merge to main branch:
  - Merge PR to main
  - Delete feature branch
  - Verify build passes on main

**All Teams (1 hr)**
- [ ] 14:00 - Create Phase 2 completion summary:
  - File: `workspace/PHASE2_COMPLETION_SUMMARY.md`
  - Deliverables checklist ✅
  - Metrics (95+ tests, 85% coverage, zero regressions)
  - Timeline actual vs. planned
  - Next steps (Phase 3 kickoff)
  - Lessons learned
- [ ] 14:30 - Sign-off: All tasks complete
- [ ] 15:00 - Celebrate! 🎉

**4:30 PM Standup:**
- [ ] All Teams: "Phase 2 ✅ COMPLETE"
- [ ] Status: Ready to start Phase 3

**Day 5 End State:**
✅ All code merged to main
✅ All tests passing on main
✅ All designs archived
✅ All research archived
✅ PR merged and closed
✅ Phase 2 completion documented
📊 Progress: **100%** ✅

---

## 📊 TIME ALLOCATION (Realistic)

```
RESEARCH (ChatGPT):       8 hours
  Day 1: 3 hrs
  Day 2: 3 hrs
  Day 4: 1 hr
  Day 5: 1 hr

DESIGN (Krita):          16 hours
  Day 1: 2 hrs
  Day 2: 4 hrs
  Day 3: 3 hrs
  Day 4: 3 hrs
  Day 5: 2.5 hrs

DEVELOPMENT (Copilot):   22 hours
  Day 1: 2.5 hrs
  Day 2: 2.5 hrs
  Day 3: 4 hrs
  Day 4: 8 hrs
  Day 5: 4 hrs

TOTAL:                   46 hours
  Per day:               ~9 hours
  Per person:            15-16 hours
  Overlap (parallelization): 46 hrs (not sequential!)
```

---

## 🎯 KEY MILESTONES

| Day | Milestone | Status |
|-----|-----------|--------|
| Day 1 | Research started, Designs roughed, Backend foundation | ⏳ |
| Day 2 | Research ✅, Designs ✅, Backend tests ✅ | ⏳ |
| Day 3 | UI components built, Design review started | ⏳ |
| Day 4 | All components ✅, All tests ✅, Manual testing ✅ | ⏳ |
| Day 5 | Code merged, Archive complete, Phase 2 ✅ | ⏳ |

---

## 🚨 CHECKPOINT GATES

**Day 2 End:** Must have design + research ready for handoff
- If not: Day 3 starts late, could slip week
- Mitigation: Prioritize design spec completion Day 2

**Day 3 End:** UI components must compile and load
- If not: Day 4-5 testing will fail, could slip week
- Mitigation: Daily compilation checks

**Day 4 End:** All tests passing and manual testing complete
- If not: Day 5 merge gets blocked
- Mitigation: Dedicated 4-hour testing block

**Day 5 Noon:** Code merged, archive complete
- If not: Phase 2 incomplete, Phase 3 delayed
- Mitigation: Get this done by lunch Friday

---

## 💬 Daily Communication

**9 AM Standup (15 min)**
- [ ] ChatGPT: What I completed, what's next
- [ ] Krita: What I completed, what's next
- [ ] Copilot: What I completed, what's next
- [ ] Any blockers or dependencies?

**4:30 PM Standup (15 min)**
- [ ] Progress update on today's goals
- [ ] Tomorrow's priorities
- [ ] Blockers to resolve overnight?

**Async Updates**
- Workspace channel: Screenshots, files, questions
- Design handoff: `Design-Handoff.md` updated daily
- Code reviews: Same day turnaround

---

## 📝 TEMPLATES TO USE

**Daily Standup Template:**
```
📅 [DATE]: Phase 2 Daily Standup

✅ COMPLETED TODAY:
- [ChatGPT] [Task]
- [Krita] [Task]
- [Copilot] [Task]

🔄 IN PROGRESS:
- [ChatGPT] [Task] (expected: 2 hrs)
- [Krita] [Task] (expected: 3 hrs)
- [Copilot] [Task] (expected: 4 hrs)

🚧 BLOCKERS:
- [Issue] (impact, resolution)

📈 % COMPLETE: X%

⏭️ TOMORROW:
- [Task 1]
- [Task 2]
```

**Design Handoff Template:**
```
# Design Handoff: [Component Name]

## Visual Specifications
- Colors: #FFF (hex code format)
- Typography: [Font family, 16sp, weight 600]
- Spacing: 16dp padding, 8dp gap

## Component States
- **Normal:** [description + reference image]
- **Hover:** [description + reference image]
- **Selected:** [description + reference image]
- **Disabled:** [description + reference image]

## Animations
- Selection animation: 300ms ease-out
- Fade transition: 200ms linear

## Questions for Copilot
- [Question 1]
- [Question 2]
```

**Testing Checklist Template:**
```
# Phase 2 Testing Checklist

## Unit Tests
- [ ] Profile save/retrieve: 15 tests ✅
- [ ] First-run detection: 5 tests ✅
- [ ] Theme loading: 8 tests ✅

## UI Tests
- [ ] ProfileCard render: 5 tests ✅
- [ ] Selection state: 4 tests ✅
- [ ] Dialog open/close: 3 tests ✅

## Integration Tests
- [ ] Profile → theme: ✅
- [ ] Persistence: ✅
- [ ] First-run flow: ✅

## Manual Tests
- [ ] Scenario 1: ✅
- [ ] Scenario 2: ✅
- [ ] Edge case 1: ✅

## Regression Tests
- [ ] Phase 1 theme system still works: ✅
- [ ] No new crashes: ✅
- [ ] No new warnings: ✅

TOTAL: 50+ test cases passing ✅
```

---

## 🎉 PHASE 2 COMPLETE!

**When Day 5 at 5 PM hits:**
- ✅ Code merged to main
- ✅ 95+ tests passing
- ✅ Designs archived
- ✅ Research archived
- ✅ Documentation complete
- ✅ Zero regressions
- ✅ Ready for Phase 3

**Next Step:** Phase 3 Kickoff (Customization & Settings)
- Estimated start: Following Monday
- Expected duration: 2-3 weeks
- Target completion: Mid-January 2027

---

**Last Updated:** 2026-12-03  
**Status:** Ready to execute  
**Timeline:** Firm (concurrent work reduces risk)

