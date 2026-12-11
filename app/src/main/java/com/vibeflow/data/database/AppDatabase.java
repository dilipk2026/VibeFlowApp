package com.vibeflow.data.database;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.vibeflow.data.dao.AlarmDao;
import com.vibeflow.data.dao.FocusSessionDao;
import com.vibeflow.data.dao.HabitDao;
import com.vibeflow.data.dao.JournalDao;
import com.vibeflow.data.dao.StickyNoteDao;
import com.vibeflow.data.dao.TaskDao;
import com.vibeflow.data.entity.AlarmEntity;
import com.vibeflow.data.entity.FocusSessionEntity;
import com.vibeflow.data.entity.HabitEntity;
import com.vibeflow.data.entity.JournalEntity;
import com.vibeflow.data.entity.StickyNoteEntity;
import com.vibeflow.data.entity.TaskEntity;

@Database(entities = {
        TaskEntity.class, StickyNoteEntity.class, HabitEntity.class, JournalEntity.class,
        FocusSessionEntity.class, AlarmEntity.class
}, version = 5, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    private static volatile AppDatabase INSTANCE;

    public abstract TaskDao taskDao();
    public abstract StickyNoteDao stickyNoteDao();
    public abstract HabitDao habitDao();
    public abstract JournalDao journalDao();
    public abstract FocusSessionDao focusSessionDao();
    public abstract AlarmDao alarmDao();

    public static final Migration MIGRATION_3_4 = new Migration(3, 4) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            try {
                database.execSQL("ALTER TABLE tasks ADD COLUMN category TEXT DEFAULT 'Personal'");
                database.execSQL("ALTER TABLE tasks ADD COLUMN tags TEXT DEFAULT ''");
                database.execSQL("ALTER TABLE tasks ADD COLUMN repeatSchedule TEXT DEFAULT 'None'");
                database.execSQL("ALTER TABLE tasks ADD COLUMN subtasksJson TEXT DEFAULT '[]'");
                database.execSQL("ALTER TABLE tasks ADD COLUMN reminderTime INTEGER NOT NULL DEFAULT 0");
                database.execSQL("ALTER TABLE tasks ADD COLUMN colorLabel TEXT DEFAULT '#7C3AED'");
                database.execSQL("ALTER TABLE tasks ADD COLUMN estimatedMinutes INTEGER NOT NULL DEFAULT 30");
                database.execSQL("ALTER TABLE tasks ADD COLUMN startDate INTEGER NOT NULL DEFAULT 0");
            } catch (Exception e) {
                // Columns may already exist
            }
        }
    };

    public static final Migration MIGRATION_4_5 = new Migration(4, 5) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            try {
                database.execSQL("CREATE TABLE IF NOT EXISTS focus_sessions (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, mode TEXT, durationMinutes INTEGER NOT NULL, timestamp INTEGER NOT NULL, isCompleted INTEGER NOT NULL)");
                database.execSQL("CREATE TABLE IF NOT EXISTS alarms (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, title TEXT, hour INTEGER NOT NULL, minute INTEGER NOT NULL, isEnabled INTEGER NOT NULL, repeatSchedule TEXT, createdAt INTEGER NOT NULL)");
            } catch (Exception e) {
                // Tables may already exist
            }
        }
    };

    public static AppDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, "vibeflow_database")
                            .addMigrations(MIGRATION_3_4, MIGRATION_4_5)
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
