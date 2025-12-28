package com.example.scheduler.rules;

import com.example.scheduler.model.Exam;
import java.time.LocalDateTime;
import java.util.List;

public interface SchedulingRule {
    boolean isSatisfied(Exam exam, LocalDateTime candidateStart, List<Exam> allScheduled);
}
