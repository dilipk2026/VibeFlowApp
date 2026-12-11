package com.vibeflow.data.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "sticky_notes")
public class StickyNoteEntity {
    @PrimaryKey(autoGenerate = true)
    public long id;

    public String content;
    public String colorHex; // e.g. #FFF59D (Yellow), #80DEEA (Cyan), #F48FB1 (Pink), #C5CAE9 (Violet)
    public long createdAt;

    public StickyNoteEntity(String content, String colorHex, long createdAt) {
        this.content = content;
        this.colorHex = colorHex != null ? colorHex : "#FFF59D";
        this.createdAt = createdAt;
    }
}