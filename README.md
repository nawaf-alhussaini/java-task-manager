# Java Task Manager

A command-line task management application written in pure Java (JDK 17+), demonstrating clean object-oriented design. It lets you create, list, search, filter, complete, and delete tasks with priorities, due dates, and overdue detection.

## Features

- Add tasks with title, description, priority (LOW / MEDIUM / HIGH), and optional due date
- List all tasks with status, priority, and overdue highlighting
- Complete or delete tasks by id
- Case-insensitive keyword search across titles and descriptions
- Filter by status or priority; sort by priority then due date
- Summary statistics (pending / in progress / completed)
- Input validation with clear error messages
- Scripted `--demo` mode and a self-contained test suite (no external dependencies)

## Technologies

- Java 17+ (records-free classic OOP, enums, Stream API, `java.time`)
- No external libraries — compiles and runs with the JDK alone

## Architecture

The code is split so the business logic is independent from the user interface, making it easy to test and to extend with a GUI or web layer later:

```
src/main/java/com/nawaf/taskmanager/
├── Main.java         # CLI: interactive menu + --demo mode
├── TaskManager.java  # Core logic: CRUD, search, filter, sort, statistics
├── Task.java         # Task entity with validation and overdue logic
├── TaskStatus.java   # Enum: PENDING, IN_PROGRESS, COMPLETED
└── Priority.java     # Enum: LOW, MEDIUM, HIGH (with safe parsing)
src/test/java/com/nawaf/taskmanager/
└── TaskManagerTest.java  # Self-contained tests, no framework needed
```

## Getting Started

Requirements: JDK 17 or newer (`javac -version` to check).

```bash
git clone https://github.com/nawaf-alhussaini/java-task-manager.git
cd java-task-manager

# Interactive menu
./run.sh

# Scripted demo (no input needed)
./run.sh --demo

# Run the tests
./run-tests.sh
```

Or compile and run manually:

```bash
mkdir -p out
javac -d out $(find src/main/java -name '*.java')
java -cp out com.nawaf.taskmanager.Main --demo
```

## Example Output (demo mode)

```
=== Java Task Manager (demo) ===
All tasks:
  #1 [PENDING] Prepare CV (HIGH priority, due 2026-12-30)
  #2 [PENDING] Study Java collections (MEDIUM priority, due 2027-01-01)
  ...
Summary: 4 total, 1 completed, 2 pending
```

## Future Improvements

- Persist tasks to a file or SQLite database
- Edit existing tasks and add categories/tags
- REST API version with Spring Boot

## Author

Nawaf Odeh Hudairi Al-Hussaini — Software Engineer, Riyadh, Saudi Arabia.
GitHub: https://github.com/nawaf-alhussaini

## License

This project is licensed under the [MIT License](LICENSE).
