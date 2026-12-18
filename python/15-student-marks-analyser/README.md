# 15 · Student Marks Analyser

Turns raw subject marks into a ranked report card: totals, percentages, grades, best/weakest subjects, class average and per-subject statistics.

## Features
- Rank list with A+–F grading
- Topper, class average and pass-rate summary
- Subject-wise average / highest / lowest

## Run
```bash
python3 marks_analyser.py --demo
```
Edit the `SAMPLE` dict, or `from marks_analyser import analyse` and pass your own `{name: {subject: marks}}`.

## Concepts used
Nested dictionaries, `statistics.mean`, sorting with key functions, table formatting with f-strings.
