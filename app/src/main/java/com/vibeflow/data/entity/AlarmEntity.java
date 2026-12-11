package com.vibeflow.data.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "alarms")
public class AlarmEntity {
    @PrimaryKey(autoGenerate = true)
    public long id;

    public String title;
    public int hour;
    public int minute;
    public boolean isEnabled;
    public String repeatSchedule;
    public long createdAt;

    public AlarmEntity(String title, int hour, int minute, boolean isEnabled, String repeatSchedule, long createdAt) {
        this.title = title;
        this.hour = hour;
        this.minute = minute;
        this.isEnabled = isEnabled;
        this.repeatSchedule = repeatSchedule;
        this.createdAt = createdAt;
    }
}
