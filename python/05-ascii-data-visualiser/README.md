# 05 · ASCII Data Visualiser

Draws charts in the terminal with Unicode blocks — no matplotlib needed.

## Features
- Horizontal bar chart, vertical column chart, scatter-style line chart, and sparklines (`▁▂▃▄▅▆▇█`)
- Bundled sample data (study hours per day) or your own JSON file

## Run
```bash
python3 visualiser.py --demo
python3 visualiser.py --json data.json   # {"Mon": 4, "Tue": 6, ...}
```

## Concepts used
Scaling/normalisation maths, 2D grid building, Unicode block characters, JSON input.
