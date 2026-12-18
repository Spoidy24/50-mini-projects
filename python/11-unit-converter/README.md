# 11 · Unit Converter

Converts length, mass, temperature, data size and speed — with category checking so you can't convert kilometres to kilograms.

## Features
- Factor-table design: every unit converts through a base unit, so adding a unit is one line
- Temperature handled with real formulas (°C/°F/K)
- Friendly aliases (`kilometre`, `pound`, `feet`, ...)

## Run
```bash
python3 converter.py --demo
python3 converter.py 5 km mi
python3 converter.py 100 c f
python3 converter.py 1.5 GB MB
```

## Concepts used
Dictionaries as data tables, lookup/validation logic, raising `ValueError`, number formatting.
