package org.example;

import java.time.LocalDateTime;

public class Todo {
    private int id;
    private int userId;
    private String title;
    private String description;
    private boolean completed;
    private  LocalDateTime createdAt;
    private  LocalDateTime updatedAt;

    public Todo(int id, int userId, String title, String description,
                boolean completed, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.userId = userId;
        this.title = title;
        this.description = description;
        this.completed = completed;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }
    public Todo(int userId, String title, String description) {
        this.userId = userId;
        this.title = title;
        this.description = description;
        this.completed = false;
    }

    public int getId() {
        return id;
    }

    public int getUserId() {
        return userId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public boolean isCompleted() {
        return completed;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
