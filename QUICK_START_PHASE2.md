# QUICK START: PHASE 2 TIMELINE REFERENCE

**Status:** ✅ Ready to Execute  
**Duration:** 1 week (5 business days)  
**Teams:** Copilot (Dev) + Krita (Design) + ChatGPT (Research)

---

## 📋 MASTER DOCUMENT INDEX

| Document | Purpose | Read Time | Priority |
|----------|---------|-----------|----------|
| **PHASE2_EXECUTION_GUIDE.md** | Complete workflow with all details | 20 min | 🔴 START HERE |
| **PHASE2_DAY_BY_DAY.md** | Hour-by-hour daily breakdown | 15 min | 🔴 THEN READ THIS |
| **PROGRESS_REPORT.md** | Context: Where Phase 1 ended | 10 min | 🟡 Background |
| **PROJECT_STATUS.md** | Executive summary with metrics | 5 min | 🟡 Overview |
| **TIMELINE.txt** | Week-by-week visual schedule | 5 min | 🟡 Context |

---

## 🎯 ONE-PAGE QUICK START

### Phase 2: What We're Building
✅ User profile selector (6 profiles)  
✅ Profile persistence (survives restart)  
✅ Profile-specific theme (LIGHT/DARK/SYSTEM)  
✅ First-run onboarding flow  

### Timeline: 5 Business Days
```
Day 1: Research + Design concepts + Backend foundation     (30% done)
Day 2: Research complete + Refined designs + Tests         (50% done)
Day 3: UI components built + Design review                 (70% done)
Day 4: All tests passing + Manual testing complete         (95% done)
Day 5: Code merged + Files archived + Phase 2 ✅            (100% done)
```

### Time Allocation
- **ChatGPT:** 8 hours (research + messaging)
- **Krita:** 16 hours (design concepts + spec)
- **Copilot:** 22 hours (backend + UI + testing)
- **Total:** 46 hours (concurrent, not sequential)

### Success Criteria
- ✅ Profile picker shows on first run
- ✅ Selection persists across app restart
- ✅ Theme changes with profile
- ✅ 95+ tests passing
- ✅ Code merged to main
- ✅ Zero regressions in Phase 1

---

## 👥 ROLE-SPECIFIC QUICK START

### For Copilot (Developer)
1. Read: PHASE2_EXECUTION_GUIDE.md "Architecture" section
2. Follow: PHASE2_DAY_BY_DAY.md "Copilot tasks each day"
3. Build: 7 Kotlin files (models + UI + tests)
4. Test: 95+ unit/UI/integration tests
5. Merge: To main branch on Day 5

**Files to create:** 7 total  
**Tests to write:** 95+ total  
**Time allocated:** 22 hours  

### For Krita (Designer)
1. Read: PHASE2_EXECUTION_GUIDE.md "Design → Code Handoff"
2. Follow: PHASE2_DAY_BY_DAY.md "Krita tasks each day"
3. Create: 3 design concepts (Day 1-2)
4. Refine: Design specification (Day 2-3)
5. Review: Implementation vs. design (Day 4)

**Concepts:** 3 (with light/dark variants)  
**Specifications:** Detailed color/font/spacing guide  
**Time allocated:** 16 hours

### For ChatGPT (Researcher)
1. Read: PHASE2_EXECUTION_GUIDE.md "ChatGPT tasks"
2. Follow: PHASE2_DAY_BY_DAY.md "Research phase"
3. Research: User personas + UX patterns (Day 1-2)
4. Document: Profile strategy + messaging (Day 1-2)
5. Review: Copy and alignment (Day 4)

**Research outputs:** 3 markdown files  
**Key deliverables:** Profile-Strategy.md, UX-Patterns.md, Messaging-Guide.md  
**Time allocated:** 8 hours

---

## 📅 WEEKLY CALENDAR

```
MONDAY (Day 1)        TUESDAY (Day 2)       WEDNESDAY (Day 3)
Research ✓            Research ✅ DONE       UI BUILD ✓
Design roughed ✓      Design refined ✓      Design SPEC ✅
Backend started ✓     Backend ✅ DONE       Testing started ✓

THURSDAY (Day 4)      FRIDAY (Day 5)
All tests ✅          MERGE ✅
Manual testing ✅     ARCHIVE ✅
No issues 🎉          COMPLETE 🎉
```

---

## 🔄 HANDOFF SEQUENCE

```
Day 1-2: RESEARCH → provides findings for design/code
Day 2-3: DESIGN SPEC → provides colors/fonts/spacing to code
Day 3-4: CODE → produces screenshots for design review
Day 4-5: TESTING → validates everything before merge
Day 5: ARCHIVE → organize all deliverables
```

---

## ✅ DAILY CHECKLIST

### Day 1
- [ ] ChatGPT: Research started, findings documented
- [ ] Krita: 3 concepts sketched with variants
- [ ] Copilot: Backend models written, tests started

### Day 2
- [ ] ChatGPT: Research complete, handoff doc ready
- [ ] Krita: Designs refined, spec started
- [ ] Copilot: All backend tests passing

### Day 3
- [ ] ChatGPT: Alignment review complete
- [ ] Krita: Design spec finished, handed to code
- [ ] Copilot: UI components built, compiling

