package com.vibeflow.data.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "journal_entries")
public class JournalEntity {
    @PrimaryKey(autoGenerate = true)
    public long id;

    public String title;
    public String content;
    public String moodTag; // e.g. "Happy", "Focused", "Relaxed", "Productive"
    public long createdAt;

    public JournalEntity(String title, String content, String moodTag, long createdAt) {
        this.title = title;
        this.content = content;
        this.moodTag = moodTag != null ? moodTag : "Focused";
        this.createdAt = createdAt;
    }
}