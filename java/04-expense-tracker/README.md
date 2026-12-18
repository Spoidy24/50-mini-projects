# Expense Tracker

Tracks student expenses by category against a monthly budget.

## Features

- Sample hostel/student expenses pre-loaded
- Add expenses with date and category
- Category breakdown with percentage bar chart
- Budget warnings at 80% and over-budget
- Biggest-expense highlight

## How to Run

```bash
cd 04-expense-tracker
javac ExpenseTracker.java
java ExpenseTracker          # interactive mode
java ExpenseTracker --demo   # non-interactive demo with sample data
```

Requires JDK 17 or newer (developed and tested on OpenJDK 21). No external libraries.

## Concepts Used

Records, Streams (sum/max), TreeMap grouping, String.repeat charts.
