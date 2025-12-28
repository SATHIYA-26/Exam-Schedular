package com.example.scheduler.rules;

import com.example.scheduler.model.Exam;
import java.time.LocalDateTime;
import java.util.List;

/** Disallow overlapping exam times */
public class NoOverlapRule implements SchedulingRule {
    @Override
    public boolean isSatisfied(Exam exam, LocalDateTime candidateStart, List<Exam> allScheduled) {
        LocalDateTime candidateEnd = candidateStart.plusMinutes(exam.getDurationMinutes());
        for (Exam e : allScheduled) {
            LocalDateTime s = e.getStart();
            LocalDateTime end = e.getEnd();
            boolean overlaps = !(candidateEnd.isBefore(s) || candidateStart.isAfter(end));
            if (overlaps) return false;
        }
        return true;
    }
}
