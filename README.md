# Exam Assignment Scheduler

## Project Overview
A Java application demonstrating OOP, Generics, Collections, Exception Handling, and File Persistence. Users can schedule assignments and exams. Exams use rule-based scheduling with notifications.

---

## Features

| Feature | Implemented In |
|---------|----------------|
| **Abstraction** | `Task.java` (abstract), `Scheduler.java` (interface) |
| **Inheritance** | `Assignment.java`, `Exam.java` extend `Task` |
| **Polymorphism** | `Task t = new Assignment(...)`, `Scheduler s = new RuleBasedScheduler(...)` |
| **Encapsulation** | Private fields + getters/setters in model classes |
| **Constructor Overloading / Chaining** | `Assignment` constructors |
| **Access Modifiers** | Private fields, public methods, final IDs |
| **Generics** | `Schedule<T>`, `Storage<T>`, `Box<T>` |
| **Collections** | `ArrayList`, `LinkedList`, `TreeSet`, `HashMap` |
| **Exception Handling** | Try-catch in `Main.java`, `SchedulingConflictException` |
| **File Handling** | `Storage.java` serializes `Schedule` to `.dat` files |
| **Observer Pattern** | `NotificationService.java` with multiple listeners |
| **Packages** | Organized under `com.example.scheduler.*` |
| **Rule-based Scheduling** | `SchedulingRule` interface, `NoOverlapRule`, `MaxDailyExamsRule`, `SpacingRule` |

---

## Running the Application
1. Navigate to `src/main/java/`.
2. Compile all Java files.
3. Run `com.example.scheduler.Main`.
4. Follow menu options:
   - Add assignments and exams
   - List all assignments/exams
   - Trigger notifications
   - Save/load data

**Date format:** `yyyy-MM-dd HH:mm`  
**Notes:** Exams respect scheduling rules, assignments notify topics due soon.
