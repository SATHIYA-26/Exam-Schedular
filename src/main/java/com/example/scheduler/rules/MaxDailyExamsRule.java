package com.example.scheduler.rules;

import com.example.scheduler.model.Exam;
import java.time.LocalDateTime;
import java.util.List;

/** Limit max exams per day */
public class MaxDailyExamsRule implements SchedulingRule {
    private final int maxPerDay;
    public MaxDailyExamsRule(int maxPerDay) { this.maxPerDay = maxPerDay; }
    @Override
    public boolean isSatisfied(Exam exam, LocalDateTime candidateStart, List<Exam> allScheduled) {
        int count = 0;
        for (Exam e : allScheduled) {
            if (e.getStart().toLocalDate().equals(candidateStart.toLocalDate())) count++;
        }
        return count < maxPerDay;
    }
}
