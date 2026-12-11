# VibeFlow 2.0 — Focus Timer, Alarms & Smart Reminders Guide

## 1. Overview
The **VibeFlow 2.0 Focus & Alarm System** provides a Pomodoro focus workspace, customizable timer presets (Study 25m, Work 45m, Break 5m, Rest 15m), Focus Session History tracking, binaural ambient soundscapes, recurring alarms, and smart task reminder notifications.

---

## 2. Pomodoro Focus Engine & History
- **`FocusTimerManager.java`**: Calculates remaining duration via timestamp evaluation so background activity recreation or process death does not lose timer state.
- **Focus Modes**: Deep Work, Study, Reading, Coding, Relaxation.
- **Focus History (`FocusHistoryDialog.java`)**: Records completed focus sessions (`FocusSessionEntity`) into Room DB and calculates daily goal progress.
- **Ambient Soundscapes**: Synthesizes binaural beats, coffee shop, rain, and forest soundscapes during focus sessions (`AmbientSoundDialog.java`).

---

## 3. Alarm Manager & Smart Reminders
- **`AlarmsFragment.java` & `AddAlarmBottomSheet.java`**: Create, toggle enable/disable, edit, and delete alarms.
- **Repeat Schedules**: One-time, Daily, Weekdays, Weekends.
- **`AlarmManager` Scheduling**: Exact alarm scheduling with `TaskAlarmReceiver` and notification channels (`NotificationHelper.CHANNEL_FOCUS_TIMER`).

---

## 4. Room Database Schema (Migration 4 $\rightarrow$ 5)
- **`FocusSessionEntity.java`**: Stores `id`, `mode`, `durationMinutes`, `timestamp`, `isCompleted`.
- **`AlarmEntity.java`**: Stores `id`, `title`, `hour`, `minute`, `isEnabled`, `repeatSchedule`, `createdAt`.
- **Safe Migration `MIGRATION_4_5`**: Executes `CREATE TABLE IF NOT EXISTS...` ensuring 100% data safety.
