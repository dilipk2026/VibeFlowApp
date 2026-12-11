package com.vibeflow.data.entity;

public class SubtaskModel {
    public String id;
    public String title;
    public boolean isCompleted;

    public SubtaskModel(String id, String title, boolean isCompleted) {
        this.id = id;
        this.title = title;
        this.isCompleted = isCompleted;
    }
}
