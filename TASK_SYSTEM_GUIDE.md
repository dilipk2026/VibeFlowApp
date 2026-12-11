# VibeFlow 1.0 — Advanced Task Management System Guide

## 1. Overview
The **VibeFlow 1.0 Advanced Task Management System** provides a comprehensive productivity workspace featuring 4 priority levels (Critical, High, Medium, Low), 6 default categories (Personal, Work, Study, Shopping, Health, Other), JSON subtasks checklists, recurring repeat schedules (Daily, Weekly, Monthly, Yearly), `AlarmManager` exact reminders, real-time analytics, and a 3-mode task calendar.

---

## 2. Room Database Schema & Safe Migration 3 $\rightarrow$ 4

### Enhanced `TaskEntity` Fields
- `id` (long, primary key, autogenerate)
- `title` (String)
- `description` (String)
- `priority` (int: 0=Low, 1=Medium, 2=High, 3=Critical)
- `isCompleted` (boolean)
- `dueDate` (long epoch millis)
- `createdAt` (long epoch millis)
- `category` (String, default `'Personal'`)
- `tags` (String, default `''`)
- `repeatSchedule` (String, default `'None'`)
- `subtasksJson` (String, default `'[]'`)
- `reminderTime` (long epoch millis)
- `colorLabel` (String, default `'#7C3AED'`)
- `estimatedMinutes` (int, default `30`)
- `startDate` (long epoch millis)

### Safe Migration `MIGRATION_3_4` (`AppDatabase.java`)
Executes `ALTER TABLE tasks ADD COLUMN...` statements ensuring 100% preservation of all existing user tasks without data loss.

---

## 3. Core Architecture Managers

- **`TaskRepository.java`**: Centralized repository handling async task insertion, update, single/multiple deletion, category queries, and search.
- **`RecurringTaskManager.java`**: Calculates next recurring occurrence upon parent task completion for Daily, Weekly, Monthly, and Yearly repeat schedules without generating infinite DB rows.
- **`TaskReminderManager.java`**: Schedules exact alarms via `AlarmManager` for task due dates and handles notification cancellation upon task deletion.
- **`TaskAnalyticsManager.java`**: Computes completion percentages, priority distribution, category breakdown, and overdue metrics.

---

## 4. Advanced UI Sheets & Dialogs

- **`AddTaskBottomSheet.java`**: Extended task creation & editing sheet with priority picker, category picker, subtask list builder, due date picker, and repeat schedule.
- **`TaskDetailDialog.java`**: Full task detail view with interactive subtask checklist checkboxes.
- **`TaskAnalyticsDialog.java`**: Visual completion metrics and productivity stats dialog.
- **`TaskCalendarDialog.java`**: Interactive month calendar with agenda task list for selected dates.
