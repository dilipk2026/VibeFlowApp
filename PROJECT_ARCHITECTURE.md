# VibeFlow 2.0 — Architecture Documentation

## Architecture Overview
VibeFlow 2.0 follows standard Android architectural patterns combining MVVM, Repository Pattern, and Room Database.

### Package Hierarchy (`com.vibeflow`)
- `data/`: Room entities (`TaskEntity`, `StickyNoteEntity`, `HabitEntity`, `JournalEntity`, `FocusSessionEntity`, `AlarmEntity`), DAOs, `AppDatabase.java`, `BackupManager.java`, and `TaskRepository.java`.
- `data/media/`: `Song.java` model, `LocalMusicScanner.java`.
- `player/`: `MusicPlayerManager.java`, `MusicSessionService.java` (Media3), `FullMusicPlayerActivity.java`, `VisualizerView.java`, `EqualizerManager.java`, `SleepTimerManager.java`, `PlaylistManager.java`.
- `themes/`: `ThemeConfig.java`, `ThemeRepository.java`, `ThemeApplier.java`, `ThemeManager.java`, `ThemeGalleryActivity.java`.
- `ui/`:
  - `home/`: `HomeFragment.java`, `DashboardCustomizerDialog.java`.
  - `todo/`: `TodoFragment.java`, `AddTaskBottomSheet.java`, `TaskDetailDialog.java`, `TaskAnalyticsDialog.java`, `TaskCalendarDialog.java`, `RecurringTaskManager.java`, `TaskReminderManager.java`, `TaskAnalyticsManager.java`.
  - `music/`: `MusicFragment.java`, `EqualizerDialog.java`, `SleepTimerDialog.java`.
  - `focus/`: `FocusFragment.java`, `FocusHistoryDialog.java`.
  - `more/`: `MoreFragment.java`, `WidgetGuideDialog.java`, `AboutDialog.java`.
  - `onboarding/`: `OnboardingActivity.java`, `WelcomeFragment`, `DiscoverFragment`, `PersonalizationFragment`, `PermissionGuideFragment`, `CompleteSetupFragment`.
  - `splash/`: `SplashActivity.java`.
- `games/`: `GamesActivity.java`, `GameStatsManager.java`, `tictactoe/`, `game2048/`, `sudoku/`, `memory/`, `reaction/`, `numberpuzzle/`.
- `widget/`: `WidgetUtils.java`, `WidgetConfigActivity.java`, 7 `AppWidgetProvider` classes and RemoteViews services.
