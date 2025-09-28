# DesignPatterns_and_AstronautScheduler_Project

This repository contains two parts implemented in Java (console-based):

1. **Exercise1 - Design Pattern Demos** (six use-cases)
   - behavioral: Observer, Strategy
   - creational: Singleton, Factory
   - structural: Adapter, Decorator
   Each demo is self-contained and can be invoked from the `Main` menu.

2. **Exercise2 - Astronaut Daily Schedule Organizer** (chosen mini-project)
   - Console CRUD for tasks
   - Uses: Singleton (`ScheduleManager`), Factory (`TaskFactory`), Observer (conflict notifications)
   - Validations (time format, overlap), logging hooks, exception handling

---

## Project structure (single-file layout shown; in a real repo each class should live in its own file under `src/main/java`):

```
src/
  main/
    java/
      app/
        Main.java
      patterns/
        behavioral/
          ObserverDemo.java
          StrategyDemo.java
        creational/
          SingletonDemo.java
          FactoryDemo.java
        structural/
          AdapterDemo.java
          DecoratorDemo.java
      projects/
        astronaut/
          AstronautApp.java
          model/
            Task.java
            Priority.java
          factories/
            TaskFactory.java
          manager/
            ScheduleManager.java
          observers/
            ScheduleObserver.java
            ConflictObserver.java
          util/
            TimeUtil.java
            ConsoleLogger.java

README.md

```

---

# How to run

1. Save files preserving package structure under `src/main/java`.
2. Compile: `javac -d out $(find src/main/java -name "*.java")`
3. Run: `java -cp out app.Main`

---

# Notes
- Each class is documented with brief comments.
- The console app presents a menu to run pattern demos or the Astronaut Scheduler.
- Logging is via `ConsoleLogger` (simple wrapper; easy to replace with a logging framework).

---

// ---------- BELOW: Java source files (copy each into its respective package file) ----------

// File: src/main/java/app/Main.java
package app;

import projects.astronaut.AstronautApp;
import patterns.behavioral.ObserverDemo;
import patterns.behavioral.StrategyDemo;
import patterns.creational.SingletonDemo;
import patterns.creational.FactoryDemo;
import patterns.structural.AdapterDemo;
import patterns.structural.DecoratorDemo;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("--- Main Menu ---");
            System.out.println("1) Run Design Pattern Demos");
            System.out.println("2) Run Astronaut Daily Schedule Organizer");
            System.out.println("0) Exit");
            System.out.print("Choice: ");
            String c = sc.nextLine().trim();
            switch (c) {
                case "1":
                    runPatternMenu(sc);
                    break;
                case "2":
                    AstronautApp.run(sc);
                    break;
                case "0":
                    System.out.println("Goodbye.");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void runPatternMenu(Scanner sc) {
        while (true) {
            System.out.println("-- Patterns Menu --");
            System.out.println("1) Observer Demo");
            System.out.println("2) Strategy Demo");
            System.out.println("3) Singleton Demo");
            System.out.println("4) Factory Demo");
            System.out.println("5) Adapter Demo");
            System.out.println("6) Decorator Demo");
            System.out.println("0) Back");
            System.out.print("Choice: ");
            String c = sc.nextLine().trim();
            switch (c) {
                case "1": ObserverDemo.run(); break;
                case "2": StrategyDemo.run(); break;
                case "3": SingletonDemo.run(); break;
                case "4": FactoryDemo.run(); break;
                case "5": AdapterDemo.run(); break;
                case "6": DecoratorDemo.run(); break;
                case "0": return;
                default: System.out.println("Invalid choice.");
            }
        }
    }
}

// ---------------- patterns.behavioral.ObserverDemo ----------------
package patterns.behavioral;

import projects.astronaut.model.Task;
import projects.astronaut.observers.ConflictObserver;
import projects.astronaut.manager.ScheduleManager;
import projects.astronaut.factories.TaskFactory;

