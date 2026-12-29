package com.nawaf.taskmanager;

import java.time.LocalDate;
import java.util.Objects;

/**
 * A single task managed by the application.
 * Immutable identity (id, title) with mutable status so a task can
 * move through its lifecycle.
 */
public class Task {

    private final int id;
    private final String title;
    private final String description;
    private final Priority priority;
    private final LocalDate dueDate;
    private TaskStatus status;

    public Task(int id, String title, String description, Priority priority, LocalDate dueDate) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Task title must not be blank.");
        }
        this.id = id;
        this.title = title.trim();
        this.description = description == null ? "" : description.trim();
        this.priority = priority == null ? Priority.MEDIUM : priority;
        this.dueDate = dueDate;
        this.status = TaskStatus.PENDING;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public Priority getPriority() { return priority; }
    public LocalDate getDueDate() { return dueDate; }
    public TaskStatus getStatus() { return status; }

    public void setStatus(TaskStatus status) {
        this.status = Objects.requireNonNull(status, "status");
    }

    public boolean isCompleted() {
        return status == TaskStatus.COMPLETED;
    }

    public boolean isOverdue() {
        return dueDate != null && !isCompleted() && dueDate.isBefore(LocalDate.now());
    }

    @Override
    public String toString() {
        String due = dueDate == null ? "no due date" : "due " + dueDate;
        String overdue = isOverdue() ? " [OVERDUE]" : "";
        return String.format("#%d [%s] %s (%s priority, %s)%s",
                id, status, title, priority, due, overdue);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Task other)) return false;
        return id == other.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
