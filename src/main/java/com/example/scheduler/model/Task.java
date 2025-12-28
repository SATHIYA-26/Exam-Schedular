package com.example.scheduler.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

/** Abstract Task - shows Abstraction & Encapsulation */
public abstract class Task implements Serializable, Comparable<Task> {
    private static final long serialVersionUID = 1L;

    private final String id;
    private String title;
    private String description;
    private final LocalDateTime createdAt;

    public Task(String title, String description) {
        this.id = UUID.randomUUID().toString();
        setTitle(title);
        setDescription(description);
        this.createdAt = LocalDateTime.now();
    }

    // Encapsulation -> getters/setters
    public String getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) {
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Title required");
        this.title = title;
    }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description == null ? "" : description; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    // subclasses must return reference date (due/start)
    public abstract LocalDateTime getReferenceDate();

    @Override
    public int compareTo(Task o) {
        LocalDateTime a = this.getReferenceDate();
        LocalDateTime b = o.getReferenceDate();
        if (a == null && b == null) return this.title.compareToIgnoreCase(o.title);
        if (a == null) return 1;
        if (b == null) return -1;
        return a.compareTo(b);
    }

    @Override
    public abstract String toString();
}
