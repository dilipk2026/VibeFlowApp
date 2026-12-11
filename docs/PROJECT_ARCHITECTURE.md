# VibeFlow 1.0 — Technical Architecture Guide

## 1. Architectural Pattern

VibeFlow 1.0 follows an offline-first **Model-View-Controller (MVC) with Repository Abstraction** pattern built on top of Android Jetpack components.

```mermaid
graph TD
    A[UI / View Layer: Activities, Fragments, GlassDialogs] -->|Observes LiveData| B[Repository / Manager Abstraction]
    B -->|Sync/Async CRUD| C[Room Database: AppDatabase]
    B -->|System IPC| D[Android System Services: AlarmManager, AppOps, Notifications]
    B -->|Audio Commands| E[AndroidX Media3 ExoPlayer Engine]
    C -->|SQLite Persistence| F[Device Local Storage]
```

## 2. Layer Breakdown

### A. View / Presentation Layer
- **Main Host Activity**: `MainActivity.java` hosts `NavHostFragment`, floating mini-player card (`card_mini_player`), and `BottomNavigationView`.
- **Top-Level Destinations**: `HomeFragment`, `TodoFragment`, `MusicFragment`, `FocusFragment`, `MoreFragment`.
- **Secondary Destinations**: `AlarmsFragment`, `SettingsFragment`, `ThemeGalleryActivity`, `GamesActivity`, `PermissionOnboardingActivity`.
- **Custom Dialogs**: `GlassBottomSheet` dialogs (`AddTaskBottomSheet`, `EqualizerDialog`, `StickyNotesDialog`, `JournalDialog`, `HabitsDialog`, etc.).

### B. Business Logic & Repository Layer
- **`TaskRepository.java`**: Manages Room database operations for `TaskEntity`.
- **`MusicPlayerManager.java`**: Singleton manager wrapping `ExoPlayer` instance, playlist state, and transition listeners.
- **`FocusTimerManager.java`**: Singleton countdown manager controlling `CountDownTimer`, session logging, and notification alerts.
- **`PermissionManager.java`**: Handles runtime permission checks, SAF persisted permissions, and exact alarm permission detection via `AppOpsManager`.
- **`BackupManager.java`**: Handles JSON serialization and deserialization for Room entities.

### C. Data & Persistence Layer
- **`AppDatabase.java`**: Room database singleton (`vibeflow_database`, version 1).
- **DAOs**: `TaskDao`, `AlarmDao`, `FocusSessionDao`, `HabitDao`, `JournalDao`, `StickyNoteDao`.
- **Entities**: `TaskEntity`, `AlarmEntity`, `FocusSessionEntity`, `HabitEntity`, `JournalEntity`, `StickyNoteEntity`.

---

## 3. Background Processing & Service Model

1. **`MusicSessionService.java`**:
   - Extends `MediaSessionService` (AndroidX Media3).
   - Manages background audio playback, system media notification controls, and lockscreen integration.
   - Foreground service type: `mediaPlayback`.

2. **`TaskAlarmReceiver.java`**:
   - Extends `BroadcastReceiver`.
   - Triggers high-priority task notifications (`CHANNEL_TASK_REMINDERS`) when scheduled `AlarmManager` alarms fire.

3. **`WorkManager` (`WM-WrkMgrInitializer`)**:
   - Handles background maintenance jobs and widget refresh dispatching.
