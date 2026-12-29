package com.nawaf.taskmanager;

/** Priority level of a task. */
public enum Priority {
    LOW, MEDIUM, HIGH;

    /** Parses a priority from user input, defaulting to MEDIUM for unknown values. */
    public static Priority fromString(String value) {
        if (value == null) {
            return MEDIUM;
        }
        try {
            return Priority.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return MEDIUM;
        }
    }
}
