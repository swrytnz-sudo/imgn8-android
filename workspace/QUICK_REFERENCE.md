# Quick Reference Guide

**Last Updated:** 2026-12-02  
**Workspace Version:** 1.0

---

## 🚀 Launch Options

### Option 1: Desktop Shortcut (Easiest)
Click the **IMGN8N-Workspace** icon on your desktop → Opens file manager to workspace

### Option 2: Terminal
```bash
cd /home/useurimgn8n/IMGN8N/workspace
```

### Option 3: VS Code (For Copilot)
```bash
code /home/useurimgn8n/IMGN8N
```

### Option 4: Krita (For Design)
1. Open Krita
2. File → Open Project
3. Navigate to: `/home/useurimgn8n/IMGN8N/workspace/designs/`

---

## 📋 Folder Quick Links

| Folder | Purpose | Add Files Here | Export To |
|--------|---------|----------------|-----------|
| **projects/** | Code, tasks, features | Copilot work | outputs/ |
| **designs/** | Krita files, mockups | .kra files | outputs/ |
| **prompts/** | ChatGPT conversations | Markdown files | reference/ |
| **outputs/** | Final deliverables | Exports only | — |
| **reference/** | Research, inspiration | Research docs | archive/ |
| **archive/** | Completed phases | Final versioned | — |

---

## 🎨 Krita Workflow

### Create New Design
```
1. Open Krita
2. File → New
3. Set location: workspace/designs/
4. Name: [Feature]-[Component]-[Version].kra
   Example: ProfilePicker-Dialog-v1.kra
5. Work on design
6. File → Export As → workspace/outputs/[name].png
```

### Save & Backup
```
Krita:
  - File → Save (saves to workspace/designs/)
  - File → Export (saves to workspace/outputs/)
  - Edit → Preferences → Files → Set backup location

Manual Sync:
  cp -r workspace/designs/* /media/useurimgn8n/1TB/workspace/designs/
```

### Export for Web/Code
```
1. Design complete in workspace/designs/[name].kra
2. File → Export As
3. Choose: PNG (hi-res), SVG (vectors), or PDF (print)
4. Save to: workspace/outputs/
5. Reference in Copilot code with link
```

---

## 💬 ChatGPT Workflow

### Save Conversation
```
1. Use ChatGPT at https://chatgpt.com
2. Have conversation about your feature/design
3. Click "Share" or export conversation
4. Save as: workspace/prompts/[Topic]-[Date].md
   Example: ProfilePicker-Strategy-2026-12-02.md
```

### Create Summary Document
```
1. Create file: workspace/reference/[Topic]-Summary.md
2. Include:
   - Key decisions made
   - User insights discovered
   - Design recommendations
   - Links to full conversations
3. Keep for future reference
```

### Reuse Prompts
```
# Browse templates
ls workspace/prompts/templates/

# Copy a template
cp workspace/prompts/templates/[template].txt workspace/prompts/

# Use in ChatGPT
# (paste content and modify for your needs)
```

---

## 💻 Copilot Workflow

### Start New Feature
```bash
cd /home/useurimgn8n/IMGN8N

# Create feature branch
git checkout -b feature/[name]

# Create feature doc
mkdir -p workspace/projects/[phase]/[feature]
touch workspace/projects/[phase]/[feature]/README.md

# Reference research & designs
# - Link to workspace/prompts/ for ChatGPT insights
# - Link to workspace/outputs/ for Krita mockups
# - Link to workspace/reference/ for research
```

### Export Completed Code
```bash
# After feature is complete and tested
cp src/[files] /home/useurimgn8n/IMGN8N/workspace/outputs/

# Document in outputs/[feature]-README.md:
# - What was implemented
# - Files changed
# - Testing performed
# - Known limitations
```

### Archive Phase
```bash
# When phase is complete
mv workspace/projects/Phase1/* workspace/archive/Phase1-Complete/
# Document with PHASE_SUMMARY.md
```

---

## 🔄 Daily Checklist

### Morning (5 min)
- [ ] Check all three folders for updates
- [ ] Read previous day's notes
- [ ] Review current phase status

### During Work
- [ ] Save frequently (all tools auto-save)
- [ ] Keep README updated in working folder
- [ ] Cross-reference between tools
- [ ] Add notes to .md files

### End of Day (5 min)
- [ ] Commit any code changes
- [ ] Write quick summary in folder README
- [ ] Backup to 1TB (weekly minimum)
- [ ] Archive completed items

---

## 📁 File Naming Conventions

### For Krita
```
[Feature]-[Component]-v[number].kra
Examples:
  ProfilePicker-Dialog-v1.kra
  HomeScreen-Mockup-v2.kra
  DesignSystem-Colors-v1.kra
```

### For ChatGPT
```
[Topic]-[Purpose]-[Date].md
Examples:
  ProfilePicker-Strategy-2026-12-02.md
  UIDesign-Inspiration-2026-12-02.md
  ContentCopy-Onboarding-2026-12-02.md
```

### For Copilot
```
[Feature]-[Type][-Date].[ext]
Examples:
  profile-picker-implementation.kt
  profile-preferences-test.kt
  README-phase2-planning.md
```

---

## ⌨️ Keyboard Shortcuts

### File Manager (Linux/GNOME)
| Action | Shortcut |
|--------|----------|
| Open terminal here | Ctrl+Alt+T |
| New folder | Ctrl+Shift+N |
| Delete | Delete |
| Rename | F2 |

### VS Code (Copilot)
| Action | Shortcut |
|--------|----------|
| Command palette | Cmd+K or Ctrl+K |
| New file | Cmd+N or Ctrl+N |
| Save | Cmd+S or Ctrl+S |
| Git commit | Cmd+Shift+G or Ctrl+Shift+G |

### Krita (Design)
| Action | Shortcut |
|--------|----------|
| New project | Ctrl+N |
| Open | Ctrl+O |
| Save | Ctrl+S |
| Export | Shift+Ctrl+E |
| Undo | Ctrl+Z |
| Redo | Ctrl+Shift+Z |

---

## 🔗 Important Paths

```
Main Workspace:        /home/useurimgn8n/IMGN8N/workspace/
1TB Backup:            /media/useurimgn8n/1TB/workspace/
Main Project:          /home/useurimgn8n/IMGN8N/
Documentation:         /home/useurimgn8n/IMGN8N/docs/
Launcher Code:         /home/useurimgn8n/IMGN8N/launcher/
Desktop Shortcut:      /home/useurimgn8n/Desktop/IMGN8N-Workspace.desktop
Applications Menu:     /home/useurimgn8n/.local/share/applications/imgn8n-workspace.desktop
```

---

## 🆘 Troubleshooting

### Workspace not opening?
```bash
# Try opening directly
nautilus /home/useurimgn8n/IMGN8N/workspace

# Or via terminal
cd /home/useurimgn8n/IMGN8N/workspace && ls
```

### Can't find my files?
```bash
# Search all workspace folders
find /home/useurimgn8n/IMGN8N/workspace -name "*your-filename*"

# Check 1TB backup
find /media/useurimgn8n/1TB/workspace -name "*your-filename*"
```

### Need to sync to 1TB?
```bash
# Full sync
cp -r /home/useurimgn8n/IMGN8N/workspace/* /media/useurimgn8n/1TB/workspace/

# Specific folder
cp -r /home/useurimgn8n/IMGN8N/workspace/designs/* /media/useurimgn8n/1TB/workspace/designs/
```

### Lost desktop shortcut?
```bash
# Recreate it
cp /home/useurimgn8n/.local/share/applications/imgn8n-workspace.desktop /home/useurimgn8n/Desktop/
chmod +x /home/useurimgn8n/Desktop/IMGN8N-Workspace.desktop
```

---

## 📚 Reference Documents

**Start Here:**
- workspace/README.md — Workspace overview
- workspace/TOOL_GUIDES.md — Tool integration guides
- workspace/SETUP_COMPLETE.md — Setup verification

**Project Documentation:**
- docs/IMPLEMENTATION_AUDIT.md — Technical baseline
- docs/PLAN_MAPPING.md — Roadmap and phases
- docs/design/CLOUD_IDENTITY.md — Phase 2 design

**All Documentation:**
- docs/README.md — Complete documentation index

---

## 🎯 Next Actions

1. **Open workspace** using desktop shortcut
2. **Read** workspace/README.md (5 min)
3. **Review** workspace/TOOL_GUIDES.md for your role (5 min)
4. **Check** docs/PLAN_MAPPING.md for current phase (5 min)
5. **Start working** in projects/, designs/, or prompts/

---

**Setup Date:** 2026-12-02  
**Version:** 1.0  
**Status:** ✅ Production Ready

For questions, see workspace/README.md or docs/README.md
