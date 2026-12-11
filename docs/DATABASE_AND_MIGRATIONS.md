# VibeFlow 1.0 — Database & Schema Migration Guide

## 1. Database Overview

- **Database Name**: `vibeflow_database`
- **Library**: Room Database Library (`androidx.room`)
- **Version**: 1 (Initial Release Schema)
- **Singleton Host**: `AppDatabase.java`

## 2. Entities & Table Schemas

### A. `tasks` (`TaskEntity.java`)
- `id` (INTEGER, PrimaryKey, AutoGenerate)
- `title` (TEXT)
- `description` (TEXT)
- `category` (TEXT)
- `priority` (INTEGER: 1=Low, 2=Medium, 3=High, 4=Urgent)
- `dueDate` (INTEGER / Milliseconds)
- `isCompleted` (INTEGER / Boolean)
- `createdAt` (INTEGER / Milliseconds)

### B. `alarms` (`AlarmEntity.java`)
- `id` (INTEGER, PrimaryKey, AutoGenerate)
- `hour` (INTEGER)
- `minute` (INTEGER)
- `title` (TEXT)
- `isEnabled` (INTEGER / Boolean)
- `daysMask` (INTEGER / Bitmask)

### C. `focus_sessions` (`FocusSessionEntity.java`)
- `id` (INTEGER, PrimaryKey, AutoGenerate)
- `modeName` (TEXT)
- `durationMinutes` (INTEGER)
- `timestamp` (INTEGER)
- `completed` (INTEGER / Boolean)

### D. `habits` (`HabitEntity.java`)
- `id` (INTEGER, PrimaryKey, AutoGenerate)
- `title` (TEXT)
- `streakCount` (INTEGER)
- `completedDaysMask` (INTEGER)
- `createdAt` (INTEGER)

### E. `journal_entries` (`JournalEntity.java`)
- `id` (INTEGER, PrimaryKey, AutoGenerate)
- `title` (TEXT)
- `content` (TEXT)
- `moodTag` (TEXT)
- `createdAt` (INTEGER)

### F. `sticky_notes` (`StickyNoteEntity.java`)
- `id` (INTEGER, PrimaryKey, AutoGenerate)
- `content` (TEXT)
- `colorHex` (TEXT)
- `createdAt` (INTEGER)

## 3. Room Database Singleton (`AppDatabase.java`)

```java
@Database(entities = {
        TaskEntity.class,
        AlarmEntity.class,
        FocusSessionEntity.class,
        HabitEntity.class,
        JournalEntity.class,
        StickyNoteEntity.class
}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    ...
}
```
