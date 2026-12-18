#!/usr/bin/env python3
"""Unit Converter - length, mass, temperature, data and speed.

Linear units convert through a base unit (factor table); temperature
needs formulas, so it is handled separately.
"""
import argparse

# factor = how many base units one of these equals
UNITS = {
    "length": {"base": "m", "units": {"mm": 0.001, "cm": 0.01, "m": 1, "km": 1000,
                                      "in": 0.0254, "ft": 0.3048, "mi": 1609.344}},
    "mass": {"base": "kg", "units": {"g": 0.001, "kg": 1, "t": 1000, "lb": 0.453592, "oz": 0.0283495}},
    "data": {"base": "B", "units": {"B": 1, "KB": 1024, "MB": 1024**2, "GB": 1024**3, "TB": 1024**4}},
    "speed": {"base": "m/s", "units": {"m/s": 1, "km/h": 1000/3600, "mph": 0.44704}},
}
ALIASES = {"metre": "m", "meter": "m", "kilometre": "km", "kilometer": "km",
           "gram": "g", "kilogram": "kg", "pound": "lb", "mile": "mi", "feet": "ft"}

def _find(unit):
    unit = ALIASES.get(unit.lower(), unit)
    for category, spec in UNITS.items():
        if unit in spec["units"]:
            return category, unit
    return None, unit

def convert(value: float, from_unit: str, to_unit: str) -> float:
    if from_unit.lower() in ("c", "f", "k") or to_unit.lower() in ("c", "f", "k"):
        return convert_temperature(value, from_unit.lower(), to_unit.lower())
    cat_from, u_from = _find(from_unit)
    cat_to, u_to = _find(to_unit)
    if cat_from is None or cat_to is None:
        raise ValueError(f"Unknown unit: {from_unit if cat_from is None else to_unit}")
    if cat_from != cat_to:
        raise ValueError(f"Cannot convert {cat_from} ({from_unit}) to {cat_to} ({to_unit})")
    base_value = value * UNITS[cat_from]["units"][u_from]
    return base_value / UNITS[cat_from]["units"][u_to]

def convert_temperature(value, from_unit, to_unit):
    celsius = {"c": value, "f": (value - 32) * 5 / 9, "k": value - 273.15}[from_unit]
    return {"c": celsius, "f": celsius * 9 / 5 + 32, "k": celsius + 273.15}[to_unit]

def demo():
    examples = [(5, "km", "mi"), (100, "c", "f"), (37, "c", "f"), (70, "kg", "lb"),
                (1.5, "GB", "MB"), (60, "km/h", "m/s"), (6, "ft", "cm"), (0, "c", "k")]
    for value, src, dst in examples:
        print(f"{value} {src} = {convert(value, src, dst):,.4g} {dst}")
    try:
        convert(5, "km", "kg")
    except ValueError as e:
        print("Expected error:", e)

if __name__ == "__main__":
    ap = argparse.ArgumentParser(description=__doc__)
    ap.add_argument("value", nargs="?", type=float)
    ap.add_argument("from_unit", nargs="?")
    ap.add_argument("to_unit", nargs="?")
    ap.add_argument("--demo", action="store_true")
    args = ap.parse_args()
    if args.demo or args.value is None:
        demo()
    else:
        try:
            result = convert(args.value, args.from_unit, args.to_unit)
            print(f"{args.value} {args.from_unit} = {result:,.6g} {args.to_unit}")
        except ValueError as e:
            print("Error:", e)
