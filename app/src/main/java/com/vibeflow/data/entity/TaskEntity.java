package com.vibeflow.data.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "tasks")
public class TaskEntity {
    @PrimaryKey(autoGenerate = true)
    public long id;

    public String title;
    public String description;
    public int priority; // 0=Low, 1=Medium, 2=High, 3=Critical
    public boolean isCompleted;
    public long dueDate; // epoch millis
    public long createdAt; // epoch millis

    public String category = "Personal";
    public String tags = "";
    public String repeatSchedule = "None"; // "None", "Daily", "Weekly", "Monthly", "Yearly"
    public String subtasksJson = "[]";
    public long reminderTime = 0;
    public String colorLabel = "#7C3AED";
    public int estimatedMinutes = 30;
    public long startDate = 0;

    public TaskEntity(String title, String description, int priority, long dueDate, long createdAt) {
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.dueDate = dueDate;
        this.createdAt = createdAt;
        this.isCompleted = false;
        this.category = "Personal";
        this.tags = "";
        this.repeatSchedule = "None";
        this.subtasksJson = "[]";
        this.reminderTime = 0;
        this.colorLabel = "#7C3AED";
        this.estimatedMinutes = 30;
        this.startDate = 0;
    }
}
