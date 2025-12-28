package com.example.scheduler.schedule;

import com.example.scheduler.model.Exam;
import com.example.scheduler.rules.SchedulingConflictException;
import com.example.scheduler.rules.SchedulingRule;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/** Rule-based scheduler (Strategy pattern) */
public class RuleBasedScheduler implements Scheduler {
    private final Schedule<Exam> examSchedule;
    private final List<SchedulingRule> rules = new ArrayList<>();
    private final int MAX_DAYS = 30;

    public RuleBasedScheduler(Schedule<Exam> examSchedule) {
        this.examSchedule = examSchedule;
    }

    public void addRule(SchedulingRule rule) { rules.add(rule); }

    @Override
    public LocalDateTime schedule(Exam exam) throws SchedulingConflictException {
        LocalDateTime candidate = exam.getStart();
        for (int day = 0; day <= MAX_DAYS; day++) {
            boolean ok = true;
            for (SchedulingRule r : rules) {
                if (!r.isSatisfied(exam, candidate, examSchedule.getAll())) {
                    ok = false;
                    break;
                }
            }
            if (ok) {
                exam.setStart(candidate);
                examSchedule.add(exam);
                return candidate;
            }
            candidate = candidate.plusHours(1);
        }
        throw new SchedulingConflictException("No suitable slot within " + MAX_DAYS + " days.");
    }
}
