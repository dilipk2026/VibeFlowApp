package com.vibeflow.data.database;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.vibeflow.data.dao.HabitDao;
import com.vibeflow.data.dao.JournalDao;
import com.vibeflow.data.dao.StickyNoteDao;
import com.vibeflow.data.dao.TaskDao;
import com.vibeflow.data.entity.HabitEntity;
import com.vibeflow.data.entity.JournalEntity;
import com.vibeflow.data.entity.StickyNoteEntity;
import com.vibeflow.data.entity.TaskEntity;

@Database(entities = {TaskEntity.class, StickyNoteEntity.class, HabitEntity.class, JournalEntity.class}, version = 3, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    private static volatile AppDatabase INSTANCE;

    public abstract TaskDao taskDao();
    public abstract StickyNoteDao stickyNoteDao();
    public abstract HabitDao habitDao();
    public abstract JournalDao journalDao();

    public static AppDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, "vibeflow_database")
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}