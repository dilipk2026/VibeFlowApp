# VibeFlow 1.0 — Home Screen Widgets System Guide

## 1. System Overview

VibeFlow 1.0 features 7 interactive Home Screen App Widgets built with native Android `AppWidgetProvider`, `RemoteViews`, `RemoteViewsService`, and `PendingIntent` APIs. All widgets operate offline and synchronize real-time state with Room Database (`AppDatabase`), `MusicPlayerManager`, `FocusTimerManager`, and `SharedPreferences`.

```mermaid
graph TD
    UserWidget[User Home-Screen Widget Touch] -->|Broadcast Intent| Provider[AppWidgetProvider / BroadcastReceiver]
    Provider -->|Update Room DB / Service| Repo[AppDatabase / MusicPlayerManager / FocusTimerManager]
    Repo -->|Trigger Sync| WidgetUtils[WidgetUtils.notifyAllWidgetsChanged]
    WidgetUtils -->|Update RemoteViews| Launcher[Android Home-Screen Launcher]
```

## 2. Widget Provider Matrix

| Widget Name | Provider Class | XML Provider Info | RemoteViews Layout | Config Activity |
| :--- | :--- | :--- | :--- | :--- |
| **Todo Checklist** | `TodoWidgetProvider.java` | `@xml/todo_widget_info` | `widget_todo_large.xml` | `WidgetConfigActivity.java` |
| **Music Player** | `MusicWidgetProvider.java` | `@xml/music_widget_info` | `widget_music.xml` | `WidgetConfigActivity.java` |
| **Clock & Alarms** | `ClockAlarmWidgetProvider.java` | `@xml/clock_alarm_widget_info` | `widget_clock_alarm.xml` | `WidgetConfigActivity.java` |
| **Focus Timer** | `FocusTimerWidgetProvider.java` | `@xml/focus_timer_widget_info` | `widget_focus_timer.xml` | `WidgetConfigActivity.java` |
| **Sticky Notes** | `NotesWidgetProvider.java` | `@xml/notes_widget_info` | `widget_notes.xml` | `WidgetConfigActivity.java` |
| **Habits Tracker** | `HabitsWidgetProvider.java` | `@xml/habits_widget_info` | `widget_habits.xml` | `WidgetConfigActivity.java` |
| **Executive Dashboard** | `DashboardWidgetProvider.java` | `@xml/dashboard_widget_info` | `widget_dashboard.xml` | `WidgetConfigActivity.java` |

---

## 3. RemoteViews Services & Collection Factories

- **`TodoRemoteViewsService.java`**: Factory binding for `R.id.list_tasks` using `TodoRemoteViewsFactory` to display scrollable task items. Includes fill-in intents (`ACTION_CHECK_TASK`) for 1-tap completion directly from the home screen.
- **`HabitsRemoteViewsService.java`**: Factory binding for `R.id.list_habits` using `HabitsRemoteViewsFactory` to render daily habit streak badges and completion fill-in intents (`ACTION_CHECK_HABIT`).

---

## 4. Centralized Widget Coordination (`WidgetUtils.java`)

- **Configuration Persistence**: `saveWidgetConfig(context, appWidgetId, themeKey, noteId)` stores custom widget theme backgrounds and note bindings per widget ID in `vibeflow_widget_prefs`.
- **Theme Backgrounds**: `getWidgetBackgroundDrawable(context, appWidgetId)` resolves background drawables matching the active theme (`ocean_blue`, `sunset_glow`, `emerald_forest`, `rose_gold`, `cyber_neon`, `arctic_glass`, `amoled`, `midnight_purple`).
- **Synchronized Broadcast Updates**: `notifyAllWidgetsChanged(context)` dispatches broadcast intents and `notifyAppWidgetViewDataChanged` across all 7 provider components and RemoteViews list collections.

---

## 5. Controls & Interaction Routing

1. **Todo Widget**: Tapping task list item checks off task in Room DB (`db.taskDao().update(task)`); tapping Quick Add or Title launches `MainActivity`.
2. **Music Widget**: Tapping Play/Pause (`ACTION_MUSIC_PLAY_PAUSE`), Previous (`ACTION_MUSIC_PREV`), or Next (`ACTION_MUSIC_NEXT`) toggles `MusicPlayerManager` (ExoPlayer).
3. **Focus Widget**: Tapping Start (`ACTION_TIMER_START`), Pause (`ACTION_TIMER_PAUSE`), or Reset (`ACTION_TIMER_RESET`) updates `FocusTimerManager`.
4. **Notes Widget**: Displays note content based on `getSelectedNoteId(appWidgetId)` or latest note; tapping container launches app.
5. **Habits Widget**: Tapping habit item increments streak counter and sets `isCompletedToday = true` in Room DB.
6. **Clock Widget**: Shows digital clock, date, and next alarm schedule.
7. **Dashboard Widget**: Summarizes pending tasks, active habits, focus timer, and upcoming alarm with single-tap navigation shortcuts.
