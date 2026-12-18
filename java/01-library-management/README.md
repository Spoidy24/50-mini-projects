# Library Management System

A CLI library catalogue with issue/return tracking and late fines.

## Features

- Pre-loaded catalogue of CS books
- Add, list and search books by title/author
- Issue books to members
- Return with automatic fine (Rs.5/day after 14 days)
- Availability statistics

## How to Run

```bash
cd 01-library-management
javac LibraryManagement.java
java LibraryManagement          # interactive mode
java LibraryManagement --demo   # non-interactive demo with sample data
```

Requires JDK 17 or newer (developed and tested on OpenJDK 21). No external libraries.

## Concepts Used

OOP classes, ArrayList, Streams, Scanner input, switch expressions.
