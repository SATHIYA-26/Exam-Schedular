package com.example.scheduler.model;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

/** Exam class */
public class Exam extends Task {
    private static final long serialVersionUID = 1L;

    private LocalDateTime start;
    private int durationMinutes;

    // constructor
    public Exam(String title, String description, LocalDateTime start, int durationMinutes) {
        super(title, description);
        setStart(start);
        setDurationMinutes(durationMinutes);
    }

    public LocalDateTime getStart() { return start; }
    public void setStart(LocalDateTime start) {
        if (start == null) throw new IllegalArgumentException("Start required");
        this.start = start;
    }

    public int getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(int durationMinutes) {
        if (durationMinutes <= 0) throw new IllegalArgumentException("Duration positive");
        this.durationMinutes = durationMinutes;
    }

    public LocalDateTime getEnd() {
        return start.plus(durationMinutes, ChronoUnit.MINUTES);
    }

    @Override
    public LocalDateTime getReferenceDate() { return start; }

    @Override
    public String toString() {
        return String.format("Exam[%s] at: %s duration: %d mins",
                getTitle(), start.toString().replace('T',' '), durationMinutes);
    }
}
