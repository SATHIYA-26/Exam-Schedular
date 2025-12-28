package com.example.scheduler.schedule;

import com.example.scheduler.model.Exam;
import java.time.LocalDateTime;

public interface Scheduler {
    LocalDateTime schedule(Exam exam) throws Exception;
}
