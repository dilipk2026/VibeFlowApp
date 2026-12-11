package com.vibeflow.data.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "tasks")
public class TaskEntity {
    @PrimaryKey(autoGenerate = true)
    public long id;

    public String title;
    public String description;
    public int priority; // 0=Low, 1=Medium, 2=High, 3=Urgent
    public boolean isCompleted;
    public long dueDate; // epoch millis
    public long createdAt; // epoch millis

    public TaskEntity(String title, String description, int priority, long dueDate, long createdAt) {
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.dueDate = dueDate;
        this.createdAt = createdAt;
        this.isCompleted = false;
    }
}