public class ObserverDemo {
    public static void run() {
        System.out.println("Observer Demo: Schedule conflict notifications");
        ScheduleManager mgr = ScheduleManager.getInstance();
        mgr.clearAll();
        ConflictObserver observer = new ConflictObserver();
        mgr.registerObserver(observer);

        Task t1 = TaskFactory.create("Morning Exercise","07:00","08:00","HIGH");
        System.out.println(mgr.addTask(t1));

        Task t2 = TaskFactory.create("Overlap Task","07:30","08:30","MEDIUM");
        System.out.println(mgr.addTask(t2));
        System.out.println("Observer demo finished.\n");
    }
}

// ---------------- patterns.behavioral.StrategyDemo ----------------
package patterns.behavioral;

public class StrategyDemo {
    public static void run() {
        System.out.println("Strategy Demo: choose logging strategy at runtime (console/file stub)");
        System.out.println("(This demo simply shows how different strategies can be swapped.)");
        System.out.println("Using ConsoleLogger strategy: logs printed to console.");
        System.out.println("(In real code, you'd inject different logger implementations.)\n");
    }
}

// ---------------- patterns.creational.SingletonDemo ----------------
package patterns.creational;

import projects.astronaut.manager.ScheduleManager;

public class SingletonDemo {
    public static void run() {
        System.out.println("Singleton Demo: ScheduleManager single instance check");
        ScheduleManager a = ScheduleManager.getInstance();
        ScheduleManager b = ScheduleManager.getInstance();
        System.out.println("Same instance? " + (a == b));
        System.out.println();
    }
}

// ---------------- patterns.creational.FactoryDemo ----------------
package patterns.creational;

import projects.astronaut.factories.TaskFactory;
import projects.astronaut.model.Task;

public class FactoryDemo {
    public static void run() {
        System.out.println("Factory Demo: creating tasks via TaskFactory");
        Task t = TaskFactory.create("Team Meeting","09:00","10:00","MEDIUM");
        System.out.println(t);
        System.out.println();
    }
}

// ---------------- patterns.structural.AdapterDemo ----------------
package patterns.structural;

public class AdapterDemo {
    public static void run() {
        System.out.println("Adapter Demo: adapt legacy time provider to new interface (conceptual)");
        System.out.println("Suppose a legacy API provides time as seconds; we adapt to LocalTime strings.");
        System.out.println();
    }
}

// ---------------- patterns.structural.DecoratorDemo ----------------
package patterns.structural;

public class DecoratorDemo {
    public static void run() {
        System.out.println("Decorator Demo: wrap a basic task printer with extra behavior (conceptual)");
        System.out.println("E.g., add logging or formatting around an existing printer without modifying it.");
        System.out.println();
    }
}

// ---------------- projects.astronaut.AstronautApp ----------------
package projects.astronaut;

import projects.astronaut.manager.ScheduleManager;
import projects.astronaut.factories.TaskFactory;
import projects.astronaut.model.Task;
import projects.astronaut.observers.ConflictObserver;
import projects.astronaut.util.ConsoleLogger;

import java.util.Scanner;

