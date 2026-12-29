package com.nawaf.taskmanager;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * Core business logic: stores tasks in memory and provides
 * create / read / update / delete / search operations.
 * Kept independent from the CLI so it can be unit tested and reused
 * by a future GUI or web layer.
 */
public class TaskManager {

    private final List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    /** Adds a new task and returns it (with its generated id). */
    public Task addTask(String title, String description, Priority priority, LocalDate dueDate) {
        Task task = new Task(nextId++, title, description, priority, dueDate);
        tasks.add(task);
        return task;
    }

    /** Returns an unmodifiable snapshot of all tasks, ordered by id. */
    public List<Task> getAllTasks() {
        return List.copyOf(tasks);
    }

    public Optional<Task> findById(int id) {
        return tasks.stream().filter(t -> t.getId() == id).findFirst();
    }

    /** Marks a task as completed. Returns false if the id does not exist. */
    public boolean completeTask(int id) {
        return updateStatus(id, TaskStatus.COMPLETED);
    }

    public boolean updateStatus(int id, TaskStatus status) {
        Optional<Task> task = findById(id);
        task.ifPresent(t -> t.setStatus(status));
        return task.isPresent();
    }

    /** Deletes a task. Returns false if the id does not exist. */
    public boolean deleteTask(int id) {
        return tasks.removeIf(t -> t.getId() == id);
    }

    /** Case-insensitive search in title and description. */
    public List<Task> search(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return getAllTasks();
        }
        String needle = keyword.trim().toLowerCase();
        return tasks.stream()
                .filter(t -> t.getTitle().toLowerCase().contains(needle)
                        || t.getDescription().toLowerCase().contains(needle))
                .toList();
    }

    public List<Task> filterByStatus(TaskStatus status) {
        return tasks.stream().filter(t -> t.getStatus() == status).toList();
    }

    public List<Task> filterByPriority(Priority priority) {
        return tasks.stream().filter(t -> t.getPriority() == priority).toList();
    }

    /** Tasks sorted by priority (HIGH first), then by due date. */
    public List<Task> sortedByPriority() {
        return tasks.stream()
                .sorted(Comparator
                        .comparing(Task::getPriority, Comparator.reverseOrder())
                        .thenComparing(Task::getDueDate,
                                Comparator.nullsLast(Comparator.naturalOrder())))
                .toList();
    }

    public long countByStatus(TaskStatus status) {
        return tasks.stream().filter(t -> t.getStatus() == status).count();
    }

    public int size() {
        return tasks.size();
    }
}
