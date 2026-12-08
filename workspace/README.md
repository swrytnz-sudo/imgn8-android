# Copilot + Krita + ChatGPT Workspace

**Primary Location:** `/home/useurimgn8n/IMGN8N/workspace/`  
**Backup Location:** `/media/useurimgn8n/1TB/workspace/`

This is a designated collaborative workspace for IMGN8N design and development, integrating work across three tools:
- **Copilot** (VS Code) — Implementation, documentation, code review
- **Krita** — Design, UI mockups, visual assets
- **ChatGPT** — Ideation, research, copywriting, brainstorming

---

## Folder Structure

### **projects/**
Active work items, implementation tasks, and project phases
- Subdirectories by phase (Phase 1, Phase 2, etc.)
- Current sprint or feature branches
- Project milestones and deliverables

### **designs/**
Krita files, UI mockups, visual assets
- `.kra` project files (native Krita format)
- Exported PNG/SVG assets
- Design system documentation
- Color palettes, typography guides
- Wireframes and prototypes
- [Design actions and change history](designs/DESIGN_ACTIONS.md)

### **prompts/**
ChatGPT conversations, prompt templates, ideation notes
- Conversation exports from ChatGPT
- Reusable prompt templates
- Brainstorming sessions
- Research summaries
- Copy and content outlines

### **outputs/**
Final deliverables and polished artifacts
- Compiled assets for release
- Generated code and documentation
- Design exports (hi-res PNG, SVG, PDF)
- Release notes and summaries

### **reference/**
Research, inspiration, and external resources
- Market research
- Competitor analysis
- Design inspiration (screenshots, links)
- Technical specifications
- External documentation

### **archive/**
Completed work, previous phases, historical context
- Phase 1 work (now complete)
- Previous design iterations
- Deprecated implementations
- Historical documentation

---

## Workflow

### For **Copilot** (Code & Documentation)
1. Create feature branches in `projects/[phase]/`
2. Write implementation code and unit tests
3. Document decisions in `docs/` or relevant `reference/` sections
4. Export final code artifacts to `outputs/`

### For **Krita** (Design & Assets)
1. Create new `.kra` projects in `designs/`
2. Use consistent naming: `[Feature]-[Version].kra`
3. Export mockups and assets to `outputs/`
4. Keep design system files in `designs/system/`

### For **ChatGPT** (Ideation & Research)
1. Save conversation exports to `prompts/[topic]/`
2. Use templates from `prompts/templates/`
3. Summarize key insights to `reference/research/`
4. Share brainstorm results with team via `outputs/`

---

## Collaboration Tips

- **Daily sync:** Check all three folders for updates before starting work
- **Version control:** Use clear naming conventions (e.g., `feature-v1`, `feature-v2`)
- **Cross-tool handoff:** When moving work between tools, create a summary in the destination folder
- **Backup cadence:** Push updates to 1TB backup weekly
- **Shared context:** Keep README files in each subfolder explaining current state

---

## Quick Links

- [Weekly schedule](WEEKLY_SCHEDULE.md)
- **Main Project:** `/home/useurimgn8n/IMGN8N/`
- **Documentation:** `/home/useurimgn8n/IMGN8N/docs/`
- **Launcher Code:** `/home/useurimgn8n/IMGN8N/launcher/`
- **Backup on 1TB:** `/media/useurimgn8n/1TB/workspace/`

---

## Getting Started

1. Open this workspace in your favorite editor or file manager
2. Start with `projects/` for current phase work
3. Use `prompts/` to capture ChatGPT conversations
4. Save design mockups to `designs/`
5. Move finalized work to `outputs/`
6. Sync to 1TB weekly

---

**Last Updated:** 2026-12-02  
**Maintained By:** Copilot
