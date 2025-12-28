package com.example.scheduler.service;

import com.example.scheduler.model.*;
import com.example.scheduler.persistence.Storage;
import com.example.scheduler.schedule.Schedule;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ScheduleService {
    private static final String SCHEDULE_PREFIX = "sched_"; // file per user: sched_username.dat

 

    public void loadUserSchedule(User user) {
        String fname = SCHEDULE_PREFIX + user.getUsername() + ".dat";
        try {
            Schedule<Task> loaded = Storage.loadObject(fname, Schedule.class);
            if (loaded != null) {
                //ignore for now
            }
        } catch (Exception e) {
            // ignore
        }
    }

    public Schedule<Task> getUserSchedule(User user) {
        String fname = SCHEDULE_PREFIX + user.getUsername() + ".dat";
        try {
            Schedule<Task> s = Storage.loadObject(fname, Schedule.class);
            if (s != null) return s;
        } catch (Exception e) {
            // ignore
        }
        return new Schedule<>();
    }

    public Schedule<com.example.scheduler.model.Exam> getExamSchedule(User user) {
        Schedule<Task> all = getUserSchedule(user);
        Schedule<com.example.scheduler.model.Exam> exams = new Schedule<>();
        for (Task t : all.getAll()) {
            if (t instanceof com.example.scheduler.model.Exam) exams.add((com.example.scheduler.model.Exam) t);
        }
        return exams;
    }

    public void addTask(User user, Task t) {
        Schedule<Task> s = getUserSchedule(user);
        s.add(t);
        saveUserSchedule(user, s);
    }

    public List<Task> getAllTasks(User user) {
        return getUserSchedule(user).getAll();
    }

    public List<Task> search(User user, String q) {
        List<Task> res = new ArrayList<>();
        for (Task t : getUserSchedule(user).getAll()) {
            if (t.getTitle().toLowerCase().contains(q.toLowerCase()) ||
                    t.getDescription().toLowerCase().contains(q.toLowerCase()) ||
                    t.getReferenceDate() != null && t.getReferenceDate().toString().contains(q)) {
                res.add(t);
            }
        }
        return res;
    }

    public boolean deleteTaskByTitle(User user, String title) {
        Schedule<Task> s = getUserSchedule(user);
        Task found = null;
        for (Task t : s.getAll()) {
            if (t.getTitle().equalsIgnoreCase(title)) { found = t; break; }
        }
        if (found == null) return false;
        s.remove(found);
        saveUserSchedule(user, s);
        return true;
    }

    public void saveUserSchedule(User user) {
        saveUserSchedule(user, getUserSchedule(user));
    }

    public void saveUserSchedule(User user, Schedule<Task> s) {
        String fname = SCHEDULE_PREFIX + user.getUsername() + ".dat";
        try {
            Storage.saveObject(fname, s);
        } catch (IOException e) {
            System.err.println("Failed to save schedule: " + e.getMessage());
        }
    }
}
