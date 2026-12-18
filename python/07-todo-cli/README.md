# 07 · To-Do CLI

A task manager with priorities, due dates and overdue warnings, persisted to `tasks.json`.

## Features
- `add` / `list` / `done` / `remove` subcommands
- Sorted by completion, then priority, then due date
- Overdue tasks flagged automatically

## Run
```bash
python3 todo.py --demo
python3 todo.py add "Revise DSA" --priority high --due 2026-12-20
python3 todo.py list
python3 todo.py done 1
python3 todo.py remove 1
```

## Concepts used
`argparse` subparsers, JSON persistence, classes, `datetime.date`, custom sort keys.
