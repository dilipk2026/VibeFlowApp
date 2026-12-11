# VibeFlow 1.0 — Offline Productivity, Audio & Entertainment Ecosystem

[![Platform](https://img.shields.io/badge/Platform-Android-green.svg)](https://developer.android.com)
[![Language](https://img.shields.io/badge/Language-Java%2017-orange.svg)](https://www.oracle.com/java/)
[![MinSDK](https://img.shields.io/badge/MinSDK-API%2026%20(Android%208.0)-blue.svg)](https://developer.android.com/about/versions/oreo)
[![TargetSDK](https://img.shields.io/badge/TargetSDK-API%2036-purple.svg)](https://developer.android.com)
[![Architecture](https://img.shields.io/badge/Architecture-MVC%20%2F%20Repository-brightgreen.svg)](https://developer.android.com/topic/architecture)

**VibeFlow 1.0** is an all-in-one offline Android application designed to seamlessly combine smart productivity management, Pomodoro focus timers, exact alarms, offline music playback, interactive canvas drawing, and casual mini-games within a modern **Neo-Glassmorphic Material Design UI**.

---

## Table of Contents

1. [Project Overview](#1-project-overview)
2. [Main Features](#2-main-features)
3. [Technology Stack](#3-technology-stack)
4. [Architecture Overview](#4-architecture-overview)
5. [Navigation Structure](#5-navigation-structure)
6. [Theme Engine & Design System](#6-theme-engine--design-system)
7. [Task Management System](#7-task-management-system)
8. [Offline Music Player & Audio Engine](#8-offline-music-player--audio-engine)
9. [Focus Timer & Exact Alarms](#9-focus-timer--exact-alarms)
10. [Notes, Journal & Habit Tracking](#10-notes-journal--habit-tracking)
11. [VibeDraw Canvas](#11-vibedraw-canvas)
12. [Offline Mini-Games Center](#12-offline-mini-games-center)
13. [Home Screen Widgets Suite](#13-home-screen-widgets-suite)
14. [Permissions & Privacy Model](#14-permissions--privacy-model)
15. [Data Backup & Migration System](#15-data-backup--migration-system)
16. [Project Directory Structure](#16-project-directory-structure)
17. [Requirements & Prerequisites](#17-requirements--prerequisites)
18. [Android Studio & Build Setup](#18-android-studio--build-setup)
19. [Testing Instructions](#19-testing-instructions)
20. [Troubleshooting & Known Limitations](#20-troubleshooting--known-limitations)
21. [Roadmap](#21-roadmap)
22. [License & Acknowledgements](#22-license--acknowledgements)

---

## 1. Project Overview

VibeFlow 1.0 provides users with a cohesive digital workspace that does not depend on cloud connectivity. All user data—including tasks, sticky notes, personal journal entries, habit streaks, alarms, and offline audio playlists—is processed and persisted locally using **Room Database** and **Android SharedPreferences**.

### Core Philosophy
- **100% Offline-First**: Zero mandatory remote server dependency.
- **Neo-Glassmorphism**: Translucent cards, frosted glass bottom sheets, vibrant accents, and high-contrast dark elements.
- **Unified Navigation**: Jetpack Navigation component with multiple back stacks and deep-link integration.

---

## 2. Main Features

- **Smart Task Management**: Subtask support, 4-level priorities (Urgent, High, Medium, Low), due-date reminders via `AlarmManager`, category filtering, and JSON export/import.
- **Offline Audio Player**: Local MediaStore scanning, Storage Access Framework (SAF) folder tree selection, AndroidX Media3 ExoPlayer, custom frequency visualizer, and equalizers.
- **Pomodoro Focus Timer & Exact Alarms**: Preset focus modes (Study, Work, Short Break, Long Rest), session history recording, exact alarm triggers with `TaskAlarmReceiver`.
- **Habits, Sticky Notes & Journal**: Daily habit streak visualizer, color-coded sticky notes board, mood-tagged personal journal with global keyword search.
- **VibeDraw Drawing Studio**: Custom canvas view supporting freehand brush strokes, color palette picker, stroke width adjustment, and clear canvas controls.
- **Six Offline Mini-Games**: Built-in casual games (2048, Memory Match, Sudoku, Tic-Tac-Toe, Reaction Speed Test, 15-Puzzle Sliding Tiles) with persistent high-score tracking.
- **Home Screen App Widgets**: 7 Android App Widgets for real-time task lists, clock/alarm countdowns, focus timers, sticky notes, music controls, habits, and dashboard status.

---

## 3. Technology Stack

| Component | Library / API |
| :--- | :--- |
| **Language & SDK** | Java 17, Android SDK API 36 (Min SDK 26) |
| **UI Framework** | Android XML Layouts, Material Components (M3/M2 DayNight) |
| **Navigation** | AndroidX Navigation Component (`NavController`, `NavHostFragment`) |
| **Persistence** | Room Persistence Library (`AppDatabase`, DAOs), SharedPreferences |
| **Audio Playback** | AndroidX Media3 ExoPlayer (`MediaItem`, `MediaSessionService`) |
| **Background Work** | AndroidX WorkManager, `AlarmManager`, `BroadcastReceiver` |
| **Image Loading** | Glide 4.x |
| **Testing** | JUnit 4, Robolectric, AndroidX Test Core |

---

## 4. Architecture Overview

VibeFlow 1.0 follows an offline-first **Model-View-Controller (MVC) with Repository Pattern**:

```
[ UI Layer: Fragments / Activities / Custom Dialogs ]
                        │
                        ▼
       [ Repository / Manager Abstraction ]
       ├── TaskRepository & BackupManager
       ├── PermissionRepository & PermissionManager
       ├── MusicPlayerManager & AmbientSoundManager
       └── FocusTimerManager & EqualizerManager
                        │
                        ▼
        [ Persistence & System Layer ]
        ├── Room Database (AppDatabase.java)
        ├── Shared Preferences (vibeflow_prefs)
        ├── AlarmManager & NotificationManager
        └── Media3 ExoPlayer Engine
```

---

## 5. Navigation Structure

VibeFlow utilizes a **5-Section Floating Bottom Navigation Bar**:

1. **Home (`HomeFragment`)**: Central dashboard with quick action launcher, task KPI cards, habit visualizer, and date/greeting header.
2. **Tasks (`TodoFragment`)**: Category chip filtering (`All`, `Personal`, `Work`, `Study`, `Shopping`, `Health`), task completion toggles, and task creation bottom sheets.
3. **Music (`MusicFragment`)**: MediaStore audio library scanner, SAF folder selection, mini player bar, and equalizer dialog.
4. **Focus (`FocusFragment`)**: Pomodoro countdown timer ring, preset session selectors, focus history dialog, and binaural sound generator.
5. **More (`MoreFragment`)**: Categorized grid launcher for Productivity, Creativity (VibeDraw), Games, System Settings, Backup, and Widgets.

### Deep Linking Support
VibeFlow registers `vibeflow://` scheme deep links in `AndroidManifest.xml` and `nav_graph.xml`:
- `vibeflow://home` -> Home Dashboard
- `vibeflow://tasks` -> Tasks Workspace
- `vibeflow://music` -> Music Player
- `vibeflow://focus` -> Focus Timer
- `vibeflow://more` -> More Section
- `vibeflow://alarms` -> Alarms & Timers
- `vibeflow://settings` -> Application Settings

---

## 6. Theme Engine & Design System

VibeFlow features 14 pre-built themes managed by `ThemeManager.java`:
1. **Midnight Purple** (Default)
2. **Ocean Blue**
3. **Sunset Glow**
4. **Emerald Forest**
5. **Rose Gold**
6. **Cyber Neon**
7. **Arctic Glass**
8. **Pure AMOLED**
9. **Classic Light**
10. **Classic Dark**
11. **Lavender Dream**
12. **Solar Gold**
13. **Graphite Slate**
14. **Aurora Mint**

All themes dynamically resolve surface background colors (`?attr/colorSurface`), primary branding (`?attr/colorPrimary`), and text primary/secondary colors (`?android:attr/textColorPrimary`, `?android:attr/textColorSecondary`).

---

## 7. Task Management System

- **Entity**: `TaskEntity.java` stored in Room database `vibeflow_database`.
- **Attributes**: `id`, `title`, `description`, `category`, `priority` (1-4), `dueDate`, `isCompleted`, `createdAt`.
- **Operations**: Synchronous and asynchronous CRUD queries via `TaskDao.java` and `TaskRepository.java`.

---

## 8. Offline Music Player & Audio Engine

- **Player Engine**: Built with AndroidX Media3 ExoPlayer (`MusicPlayerManager.java`).
- **Foreground Service**: `MusicSessionService.java` bound to `MediaSession` for system notifications and lockscreen controls.
- **Audio Scanning**: `LocalMusicScanner.java` queries `MediaStore.Audio.Media.EXTERNAL_CONTENT_URI` and SAF Uri permissions.
- **Audio Equalizer**: `EqualizerManager.java` and `AudioEffectsManager.java` wrap `android.media.audiofx.Equalizer` and `BassBoost` with 10 equalizer presets.

---

## 9. Focus Timer & Exact Alarms

- **Focus Manager**: `FocusTimerManager.java` executes countdown timers (`CountDownTimer`) and logs completed sessions to `FocusSessionEntity`.
- **Exact Alarms**: `TaskReminderManager.java` schedules precise reminders using `AlarmManager.setExactAndAllowWhileIdle()` on Android 12+ (API 31+), with fallback to inexact alarms if exact alarm permissions are disabled.
- **Notification Helper**: `NotificationHelper.java` creates high-priority channels (`vibe_task_reminders`, `vibe_focus_timer`).

---

## 10. Notes, Journal & Habit Tracking

- **Sticky Notes**: Color-coded notes board (`StickyNotesDialog.java`, `StickyNoteEntity.java`).
- **Personal Journal**: Mood-tagged entry recorder (`JournalDialog.java`, `JournalEntity.java`).
- **Habit Tracker**: Daily streak heatmap tracker (`HabitsDialog.java`, `HabitHeatmapView.java`, `HabitEntity.java`).
- **Global Search**: `GlobalSearchDialog.java` performs cross-entity keyword matching across tasks, notes, habits, and journal entries.

---

## 11. VibeDraw Canvas

- **Drawing Dialog**: `DrawingDialog.java` and `DrawingView.java`.
- **Capabilities**: Custom `Path` rendering on `Canvas`, stroke color selection, stroke width adjustment slider, clear canvas reset.

---

## 12. Offline Mini-Games Center

Six offline mini-games located in `com.vibeflow.games`:
1. **Tic-Tac-Toe**: 2-player or AI mode (`TicTacToeActivity.java`).
2. **2048 Puzzle**: Grid sliding tile game (`Game2048Activity.java`).
3. **Sudoku**: Standard number grid solver (`SudokuActivity.java`).
4. **Memory Match**: Card pair matching game (`MemoryMatchActivity.java`).
5. **Reaction Speed Test**: Millisecond reaction timer (`ReactionTestActivity.java`).
6. **15-Puzzle**: Number sliding tile puzzle (`NumberPuzzleActivity.java`).

High scores and best times are persisted using `GameStatsManager.java`.

---

## 13. Home Screen Widgets Suite

VibeFlow includes 7 Android App Widgets:
1. `TodoWidgetProvider.java`: Dynamic list of pending tasks.
2. `MusicWidgetProvider.java`: Play/Pause/Skip control bar.
3. `ClockAlarmWidgetProvider.java`: Digital clock & next alarm display.
4. `FocusTimerWidgetProvider.java`: Focus countdown launcher.
5. `NotesWidgetProvider.java`: Pinned sticky note widget.
6. `HabitsWidgetProvider.java`: Habit checklist widget.
7. `DashboardWidgetProvider.java`: All-in-one productivity summary.

---

## 14. Permissions & Privacy Model

Managed by `PermissionManager.java` and `PermissionRepository.java`:
- `POST_NOTIFICATIONS` (Android 13+): Required for background task & timer alerts.
- `READ_MEDIA_AUDIO` / `READ_EXTERNAL_STORAGE`: Required for scanning offline music files.
- `SCHEDULE_EXACT_ALARM` (Android 12+): Required for millisecond-precise reminders.
- `RECORD_AUDIO` (Optional): Required for audio journal voice memos.
- `READ_CALENDAR` / `WRITE_CALENDAR` (Optional): Calendar task sync.
- `BLUETOOTH_CONNECT` (Optional): Bluetooth headset state detection.

All data remains strictly on-device.

---

## 15. Data Backup & Migration System

- **JSON Serialization**: `BackupManager.java` serializes Room entities (`TaskEntity`, `HabitEntity`, `JournalEntity`, `StickyNoteEntity`, `AlarmEntity`, `FocusSessionEntity`) into formatted JSON strings.
- **Export / Import**: Managed via Storage Access Framework (`ACTION_CREATE_DOCUMENT` and `ACTION_OPEN_DOCUMENT`).

---

## 16. Project Directory Structure

```
VibeFlow/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/vibeflow/
│   │   │   │   ├── MainActivity.java
│   │   │   │   ├── data/             # Room DB, Entities, DAOs, Repositories
│   │   │   │   ├── games/            # 6 Mini-Games Activities
│   │   │   │   ├── notifications/    # NotificationHelper & TaskAlarmReceiver
│   │   │   │   ├── permissions/      # PermissionManager & Repository
│   │   │   │   ├── player/           # ExoPlayer Manager, Audio Effects, Ambient Sounds
│   │   │   │   ├── themes/           # Theme Engine & Config
│   │   │   │   ├── ui/               # Home, Tasks, Music, Focus, More, Settings
│   │   │   │   └── widget/           # 7 AppWidget Providers & RemoteViews Services
│   │   │   └── res/                  # Layouts, Values, Menus, Navigation Graph
│   │   └── test/java/com/vibeflow/   # 41 Robolectric Unit Tests
├── docs/                             # 20 Technical Documentation Guides
├── build.gradle.kts                  # Root Build Configuration
└── README.md                         # Project Master Documentation
```

---

## 17. Requirements & Prerequisites

- **JDK**: Java Development Kit 17 (Java 17 LTS)
- **Android Studio**: Android Studio Ladybug (2024.2.1) or higher
- **Android SDK**: API Level 36 (Compile SDK 36, Min SDK 26)
- **Gradle**: Gradle 8.x with Android Gradle Plugin (AGP) 8.x

---

## 18. Android Studio & Build Setup

### 1. Clone & Open
```bash
git clone https://github.com/dilipk2026/VibeFlowApp.git
```
Open project root in Android Studio.

### 2. Gradle Build Command
```bash
./gradlew app:assembleDebug
```
The output APK will be placed at:
`app/build/outputs/apk/debug/app-debug.apk`

---

## 19. Testing Instructions

Run the 41 Robolectric unit tests:
```bash
./gradlew app:testDebugUnitTest
```

Key test suites:
- `AdvancedTaskSystemTest.kt`: Database CRUD & priority filtering tests.
- `AdvancedMusicPlayerTest.kt`: Local audio scanner & playback manager tests.
- `FocusAndAlarmsTest.kt`: Alarm scheduling & countdown logic tests.
- `PermissionSystemTest.kt`: Permission status checker & repository tests.
- `ThemeEngineTest.kt`: Theme config resolution & applier tests.
- `UtilityFeaturesTest.kt`: BackupManager JSON serialization/deserialization tests.

---

## 20. Troubleshooting & Known Limitations

- **Exact Alarm Restrictions**: On Android 12+, exact alarm scheduling requires user approval in System Settings (`Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM`). If disabled, VibeFlow falls back to inexact scheduling.
- **Audio Equalizer Hardware Variations**: Certain budget devices or emulators lack system audio effect support (`Equalizer` / `BassBoost`). In such cases, `AudioEffectsManager` catches the exception and disables equalizer sliders gracefully.

---

## 21. Roadmap

- [x] Room Database & Task Management Engine
- [x] ExoPlayer Media3 Local Audio Engine
- [x] 14 Glassmorphic Themes & Theme Engine
- [x] 6 Offline Mini-Games Suite
- [x] 7 Home Screen App Widgets
- [x] Comprehensive 20-file `docs/` technical documentation suite
- [ ] Multi-device Bluetooth syncing (Planned for VibeFlow 1.1)

---

## 22. License & Acknowledgements

- **License**: Proprietary / Open Internal Educational Project.
- **Acknowledgements**: Built with AndroidX, Google Material Components, Media3 ExoPlayer, Glide, and Room Database.
