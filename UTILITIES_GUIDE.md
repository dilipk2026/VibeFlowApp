# VibeFlow 2.0 — More Section & Utility Features Guide

## 1. Overview
The **VibeFlow 2.0 More Utility Hub** (`MoreFragment.java` & `fragment_more.xml`) categorizes all application tools into 3 clear sections: Productivity & Planning, Creativity & Search, and Application & System.

---

## 2. Categorized Feature Cards
- **Productivity & Planning**:
  - Daily Habits (`HabitsDialog.java`)
  - Sticky Notes (`StickyNotesDialog.java`)
  - Personal Journal (`JournalDialog.java`)
  - Alarms & Timers (`AlarmsFragment.java`)
- **Creativity & Search**:
  - VibeDraw Pad (`DrawingDialog.java`)
  - Global Search (`GlobalSearchDialog.java`)
- **Application & System**:
  - Home Screen Widgets Guide (`WidgetGuideDialog.java`)
  - Full Backup & Restore (`BackupDialog.java`)
  - Settings & Theme Engine (`SettingsFragment.java` & `ThemeGalleryActivity.java`)
  - About VibeFlow 2.0 (`AboutDialog.java`)

---

## 3. Comprehensive JSON Backup & Restore (`BackupManager.java`)
Exports and restores all 6 Room Database entities into a single unified JSON structure:
- `tasks` (`TaskEntity`)
- `notes` (`StickyNoteEntity`)
- `habits` (`HabitEntity`)
- `journals` (`JournalEntity`)
- `focusSessions` (`FocusSessionEntity`)
- `alarms` (`AlarmEntity`)

---

## 4. In-App Home Screen Widgets Guide (`WidgetGuideDialog.java`)
Documents all 7 interactive Neo-Glass widgets:
1. Todo Checklist Widget
2. Music Mini-Player Widget
3. Focus Pomodoro Widget
4. Daily Habits & Streaks Widget
5. Clock & Alarm Widget
6. Sticky Notes Board Widget
7. Executive Dashboard Summary Widget
