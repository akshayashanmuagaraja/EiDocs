package com.astronaut.scheduler.cli;

import com.astronaut.scheduler.factory.TaskFactory;
import com.astronaut.scheduler.manager.ScheduleManager;
import com.astronaut.scheduler.model.PriorityLevel;
import com.astronaut.scheduler.model.Task;
import com.astronaut.scheduler.observer.ConflictObserver;
import com.astronaut.scheduler.exception.TaskConflictException;
import com.astronaut.scheduler.exception.TaskNotFoundException;
import com.astronaut.scheduler.exception.InvalidTimeException;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;
import java.util.logging.Logger;
import com.astronaut.scheduler.util.LogUtil;

public class Menu {
    private static final Logger LOGGER = LogUtil.getLogger(Menu.class.getName());
    private final Scanner scanner = new Scanner(System.in);
    private final ScheduleManager manager = ScheduleManager.getInstance();

    public Menu() {
        // register a simple conflict observer that prints warnings
        manager.registerObserver(new ConflictObserver());
    }

    public void run() {
        boolean exit = false;
        while (!exit) {
            printMenu();
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1": addTask(); break;
                    case "2": removeTask(); break;
                    case "3": viewTasks(); break;
                    case "4": editTask(); break;
                    case "5": markCompleted(); break;
                    case "6": filterByPriority(); break;
                    case "0": exit = true; break;
                    default: System.out.println("Invalid option. Try again."); break;
                }
            } catch (Exception ex) {
                LOGGER.warning("Operation failed: " + ex.getMessage());
                System.out.println("Error: " + ex.getMessage());
            }
        }
        scanner.close();
    }

    private void printMenu() {
        System.out.println("\n=== Astronaut Daily Schedule Organizer ===");
        System.out.println("1) Add Task");
        System.out.println("2) Remove Task");
        System.out.println("3) View All Tasks");
        System.out.println("4) Edit Task");
        System.out.println("5) Mark Task Completed");
        System.out.println("6) View Tasks by Priority");
        System.out.println("0) Exit");
        System.out.print("Choose an option: ");
    }

    private void addTask() {
        System.out.print("Enter description: ");
        String desc = scanner.nextLine().trim();
        System.out.print("Enter start time (HH:mm): ");
        String start = scanner.nextLine().trim();
        System.out.print("Enter end time (HH:mm): ");
        String end = scanner.nextLine().trim();
        System.out.print("Enter priority (HIGH/MEDIUM/LOW): ");
        String pr = scanner.nextLine().trim().toUpperCase();

        PriorityLevel priority = PriorityLevel.fromString(pr);
        Task t = TaskFactory.createTask(desc, start, end, priority);
        try {
            manager.addTask(t);
            System.out.println("Task added successfully. No conflicts.");
        } catch (TaskConflictException ex) {
            System.out.println("Error: Task conflicts with existing task '" + ex.getConflictingTaskName() + "'.");
        }
    }

    private void removeTask() {
        System.out.print("Enter description of task to remove: ");
        String desc = scanner.nextLine().trim();
        try {
            manager.removeTaskByDescription(desc);
            System.out.println("Task removed successfully.");
        } catch (TaskNotFoundException ex) {
            System.out.println("Error: Task not found.");
        }
    }

    private void viewTasks() {
        List<Task> tasks = manager.getAllTasks();
        if (tasks.isEmpty()) {
            System.out.println("No tasks scheduled for the day.");
            return;
        }
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("HH:mm");
        int i=1;
        for (Task t : tasks) {
            System.out.printf("%d) %s - %s: %s [%s] %s\n", i++, t.getStart().format(fmt), t.getEnd().format(fmt),
                    t.getDescription(), t.getPriority(), t.isCompleted() ? "(Completed)" : "");
        }
    }

    private void editTask() {
        System.out.print("Enter description of task to edit: ");
        String desc = scanner.nextLine().trim();
        try {
            Task existing = manager.getTaskByDescription(desc);
            System.out.println("Leave field empty to keep current value.");
            System.out.print("New description (current: " + existing.getDescription() + "): ");
            String nd = scanner.nextLine().trim();
            System.out.print("New start time (HH:mm) (current: " + existing.getStart().toString() + "): ");
            String ns = scanner.nextLine().trim();
            System.out.print("New end time (HH:mm) (current: " + existing.getEnd().toString() + "): ");
            String ne = scanner.nextLine().trim();
            System.out.print("New priority (HIGH/MEDIUM/LOW) (current: " + existing.getPriority() + "): ");
            String np = scanner.nextLine().trim();

            String newDesc = nd.isEmpty() ? existing.getDescription() : nd;
            String newStart = ns.isEmpty() ? existing.getStart().toString() : ns;
            String newEnd = ne.isEmpty() ? existing.getEnd().toString() : ne;
            PriorityLevel newPriority = np.isEmpty() ? existing.getPriority() : PriorityLevel.fromString(np.toUpperCase());

            Task updated = TaskFactory.createTask(newDesc, newStart, newEnd, newPriority);
            manager.updateTask(existing.getDescription(), updated);
            System.out.println("Task updated successfully.");
        } catch (TaskNotFoundException ex) {
            System.out.println("Error: Task not found.");
        } catch (TaskConflictException ex) {
            System.out.println("Error: Task conflicts with existing task '" + ex.getConflictingTaskName() + "'.");
        } catch (InvalidTimeException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    private void markCompleted() {
        System.out.print("Enter description of task to mark completed: ");
        String desc = scanner.nextLine().trim();
        try {
            manager.markTaskCompleted(desc);
            System.out.println("Task marked as completed.");
        } catch (TaskNotFoundException ex) {
            System.out.println("Error: Task not found.");
        }
    }

    private void filterByPriority() {
        System.out.print("Enter priority to filter (HIGH/MEDIUM/LOW): ");
        String pr = scanner.nextLine().trim().toUpperCase();
        PriorityLevel priority = PriorityLevel.fromString(pr);
        List<Task> tasks = manager.getTasksByPriority(priority);
        if (tasks.isEmpty()) {
            System.out.println("No tasks with priority " + priority);
            return;
        }
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("HH:mm");
        int i=1;
        for (Task t : tasks) {
            System.out.printf("%d) %s - %s: %s [%s]\n", i++, t.getStart().format(fmt), t.getEnd().format(fmt),
                    t.getDescription(), t.getPriority());
        }
    }
}