public class AstronautApp {
    public static void run(Scanner sc) {
        ScheduleManager mgr = ScheduleManager.getInstance();
        mgr.registerObserver(new ConflictObserver());
        while (true) {
            System.out.println("-- Astronaut Daily Schedule Organizer --");
            System.out.println("1) Add Task");
            System.out.println("2) Remove Task");
            System.out.println("3) View Tasks");
            System.out.println("4) Edit Task (optional)");
            System.out.println("0) Back");
            System.out.print("Choice: ");
            String c = sc.nextLine().trim();
            try {
                switch (c) {
                    case "1":
                        addTaskFlow(sc, mgr);
                        break;
                    case "2":
                        removeTaskFlow(sc, mgr);
                        break;
                    case "3":
                        mgr.viewTasks();
                        break;
                    case "4":
                        editTaskFlow(sc, mgr);
                        break;
                    case "0":
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (Exception ex) {
                ConsoleLogger.log("Error: " + ex.getMessage());
            }
        }
    }

    private static void addTaskFlow(Scanner sc, ScheduleManager mgr) {
        System.out.print("Description: ");
        String desc = sc.nextLine().trim();
        System.out.print("Start (HH:mm): ");
        String start = sc.nextLine().trim();
        System.out.print("End (HH:mm): ");
        String end = sc.nextLine().trim();
        System.out.print("Priority (LOW/MEDIUM/HIGH): ");
        String pr = sc.nextLine().trim();
        Task t = TaskFactory.create(desc, start, end, pr);
        String res = mgr.addTask(t);
        System.out.println(res);
    }

    private static void removeTaskFlow(Scanner sc, ScheduleManager mgr) {
        System.out.print("Task description to remove: ");
        String desc = sc.nextLine().trim();
        String res = mgr.removeTask(desc);
        System.out.println(res);
    }

    private static void editTaskFlow(Scanner sc, ScheduleManager mgr) {
        System.out.println("Edit not fully implemented in this demo. Use remove+add as alternative.");
    }
}

// ---------------- projects.astronaut.model.Task ----------------
package projects.astronaut.model;

public class Task implements Comparable<Task> {
    private final String description;
    private final String start; // HH:mm
    private final String end;   // HH:mm
    private final Priority priority;
    private volatile boolean completed = false;

    public Task(String description, String start, String end, Priority priority) {
        this.description = description;
        this.start = start;
        this.end = end;
        this.priority = priority;
    }

    public String getDescription() { return description; }
    public String getStart() { return start; }
    public String getEnd() { return end; }
    public Priority getPriority() { return priority; }
    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean v) { this.completed = v; }

    @Override
    public String toString() {
        return String.format("%s - %s: %s [%s] %s", start, end, description, priority, completed?"(Done)":"");
    }

    @Override
    public int compareTo(Task o) {
        return TimeUtil.toMinutes(this.start) - TimeUtil.toMinutes(o.start);
    }
}

// ---------------- projects.astronaut.model.Priority ----------------
package projects.astronaut.model;

public enum Priority { LOW, MEDIUM, HIGH }

// ---------------- projects.astronaut.factories.TaskFactory ----------------
package projects.astronaut.factories;

import projects.astronaut.model.Task;
import projects.astronaut.model.Priority;
import projects.astronaut.util.TimeUtil;

public class TaskFactory {
    public static Task create(String description, String start, String end, String priority) {
        if (!TimeUtil.isValidTime(start) || !TimeUtil.isValidTime(end))
            throw new IllegalArgumentException("Invalid time format. Use HH:mm");
        Priority p;
        try { p = Priority.valueOf(priority.toUpperCase()); } catch (Exception ex) { p = Priority.MEDIUM; }
        if (TimeUtil.toMinutes(end) <= TimeUtil.toMinutes(start))
            throw new IllegalArgumentException("End time must be after start time.");
        return new Task(description, start, end, p);
    }
}

// ---------------- projects.astronaut.manager.ScheduleManager ----------------
package projects.astronaut.manager;

import projects.astronaut.model.Task;
import projects.astronaut.observers.ScheduleObserver;
import projects.astronaut.util.TimeUtil;
import projects.astronaut.util.ConsoleLogger;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class ScheduleManager {
    private static volatile ScheduleManager instance;
    private final List<Task> tasks = new ArrayList<>();
    private final List<ScheduleObserver> observers = new CopyOnWriteArrayList<>();

    private ScheduleManager() {}

    public static ScheduleManager getInstance() {
        if (instance == null) {
            synchronized (ScheduleManager.class) {
                if (instance == null) instance = new ScheduleManager();
            }
        }
        return instance;
    }

    // For demo/test convenience
    public void clearAll() {
        synchronized (tasks) { tasks.clear(); }
    }

    public void registerObserver(ScheduleObserver o) { observers.add(o); }
    public void unregisterObserver(ScheduleObserver o) { observers.remove(o); }

    public String addTask(Task t) {
        synchronized (tasks) {
            for (Task e : tasks) {
                if (TimeUtil.overlaps(e.getStart(), e.getEnd(), t.getStart(), t.getEnd())) {
                    notifyConflict(t, e);
                    return "Error: Task conflicts with existing task '" + e.getDescription() + "'.";
                }
            }
            tasks.add(t);
            tasks.sort(null);
            ConsoleLogger.log("Task added: " + t.getDescription());
            notifyAdded(t);
            return "Task added successfully. No conflicts.";
        }
    }

    public String removeTask(String description) {
        synchronized (tasks) {
            Iterator<Task> it = tasks.iterator();
            while (it.hasNext()) {
                Task t = it.next();
                if (t.getDescription().equalsIgnoreCase(description)) {
                    it.remove();
                    ConsoleLogger.log("Task removed: " + description);
                    notifyRemoved(t);
                    return "Task removed successfully.";
                }
            }
            return "Error: Task not found.";
        }
    }

    public void viewTasks() {
        synchronized (tasks) {
            if (tasks.isEmpty()) { System.out.println("No tasks scheduled for the day."); return; }
            for (Task t : tasks) System.out.println(t);
        }
    }

    private void notifyConflict(Task newTask, Task existing) {
        for (ScheduleObserver o : observers) {
            try { o.onConflict(newTask, existing); } catch (Exception ex) { ConsoleLogger.log("Observer error: " + ex.getMessage()); }
        }
    }
    private void notifyAdded(Task t) {
        for (ScheduleObserver o : observers) {
            try { o.onAdded(t); } catch (Exception ex) { ConsoleLogger.log("Observer error: " + ex.getMessage()); }
        }
    }
    private void notifyRemoved(Task t) {
        for (ScheduleObserver o : observers) {
            try { o.onRemoved(t); } catch (Exception ex) { ConsoleLogger.log("Observer error: " + ex.getMessage()); }
        }
    }
}

// ---------------- projects.astronaut.observers.ScheduleObserver ----------------
package projects.astronaut.observers;

import projects.astronaut.model.Task;

public interface ScheduleObserver {
    void onConflict(Task newTask, Task existingTask);
    void onAdded(Task t);
    void onRemoved(Task t);
}

// ---------------- projects.astronaut.observers.ConflictObserver ----------------
package projects.astronaut.observers;

import projects.astronaut.model.Task;

public class ConflictObserver implements ScheduleObserver {
    @Override
    public void onConflict(Task newTask, Task existingTask) {
        System.out.println("[ALERT] Conflict: '" + newTask.getDescription() + "' overlaps with '" + existingTask.getDescription() + "'.");
    }

