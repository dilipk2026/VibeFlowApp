package com.vibeflow.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import com.vibeflow.data.entity.HabitEntity;
import java.util.List;

@Dao
public interface HabitDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(HabitEntity habit);

    @Update
    void update(HabitEntity habit);

    @Delete
    void delete(HabitEntity habit);

    @Query("SELECT * FROM habits ORDER BY createdAt DESC")
    LiveData<List<HabitEntity>> getAllHabits();

    @Query("SELECT * FROM habits ORDER BY createdAt DESC")
    List<HabitEntity> getAllHabitsSync();

    @Query("SELECT * FROM habits WHERE id = :id LIMIT 1")
    HabitEntity getHabitByIdSync(long id);
}