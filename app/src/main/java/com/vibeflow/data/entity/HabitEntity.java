package com.vibeflow.data.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "habits")
public class HabitEntity {
    @PrimaryKey(autoGenerate = true)
    public long id;

    public String title;
    public int streakDays;
    public boolean isCompletedToday;
    public long createdAt;

    public HabitEntity(String title, int streakDays, long createdAt) {
        this.title = title;
        this.streakDays = streakDays;
        this.isCompletedToday = false;
        this.createdAt = createdAt;
    }
}