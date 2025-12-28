package com.example.scheduler;

import com.example.scheduler.model.*;
import com.example.scheduler.rules.*;
import com.example.scheduler.schedule.*;
import com.example.scheduler.service.*;
import com.example.scheduler.util.DateUtils;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    
    private static final Scanner SC = new Scanner(System.in);
    private static final AuthService AUTH = new AuthService();
    private static final ScheduleService SVC = new ScheduleService();

    public static void main(String[] args) {
        printBanner();
        while (true) {
            System.out.println();
            System.out.println("1) Login");
            System.out.println("2) Register");
            System.out.println("3) Exit");
            System.out.print("Choose: ");
            String c = SC.nextLine().trim();
            switch (c) {
                case "1" -> loginFlow();
                case "2" -> registerFlow();
                case "3" -> {
                    System.out.println("Exiting. Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid option, try again.");
            }
        }
    }

    private static void printBanner() {
        System.out.println("==========================================");
        System.out.println("      EXAM & ASSIGNMENT SCHEDULER");
        System.out.println("==========================================");
    }

    private static void registerFlow() {
        System.out.println("\n--- Register ---");
        System.out.print("Username: ");
        String username = SC.nextLine().trim();
        System.out.print("Password: ");
        String password = SC.nextLine().trim();
        System.out.print("Email: ");
        String email = SC.nextLine().trim();

        try {
            AUTH.register(username, password, email);
            System.out.println(" Registration successful. Please login.");
        } catch (IllegalArgumentException e) {
            System.out.println(" " + e.getMessage());
        }
    }

    private static void loginFlow() {
        System.out.println("\n--- Login ---");
        System.out.print("Username: ");
        String username = SC.nextLine().trim();
        System.out.print("Password: ");
        String password = SC.nextLine().trim();

        Optional<User> opt = AUTH.login(username, password);
        if (opt.isEmpty()) {
            System.out.println(" Invalid credentials.");
            return;
        }
        User user = opt.get();
        System.out.println(" Welcome, " + user.getUsername() + "!");
        // load user schedule
        SVC.loadUserSchedule(user);

        // Prepare rule-based scheduler for exams (same instance per session)
        RuleBasedScheduler scheduler = new RuleBasedScheduler(SVC.getExamSchedule(user));
        scheduler.addRule(new NoOverlapRule());
        scheduler.addRule(new MaxDailyExamsRule(2));
        scheduler.addRule(new SpacingRule(1));

        userMenu(user, scheduler);
    }

    private static void userMenu(User user, RuleBasedScheduler scheduler) {
        while (true) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1) Add Assignment");
            System.out.println("2) Add Exam (rule-based)");
            System.out.println("3) View My Schedule");
            System.out.println("4) Search Tasks");
            System.out.println("5) Delete Task");
            System.out.println("6) Save & Logout");
            System.out.print("Choice: ");
            String ch = SC.nextLine().trim();
            switch (ch) {
                case "1" -> addAssignment(user);
                case "2" -> addExam(user, scheduler);
                case "3" -> viewSchedule(user);
                case "4" -> searchTasks(user);
                case "5" -> deleteTask(user);
                case "6" -> {
                    SVC.saveUserSchedule(user);
                    System.out.println("Saved. Logging out.");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void addAssignment(User user) {
        System.out.println("\n--- Add Assignment ---");
        System.out.print("Title: ");
        String title = SC.nextLine().trim();
        System.out.print("Description: ");
        String desc = SC.nextLine().trim();

        LocalDateTime due = null;
        while (due == null) {
            System.out.print("Due (yyyy-MM-dd HH:mm or yyyy-MM-ddTHH:mm): ");
            String dt = SC.nextLine().trim();
            Optional<LocalDateTime> opt = DateUtils.tryParseMultiple(dt);
            if (opt.isPresent()) {
                due = opt.get();
                if (due.isBefore(LocalDateTime.now())) {
                    System.out.println(" Date must be in the future.");
                    due = null;
                }
            } else {
                System.out.println(" Invalid date format.");
            }
        }

        System.out.print("Topics (comma separated, optional): ");
        String topicsRaw = SC.nextLine().trim();
        Assignment a = new Assignment(title, desc, due);
        if (!topicsRaw.isBlank()) {
            for (String t : topicsRaw.split(",")) {
                if (!t.isBlank()) a.addTopic(new Topic(t.trim()));
            }
        }
        SVC.addTask(user, a);
        System.out.println(" Assignment added.");
    }

    private static void addExam(User user, RuleBasedScheduler scheduler) {
        System.out.println("\n--- Add Exam ---");
        System.out.print("Title: ");
        String title = SC.nextLine().trim();
        System.out.print("Description: ");
        String desc = SC.nextLine().trim();

        LocalDateTime pref = null;
        while (pref == null) {
            System.out.print("Preferred start (yyyy-MM-dd HH:mm): ");
            String dt = SC.nextLine().trim();
            Optional<LocalDateTime> opt = DateUtils.tryParseMultiple(dt);
            if (opt.isPresent()) {
                pref = opt.get();
                if (pref.isBefore(LocalDateTime.now())) {
                    System.out.println(" Date must be in the future.");
                    pref = null;
                }
            } else {
                System.out.println(" Invalid date format.");
            }
        }

        int duration = 0;
        while (duration <= 0) {
            System.out.print("Duration minutes (e.g., 90): ");
            try {
                duration = Integer.parseInt(SC.nextLine().trim());
                if (duration <= 0) System.out.println(" Duration must be positive.");
            } catch (NumberFormatException e) {
                System.out.println(" Enter a number.");
            }
        }

        Exam exam = new Exam(title, desc, pref, duration);
        try {
            scheduler.schedule(exam); // will set start & add to exam schedule inside scheduler
            SVC.addTask(user, exam);
            System.out.println(" Exam scheduled at " + DateUtils.format(exam.getStart()));
        } catch (Exception e) {
            System.out.println(" Could not schedule exam: " + e.getMessage());
        }
    }

    private static void viewSchedule(User user) {
        System.out.println("\n--- YOUR SCHEDULE ---");
        List<Task> all = SVC.getAllTasks(user);
        if (all.isEmpty()) {
            System.out.println("No tasks.");
            return;
        }
        // Print assignments then exams
        System.out.println("Assignments:");
        all.stream().filter(t -> t instanceof Assignment).sorted().forEach(System.out::println);
        System.out.println("\nExams:");
        all.stream().filter(t -> t instanceof Exam).sorted().forEach(System.out::println);
    }

    private static void searchTasks(User user) {
        System.out.print("Enter keyword to search in title/description (or date yyyy-MM-dd): ");
        String q = SC.nextLine().trim();
        List<Task> results = SVC.search(user, q);
        if (results.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }
        System.out.println("Found:");
        results.forEach(System.out::println);
    }

    private static void deleteTask(User user) {
        System.out.print("Enter exact title of task to delete: ");
        String title = SC.nextLine().trim();
        boolean ok = SVC.deleteTaskByTitle(user, title);
        if (ok) System.out.println("Deleted.");
        else System.out.println(" Task not found.");
    }
}
