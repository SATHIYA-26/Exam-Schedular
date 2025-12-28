package com.example.scheduler.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/** Assignment class */
public class Assignment extends Task {
    private static final long serialVersionUID = 1L;

    private LocalDateTime dueDate;
    private final List<Topic> topics = new ArrayList<>();

    public Assignment(String title, String description, LocalDateTime dueDate) {
        super(title, description);
        setDueDate(dueDate);
    }

    public LocalDateTime getDueDate() { return dueDate; }
    public void setDueDate(LocalDateTime dueDate) {
        if (dueDate == null) throw new IllegalArgumentException("Due date required");
        this.dueDate = dueDate;
    }

    public void addTopic(Topic t) {
        if (t == null) return;
        topics.add(t);
    }

    public List<Topic> getTopics() { return List.copyOf(topics); }

    @Override
    public LocalDateTime getReferenceDate() { return dueDate; }

    @Override
    public String toString() {
        return String.format("Assignment[%s] due: %s topics: %s",
                getTitle(), DateUtilsSafe.formatNullable(dueDate), topics);
    }
}

/** small helper to avoid circular import of DateUtils in model package */
final class DateUtilsSafe {
    static String formatNullable(java.time.LocalDateTime dt) {
        return dt == null ? "N/A" : dt.toString().replace('T', ' ');
    }
}
