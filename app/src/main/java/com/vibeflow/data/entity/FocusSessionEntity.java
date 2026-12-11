package com.vibeflow.data.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "focus_sessions")
public class FocusSessionEntity {
    @PrimaryKey(autoGenerate = true)
    public long id;

    public String mode;
    public int durationMinutes;
    public long timestamp;
    public boolean isCompleted;

    public FocusSessionEntity(String mode, int durationMinutes, long timestamp, boolean isCompleted) {
        this.mode = mode;
        this.durationMinutes = durationMinutes;
        this.timestamp = timestamp;
        this.isCompleted = isCompleted;
    }
}
