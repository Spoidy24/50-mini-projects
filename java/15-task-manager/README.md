# Task Manager

A to-do list with priorities, due labels and a completion progress bar.

## Features

- HIGH/MEDIUM/LOW priorities (enum)
- Add, toggle done, delete tasks
- Pending-only view sorted by priority
- Progress bar and per-priority pending counts

## How to Run

```bash
cd 15-task-manager
javac TaskManager.java
java TaskManager          # interactive mode
java TaskManager --demo   # non-interactive demo with sample data
```

Requires JDK 17 or newer (developed and tested on OpenJDK 21). No external libraries.

## Concepts Used

Enums, Comparator chaining, Streams, String.repeat.
