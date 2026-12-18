# 03 · Expense Analyser

Reads a CSV of expenses and prints totals, category/month breakdowns with ASCII bars, and your biggest single expense.

## Features
- Bundled `sample_expenses.csv` so it runs instantly
- Category share percentages and monthly trend
- Mean / max statistics via the `statistics` module

## Run
```bash
python3 expense_analyser.py --demo            # sample data
python3 expense_analyser.py my_expenses.csv   # your CSV: date,category,description,amount
```

## Concepts used
`csv.DictReader`, `collections.defaultdict`, sorting with key functions, f-string formatting.
