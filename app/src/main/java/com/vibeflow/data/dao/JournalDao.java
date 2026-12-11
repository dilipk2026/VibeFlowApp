package com.vibeflow.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import com.vibeflow.data.entity.JournalEntity;
import java.util.List;

@Dao
public interface JournalDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(JournalEntity journal);

    @Delete
    void delete(JournalEntity journal);

    @Query("SELECT * FROM journal_entries ORDER BY createdAt DESC")
    LiveData<List<JournalEntity>> getAllEntries();

    @Query("SELECT * FROM journal_entries ORDER BY createdAt DESC")
    List<JournalEntity> getAllEntriesSync();
}