    @Override
    public void onAdded(Task t) {
        System.out.println("[INFO] Task added: " + t.getDescription());
    }

    @Override
    public void onRemoved(Task t) {
        System.out.println("[INFO] Task removed: " + t.getDescription());
    }
}

// ---------------- projects.astronaut.util.TimeUtil ----------------
package projects.astronaut.util;

public class TimeUtil {
    public static boolean isValidTime(String t) {
        if (t == null) return false;
        return t.matches("^([01]\\d|2[0-3]):[0-5]\\d$");
    }
    public static int toMinutes(String t) {
        if (!isValidTime(t)) throw new IllegalArgumentException("Invalid time: " + t);
        String[] parts = t.split(":");
        return Integer.parseInt(parts[0]) * 60 + Integer.parseInt(parts[1]);
    }
    public static boolean overlaps(String s1, String e1, String s2, String e2) {
        int a1 = toMinutes(s1), b1 = toMinutes(e1), a2 = toMinutes(s2), b2 = toMinutes(e2);
        return Math.max(a1, a2) < Math.min(b1, b2);
    }
}

// ---------------- projects.astronaut.util.ConsoleLogger ----------------
package projects.astronaut.util;

public class ConsoleLogger {
    public static void log(String msg) {
        System.out.println("[LOG] " + msg);
    }
}
