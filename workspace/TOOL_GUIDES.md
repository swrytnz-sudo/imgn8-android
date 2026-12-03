# Tool Integration Guides

## Copilot (VS Code + Copilot SDK)

### Quick Setup
1. Open `/home/useurimgn8n/IMGN8N` as your workspace in VS Code
2. This workspace includes the launcher code and documentation

### Key Directories
- `launcher/` — Android launcher implementation
- `docs/` — Implementation audit, planning, design specs
- `workspace/` — Collaborative artifacts (this directory)

### Workflow
1. Create feature branches for new work
2. Write code with test coverage
3. Document decisions in `docs/`
4. Export finalized assets to `workspace/outputs/`

### Commands
```bash
cd /home/useurimgn8n/IMGN8N

# View current implementation status
cat docs/IMPLEMENTATION_AUDIT.md

# Check planning and roadmap
cat docs/PLAN_MAPPING.md

# Run tests (requires Java SDK)
./gradlew testDebugUnitTest
```

---

## Krita (Digital Art & Design)

### Quick Setup
1. Open Krita
2. Set workspace root to `/home/useurimgn8n/IMGN8N/workspace/designs/`
3. Configure auto-save to backup location

### Key Directories
- `workspace/designs/` — All `.kra` project files
- `workspace/designs/system/` — Design system (colors, typography, components)
- `workspace/outputs/` — Export hi-res assets here

### Naming Convention
```
[Feature]-[Component]-[Version].kra
Examples:
  - ProfilePicker-Dialog-v1.kra
  - HomeScreen-Mockup-v2.kra
  - DesignSystem-Colors-v1.kra
```

### Workflow
1. Create new project in `workspace/designs/`
2. Keep versions with incremental naming
3. Export mockups as PNG/SVG to `workspace/outputs/`
4. Keep design notes in layer names and comments
5. Sync to `workspace/archive/` when phase complete

### Quick Actions
- **New Project:** File → New → Set location to `workspace/designs/`
- **Export:** File → Export As → `workspace/outputs/[name].png`
- **Archive:** Move completed `.kra` to `workspace/archive/`

---

## ChatGPT (AI Ideation & Research)

### Quick Setup
1. Use ChatGPT at https://chatgpt.com
2. Create a folder in `workspace/prompts/` for your conversation topics
3. Export conversations as markdown files

### Key Directories
- `workspace/prompts/` — Save all conversations here
- `workspace/prompts/templates/` — Reusable prompt templates
- `workspace/reference/` — Key insights from research

### Naming Convention
```
[Topic]-[Date]-[Purpose].md
Examples:
  - ProfilePicker-Strategy-2026-12-02.md
  - UIDesign-Inspiration-2026-12-02.md
  - ContentCopy-Onboarding-2026-12-02.md
```

### Workflow
1. Use ChatGPT for ideation, research, copywriting
2. Export or save key conversations to `workspace/prompts/`
3. Summarize key decisions in conversation file header
4. Link back to Copilot work and Krita designs
5. Archive completed conversations in `workspace/archive/`

### Useful Prompts

**For Ideation:**
```
You are a UX designer for IMGN8N, an Android launcher focused on 
productivity and personalization. Help me brainstorm features for:
[Topic]

Constraints:
- Target audience: [Profile type]
- Technical platform: Android launcher
- Design system: Material Design 3

Please provide:
1. Three unique feature approaches
2. Pro/con analysis
3. User story for each
4. Implementation complexity estimate
```

**For Research:**
```
Research best practices for [Topic] in mobile apps.
Focus on:
- User behavior patterns
- Accessibility considerations
- Performance implications
- Design trends (2024-2026)

Provide sources and links where possible.
```

**For Copywriting:**
```
Write [copy type] for IMGN8N launcher targeting [user profile].
Key messaging pillars:
1. [Pillar 1]
2. [Pillar 2]
3. [Pillar 3]

Tone: [Friendly/Professional/Casual/Other]
Character: [Name/Personality]
```

---

## Cross-Tool Workflow Example

### Phase 2 Profile Picker Feature

1. **Copilot** — Create feature branch `feature/profile-picker-ui`
2. **ChatGPT** — Brainstorm profile types and user personas
   - Save to `workspace/prompts/ProfilePicker-Strategy.md`
3. **Krita** — Design UI mockups based on research
   - Create `workspace/designs/ProfilePicker-Dialog-v1.kra`
   - Export to `workspace/outputs/ProfilePicker-*.png`
4. **Copilot** — Implement based on design
   - Reference Krita mockups in code comments
   - Add UI components to `launcher/app/src/main/`
   - Write tests with ChatGPT research insights
5. **All tools** — Move completed work to `workspace/archive/`

---

## Collaboration Checklist

- [ ] Daily: Check all three tool folders for new updates
- [ ] Before starting: Read previous session notes in relevant folder
- [ ] During work: Keep README files current in each subfolder
- [ ] On completion: Move to `outputs/` with summary
- [ ] Weekly: Back up to 1TB drive (`/media/useurimgn8n/1TB/workspace/`)
- [ ] After phase: Archive to `archive/` with completion notes

---

## Sync to 1TB Backup

### Manual Sync
```bash
# From Copilot/terminal
cp -r /home/useurimgn8n/IMGN8N/workspace/* /media/useurimgn8n/1TB/workspace/
```

### Via Krita
1. Set auto-save to `/media/useurimgn8n/1TB/workspace/designs/`
2. Periodically export to both locations

### From ChatGPT
1. Download conversation exports
2. Save to both `workspace/prompts/` and `/media/useurimgn8n/1TB/workspace/prompts/`

---

**Last Updated:** 2026-12-02  
**Setup By:** Copilot