### Day 4
- [ ] ChatGPT: Copy review done
- [ ] Krita: Edge cases designed
- [ ] Copilot: 95+ tests passing, manual testing complete

### Day 5
- [ ] ChatGPT: Archive summary done
- [ ] Krita: Files archived
- [ ] Copilot: Code merged, build passes

---

## 🚨 CHECKPOINT GATES (Must Pass to Continue)

**Day 2 End:** Design + Research readable for code handoff  
**Day 3 End:** UI components compile and load in emulator  
**Day 4 End:** All tests passing and manual testing complete  
**Day 5 Noon:** Code merged, archive complete  

If any checkpoint fails → escalate same day

---

## 📂 FILE STRUCTURE (What Gets Created)

**Code:**
```
launcher/app/src/main/kotlin/com/imgn8/launcher/
├── domain/model/UserProfile.kt [NEW]
├── data/preferences/ProfilePreferences.kt [NEW]
├── data/repository/ProfileRepository.kt [NEW]
├── ui/profile/ProfileCard.kt [NEW]
├── ui/profile/ProfilePickerDialog.kt [NEW]
├── ui/profile/ProfilePickerViewModel.kt [NEW]
└── MainActivity.kt [MODIFIED]
```

**Tests:**
```
launcher/app/src/test/kotlin/.../ProfileRepositoryTest.kt [NEW]
launcher/app/src/androidTest/kotlin/.../ProfilePickerTest.kt [NEW]
launcher/app/src/.../ProfileIntegrationTest.kt [NEW]
```

**Design:**
```
workspace/designs/Phase2-ProfilePicker/
├── Concept-A/B/C.png [NEW - with light/dark]
├── Design-Spec.md [NEW]
├── Design-Handoff.md [NEW]
└── Edge-Cases/ [NEW]
```

**Research:**
```
workspace/prompts/Phase2-Research/
├── Profile-Strategy.md [NEW]
├── UX-Patterns.md [NEW]
└── Messaging-Guide.md [NEW]
```

---

## 🎯 SUCCESS METRICS

| Metric | Target | How to Measure |
|--------|--------|----------------|
| Test Coverage | ≥85% | `./gradlew test` report |
| Test Count | 95+ | Sum of unit + UI + integration |
| Regressions | 0 | Phase 1 theme system still works |
| Design Match | 100% | Visual comparison by designer |
| Merge Gate | All pass | PR review before merge |

---

## 🆘 BLOCKERS & RESOLUTION

| Blocker | Resolution Time | Escalation |
|---------|-----------------|------------|
| Design ambiguity | Same day | Update Design-Handoff.md |
| Test failure | Same day | Add to failing tests list |
| Code issue | Same day | Pair with another dev |
| Design change needed | Next morning | Replan Day 4 tasks |

---

## 📞 COMMUNICATION CHANNELS

- **Daily Standup:** 9 AM + 4:30 PM UTC (15 min each)
- **Design Handoff:** `workspace/designs/.../Design-Handoff.md`
- **Questions:** Workspace channel (same day response)
- **Blockers:** `workspace/BLOCKERS.md` (immediate)

---

## 🎉 PHASE 2 COMPLETE MEANS

✅ User profile picker works end-to-end  
✅ 95+ automated tests all passing  
✅ Design and code match (reviewed)  
✅ Zero regressions in Phase 1 features  
✅ Code merged to main branch  
✅ All design/research files archived  
✅ Documentation complete  

**Result:** MVP profile system ready for Phase 3  
**Next Step:** Phase 3 Kickoff (Customization & Settings)

---

## 📖 HOW TO USE THIS DOCUMENT

1. **5 min:** Read this entire page
2. **20 min:** Read PHASE2_EXECUTION_GUIDE.md
3. **15 min:** Read PHASE2_DAY_BY_DAY.md
4. **Jump to** your role's section and start Day 1

**Total onboarding:** ~40 minutes

---

## 🚀 START HERE

**Before Day 1:**
- [ ] Read this entire Quick Start
- [ ] Read PHASE2_EXECUTION_GUIDE.md
- [ ] Read PHASE2_DAY_BY_DAY.md
- [ ] Find your role and read the daily tasks
- [ ] 15-minute setup meeting (verify everyone ready)

**Day 1 at 9 AM:**
- [ ] All tools operational (Krita, ChatGPT access, Copilot connected)
- [ ] Git branch created: `feature/phase2-profiles`
- [ ] Workspace folders ready
- [ ] First daily standup

**Go!** 🚀

---

## 📊 QUICK FACTS

- **Phases complete:** 1 of 3 (33%)
- **Phase 1 quality:** 100% theme system working
- **Phase 2 effort:** 1 week (concurrent work)
- **Phase 2 scope:** Profile system (6 profiles)
- **Phase 2 output:** Working feature + 95+ tests
- **MVP target:** 3-5 weeks from owner approval
- **Teams:** 3 people (dev + design + research)
- **Workflow:** Parallel (not sequential)

---

**Last Updated:** 2026-12-03  
**Status:** ✅ Ready to Execute  
**Next:** Await owner approval → Start Day 1 → Phase 2 ✅

