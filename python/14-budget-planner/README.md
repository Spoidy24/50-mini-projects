# 14 · Budget Planner

Checks your monthly budget against the 50/30/20 rule (needs/wants/savings) and projects how fast you'll hit a savings goal.

## Features
- Per-category breakdown with income percentages
- Traffic-light verdicts for needs, wants and savings targets
- Savings projection and months-to-goal estimate

## Run
```bash
python3 budget_planner.py --demo
python3 budget_planner.py --income 12000 --spend Hostel=3500 --spend Food=3000 --spend Entertainment=1200 --goal 30000
```

## Concepts used
Pure functions returning dicts, percentage maths, `argparse` repeatable options.
