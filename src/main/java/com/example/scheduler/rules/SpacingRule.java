package com.example.scheduler.rules;

import com.example.scheduler.model.Exam;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

/** Ensure a minimum gap between exams with same title */
public class SpacingRule implements SchedulingRule {
    private final int minGapDays;
    public SpacingRule(int minGapDays) { this.minGapDays = minGapDays; }
    @Override
    public boolean isSatisfied(Exam exam, LocalDateTime candidateStart, List<Exam> allScheduled) {
        for (Exam e : allScheduled) {
            if (e.getTitle().equalsIgnoreCase(exam.getTitle())) {
                long days = Math.abs(Duration.between(e.getStart(), candidateStart).toDays());
                if (days < minGapDays) return false;
            }
        }
        return true;
    }
}
