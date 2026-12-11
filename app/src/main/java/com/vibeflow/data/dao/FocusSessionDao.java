package com.vibeflow.data.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import com.vibeflow.data.entity.FocusSessionEntity;
import java.util.List;

@Dao
public interface FocusSessionDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(FocusSessionEntity session);

    @Query("SELECT * FROM focus_sessions ORDER BY timestamp DESC")
    List<FocusSessionEntity> getAllSessionsSync();

    @Query("SELECT * FROM focus_sessions WHERE timestamp >= :startOfDay ORDER BY timestamp DESC")
    List<FocusSessionEntity> getTodaySessionsSync(long startOfDay);
}
