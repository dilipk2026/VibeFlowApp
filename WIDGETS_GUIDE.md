# VibeFlow 1.0 — Home-Screen Widgets Guide

## 1. Overview
VibeFlow 1.0 provides **7 interactive Neo-Glass home-screen widgets** powered by `AppWidgetProvider`, `RemoteViews`, and `RemoteViewsService`. All widgets dynamically adopt the user's active theme and update automatically when database records change.

---

## 2. Widget Collection

| Widget Name | Provider Class | RemoteViews Layout | Key Functionality |
| :--- | :--- | :--- | :--- |
| **1. Todo Checklist** | `TodoWidgetProvider.java` | `widget_todo_large.xml` | Scrollable ListView of pending tasks with instant check-off actions (`ACTION_CHECK_TASK`) & quick add shortcut. |
| **2. Music Player** | `MusicWidgetProvider.java` | `widget_music.xml` | Live track title, artist name, cover art, and Play/Pause/Prev/Next controls connected to Media3 ExoPlayer. |
| **3. Clock & Alarm** | `ClockAlarmWidgetProvider.java` | `widget_clock_alarm.xml` | Current time, date, and next upcoming alarm indicator from `AlarmDao`. |
| **4. Focus Pomodoro** | `FocusTimerWidgetProvider.java` | `widget_focus_timer.xml` | Live Pomodoro countdown display with Start, Pause, and Reset controls. |
| **5. Sticky Notes** | `NotesWidgetProvider.java` | `widget_notes.xml` | Selected sticky note content, timestamp, and quick new note shortcut. |
| **6. Daily Habits** | `HabitsWidgetProvider.java` | `widget_habits.xml` | Scrollable habits list with streak counter badges and direct check-in actions (`ACTION_CHECK_HABIT`). |
| **7. Executive Dashboard** | `DashboardWidgetProvider.java` | `widget_dashboard.xml` | Compact productivity summary displaying pending tasks, focus timer countdown, active habits, and quick links. |

---

## 3. Widget Customization & Configuration (`WidgetConfigActivity.java`)
When a widget is added to the home screen, `WidgetConfigActivity.java` opens automatically allowing the user to select a custom theme gradient background (`widget_bg_purple`, `widget_bg_blue`, `widget_bg_sunset`, `widget_bg_emerald`, `widget_bg_rose`, `widget_bg_cyber`, `widget_bg_glass`, `widget_bg_amoled`) and select a pinned sticky note for the Notes widget.
