# 10 · Contact Book

CRUD contact manager with validation and search, persisted to `contacts.json`.

## Features
- Add / list / search (name, city or phone) / delete
- Regex validation for phone numbers and emails, duplicate-name protection
- `Contact` as a dataclass, cleanly separated from storage

## Run
```bash
python3 contacts.py --demo
python3 contacts.py add "Aarav Sharma" "+91 98765 43210" --city Patna
python3 contacts.py search patna
python3 contacts.py list
python3 contacts.py delete "Aarav Sharma"
```

## Concepts used
`dataclasses`, regex validation, JSON serialisation with `asdict`, exception handling.
