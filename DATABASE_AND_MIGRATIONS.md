# VibeFlow 2.0 — Database & Schema Migrations

## Overview
VibeFlow 2.0 uses **Room Database** (`AppDatabase.java`) at database version **5** with zero-data-loss migrations.

## Room Entities (6 Tables)
1. **`TaskEntity` (`tasks`)**: `id`, `title`, `description`, `priority`, `isCompleted`, `dueDate`, `createdAt`, `category`, `tags`, `repeatSchedule`, `subtasksJson`, `reminderTime`, `colorLabel`, `estimatedMinutes`, `startDate`.
2. **`StickyNoteEntity` (`sticky_notes`)**: `id`, `content`, `colorHex`, `createdAt`.
3. **`HabitEntity` (`habits`)**: `id`, `title`, `streakDays`, `isCompletedToday`, `createdAt`.
4. **`JournalEntity` (`journal_entries`)**: `id`, `title`, `content`, `moodTag`, `createdAt`.
5. **`FocusSessionEntity` (`focus_sessions`)**: `id`, `mode`, `durationMinutes`, `timestamp`, `isCompleted`.
6. **`AlarmEntity` (`alarms`)**: `id`, `title`, `hour`, `minute`, `isEnabled`, `repeatSchedule`, `createdAt`.

## Safe Migration Strategy
- **`MIGRATION_3_4`**: Executes `ALTER TABLE tasks ADD COLUMN...` statements adding new task metadata columns (`category`, `tags`, `repeatSchedule`, `subtasksJson`, `reminderTime`, `colorLabel`, `estimatedMinutes`, `startDate`).
- **`MIGRATION_4_5`**: Executes `CREATE TABLE IF NOT EXISTS focus_sessions...` and `CREATE TABLE IF NOT EXISTS alarms...` creating focus session history and alarm tables cleanly.
