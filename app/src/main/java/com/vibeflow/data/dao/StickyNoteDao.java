package com.vibeflow.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import com.vibeflow.data.entity.StickyNoteEntity;
import java.util.List;

@Dao
public interface StickyNoteDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(StickyNoteEntity note);

    @Delete
    void delete(StickyNoteEntity note);

    @Query("SELECT * FROM sticky_notes ORDER BY createdAt DESC")
    LiveData<List<StickyNoteEntity>> getAllNotes();

    @Query("SELECT * FROM sticky_notes ORDER BY createdAt DESC")
    List<StickyNoteEntity> getAllNotesSync();

    @Query("SELECT * FROM sticky_notes WHERE id = :id LIMIT 1")
    StickyNoteEntity getNoteByIdSync(long id);
}