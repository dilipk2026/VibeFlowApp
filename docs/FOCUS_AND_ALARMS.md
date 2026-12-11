# VibeFlow 1.0 — Focus Timer & Alarms Guide

## 1. Focus Timer Subsystem

The Focus Timer system helps users maintain concentration using Pomodoro techniques and custom countdown timers (`FocusTimerManager.java`).

### Session Modes:
- **Study Session**: 25 Minutes
- **Work Session**: 45 Minutes
- **Short Break**: 5 Minutes
- **Long Rest**: 15 Minutes

Session completions are automatically logged to `FocusSessionEntity.java` in the Room Database.

## 2. Alarms & Reminders

Managed by `AlarmsFragment.java` and `AlarmDao.java`.

- **Entity**: `AlarmEntity.java` storing alarm time (`hour`, `minute`), title, recurrence mask, and enabled status.
- **Exact Scheduling**: Triggered using `AlarmManager.setExactAndAllowWhileIdle()` on Android 12+ (API 31+).
- **Graceful Fallback**: If `canScheduleExactAlarms()` returns `false` or AppOps denies exact alarm privileges, `TaskReminderManager` safely falls back to standard inexact alarms (`alarmManager.set(...)`).
