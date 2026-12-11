# VibeFlow 1.0 - Phase 00: Complete Project Audit

## 1. System Overview & Architecture Summary
- **App Name:** VibeFlow (`com.vibeflow`)
- **Programming Language:** Pure Java (JDK 17)
- **UI Framework:** Native Android XML Layouts, ViewBinding, Material Components 3
- **Architecture Pattern:** Clean Architecture + MVVM
- **Database Engine:** Room Database (SQLite) — Schema Version 3
- **Reactive Data:** LiveData
- **Audio Engine:** AndroidX Media3 ExoPlayer (`MusicPlayerManager.java`)
- **Media Session:** `MediaSessionService` (`MusicSessionService.java`)
- **Alarm Scheduling:** `AlarmManager` + `TaskAlarmReceiver.java`
- **File Interop:** Storage Access Framework (SAF) `ACTION_CREATE_DOCUMENT` & `ACTION_OPEN_DOCUMENT`

## 2. Directory Structure & File Audit
```text
com.vibeflow/
├── MainActivity.java                   # 5-Destination Bottom Navigation Host + Floating Mini-Player
├── data/
│   ├── database/AppDatabase.java       # Room DB Version 3 (TaskEntity, StickyNoteEntity, HabitEntity, JournalEntity)
│   ├── dao/
│   │   ├── TaskDao.java                # Task Room DAO
│   │   ├── StickyNoteDao.java          # Sticky Note Room DAO
│   │   ├── HabitDao.java               # Habit Tracker Room DAO
│   │   └── JournalDao.java             # Personal Journal Room DAO
│   ├── entity/
│   │   ├── TaskEntity.java             # Task Entity (title, desc, priority, isCompleted, dueDate, createdAt)
│   │   ├── StickyNoteEntity.java       # Sticky Note Entity (content, colorHex, createdAt)
│   │   ├── HabitEntity.java            # Habit Tracker Entity (title, streakDays, isCompletedToday, createdAt)
│   │   └── JournalEntity.java          # Journal Entity (title, content, moodTag, createdAt)
│   ├── media/
│   │   ├── Song.java                   # Local Audio Song Model
│   │   └── LocalMusicScanner.java      # MediaStore.Audio.Media & SAF ContentResolver Query Engine
│   └── BackupManager.java              # SAF JSON Export & Import Converter
├── player/
│   ├── MusicPlayerManager.java         # Singleton ExoPlayer Controller
│   ├── MusicSessionService.java        # AndroidX Media3 MediaSessionService
│   └── AudioEffectsManager.java        # Native Audio Equalizer API Wrapper
├── notifications/
│   ├── NotificationHelper.java         # Android Notification Channels & Managers (API 26+)
│   └── TaskAlarmReceiver.java          # BroadcastReceiver for Exact Alarms
├── themes/
│   └── ThemeManager.java               # Centralized SharedPreferences Theme Manager
├── widget/
│   └── TodoWidgetProvider.java         # Live Room Data-Bound AppWidgetProvider
└── ui/
    ├── home/HomeFragment.java          # Main Dashboard (KPI Cards, Live Task Sync)
    ├── todo/
    │   ├── TodoFragment.java           # Todo Dashboard, Search, Priority Chips & Swipe-to-Delete
    │   ├── AddTaskBottomSheet.java     # Task Creation & Date/Priority Picker
    │   ├── FocusTimerDialog.java       # Pomodoro Timer (Study, Work, Short/Long Break)
    │   ├── viewmodel/TodoViewModel.java # ViewModel for Async Task DB Operations
    │   └── adapter/TaskAdapter.java    # RecyclerView Adapter with Priority Color Badges
    ├── music/
    │   ├── MusicFragment.java          # 3D Stage, Visualizer, Seekbar & Track List
    │   └── adapter/SongAdapter.java    # Track List Adapter
    ├── alarms/AlarmsFragment.java      # Digital Clock, Quick Presets & TimePicker
    ├── notes/
    │   ├── StickyNotesDialog.java      # Sticky Notes Grid Modal
    │   └── adapter/StickyNoteAdapter.java # Sticky Notes Adapter
    ├── drawing/
    │   ├── DrawingView.java            # Custom Freehand Sketching View
    │   └── DrawingDialog.java          # VibeDraw Canvas Modal
    ├── habits/
    │   ├── HabitsDialog.java           # Habit Tracker Dialog
    │   └── adapter/HabitAdapter.java   # Habit Adapter (Flame Streaks)
    ├── journal/
    │   ├── JournalDialog.java          # Personal Journal Dialog
    │   └── adapter/JournalAdapter.java # Journal Adapter (Mood Tags)
    ├── search/GlobalSearchDialog.java  # Multi-Table Real-Time Search Engine
    └── settings/SettingsFragment.java  # Theme Selector & SAF Backup/Restore
```
