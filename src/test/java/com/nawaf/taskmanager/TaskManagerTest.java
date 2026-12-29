package com.nawaf.taskmanager;

import java.time.LocalDate;
import java.util.List;

/**
 * Lightweight self-contained tests (no external framework needed).
 * Run via run-tests.sh; exits with a non-zero code if any check fails.
 */
public class TaskManagerTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        testAddAndFind();
        testCompleteAndDelete();
        testSearchAndFilter();
        testValidation();
        testOverdue();
        System.out.printf("%nTests: %d passed, %d failed%n", passed, failed);
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    private static void testAddAndFind() {
        TaskManager manager = new TaskManager();
        Task task = manager.addTask("Write tests", "Cover core logic", Priority.HIGH, null);
        check("addTask assigns id 1", task.getId() == 1);
        check("new task starts PENDING", task.getStatus() == TaskStatus.PENDING);
        check("findById locates the task", manager.findById(1).isPresent());
        check("findById returns empty for unknown id", manager.findById(99).isEmpty());
        check("size reflects additions", manager.size() == 1);
    }

    private static void testCompleteAndDelete() {
        TaskManager manager = new TaskManager();
        manager.addTask("A", "", Priority.LOW, null);
        manager.addTask("B", "", Priority.LOW, null);
        check("completeTask returns true", manager.completeTask(1));
        check("completed count is 1", manager.countByStatus(TaskStatus.COMPLETED) == 1);
        check("completeTask unknown id returns false", !manager.completeTask(42));
        check("deleteTask returns true", manager.deleteTask(2));
        check("size after delete is 1", manager.size() == 1);
    }

    private static void testSearchAndFilter() {
        TaskManager manager = new TaskManager();
        manager.addTask("Learn Java", "Streams", Priority.HIGH, null);
        manager.addTask("Learn SQL", "Joins", Priority.MEDIUM, null);
        List<Task> results = manager.search("java");
        check("search is case-insensitive", results.size() == 1);
        check("filterByPriority works",
                manager.filterByPriority(Priority.HIGH).size() == 1);
        check("sortedByPriority puts HIGH first",
                manager.sortedByPriority().get(0).getPriority() == Priority.HIGH);
    }

    private static void testValidation() {
        TaskManager manager = new TaskManager();
        boolean thrown = false;
        try {
            manager.addTask("   ", "blank title", Priority.LOW, null);
        } catch (IllegalArgumentException e) {
            thrown = true;
        }
        check("blank title is rejected", thrown);
        check("Priority.fromString defaults to MEDIUM",
                Priority.fromString("unknown") == Priority.MEDIUM);
    }

    private static void testOverdue() {
        TaskManager manager = new TaskManager();
        Task late = manager.addTask("Late", "", Priority.HIGH, LocalDate.now().minusDays(1));
        check("past-due pending task is overdue", late.isOverdue());
        manager.completeTask(late.getId());
        check("completed task is not overdue", !late.isOverdue());
    }
}
