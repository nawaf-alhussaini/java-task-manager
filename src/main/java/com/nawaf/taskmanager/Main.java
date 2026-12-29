package com.nawaf.taskmanager;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/**
 * Command-line interface for the Task Manager.
 *
 * Run with no arguments for the interactive menu,
 * or with --demo to see a scripted example run.
 */
public class Main {

    private final TaskManager manager = new TaskManager();
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Main app = new Main();
        if (args.length > 0 && args[0].equals("--demo")) {
            app.runDemo();
        } else {
            app.runInteractive();
        }
    }

    /** Scripted example showing the main features without user input. */
    private void runDemo() {
        System.out.println("=== Java Task Manager (demo) ===");
        manager.addTask("Prepare CV", "Update portfolio links", Priority.HIGH, LocalDate.now().plusDays(1));
        manager.addTask("Study Java collections", "List, Map, Stream API", Priority.MEDIUM, LocalDate.now().plusDays(3));
        manager.addTask("Build portfolio website", "HTML, CSS, JavaScript", Priority.HIGH, LocalDate.now().plusDays(2));
        manager.addTask("Read SQL notes", "Joins and indexing", Priority.LOW, null);

        printTasks("All tasks:", manager.getAllTasks());
        manager.completeTask(1);
        manager.updateStatus(3, TaskStatus.IN_PROGRESS);
        printTasks("After completing #1 and starting #3:", manager.getAllTasks());
        printTasks("High priority tasks:", manager.filterByPriority(Priority.HIGH));
        printTasks("Search results for 'java':", manager.search("java"));
        System.out.printf("Summary: %d total, %d completed, %d pending%n",
                manager.size(),
                manager.countByStatus(TaskStatus.COMPLETED),
                manager.countByStatus(TaskStatus.PENDING));
    }

    private void runInteractive() {
        System.out.println("=== Java Task Manager ===");
        boolean running = true;
        while (running) {
            System.out.println("""
                    1) Add task        2) List tasks     3) Complete task
                    4) Delete task     5) Search tasks   6) Summary
                    0) Exit""");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> addTaskInteractive();
                case "2" -> printTasks("All tasks:", manager.getAllTasks());
                case "3" -> changeTask("complete");
                case "4" -> changeTask("delete");
                case "5" -> {
                    System.out.print("Keyword: ");
                    printTasks("Search results:", manager.search(scanner.nextLine()));
                }
                case "6" -> System.out.printf("Total: %d | Pending: %d | In progress: %d | Completed: %d%n",
                        manager.size(),
                        manager.countByStatus(TaskStatus.PENDING),
                        manager.countByStatus(TaskStatus.IN_PROGRESS),
                        manager.countByStatus(TaskStatus.COMPLETED));
                case "0" -> running = false;
                default -> System.out.println("Invalid option, please try again.");
            }
            System.out.println();
        }
        System.out.println("Goodbye!");
    }

    private void addTaskInteractive() {
        System.out.print("Title: ");
        String title = scanner.nextLine();
        System.out.print("Description (optional): ");
        String description = scanner.nextLine();
        System.out.print("Priority (LOW/MEDIUM/HIGH): ");
        Priority priority = Priority.fromString(scanner.nextLine());
        System.out.print("Due date yyyy-MM-dd (optional): ");
        String dueInput = scanner.nextLine().trim();
        LocalDate dueDate = null;
        if (!dueInput.isEmpty()) {
            try {
                dueDate = LocalDate.parse(dueInput);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format; task will have no due date.");
            }
        }
        try {
            Task task = manager.addTask(title, description, priority, dueDate);
            System.out.println("Added: " + task);
        } catch (IllegalArgumentException e) {
            System.out.println("Could not add task: " + e.getMessage());
        }
    }

    private void changeTask(String action) {
        System.out.print("Task id: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            boolean done = action.equals("complete")
                    ? manager.completeTask(id)
                    : manager.deleteTask(id);
            System.out.println(done ? "Done." : "No task found with id " + id + ".");
        } catch (NumberFormatException e) {
            System.out.println("Please enter a numeric id.");
        }
    }

    private void printTasks(String heading, List<Task> tasks) {
        System.out.println(heading);
        if (tasks.isEmpty()) {
            System.out.println("  (no tasks)");
        } else {
            tasks.forEach(t -> System.out.println("  " + t));
        }
    }
}
