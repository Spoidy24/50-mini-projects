#!/usr/bin/env python3
"""ASCII Data Visualiser - bar, column and line charts in the terminal."""
import argparse, json
from pathlib import Path

SAMPLE = {"Mon": 4, "Tue": 6, "Wed": 5, "Thu": 8, "Fri": 7, "Sat": 10, "Sun": 9}

def bar_chart(data: dict, width=40, title="Bar chart"):
    print(title)
    peak = max(data.values()) or 1
    for label, value in data.items():
        print(f"  {label:>6} | {'█' * int(value / peak * width):<{width}} {value}")

def column_chart(data: dict, height=10, title="Column chart"):
    print(title)
    peak = max(data.values()) or 1
    for level in range(height, 0, -1):
        row = "  ".join("██" if v / peak * height >= level else "  " for v in data.values())
        print(f"  {row}")
    print("  " + "  ".join(f"{k[:2]:<2}" for k in data))

def line_chart(values, height=8, title="Line chart"):
    print(title)
    lo, hi = min(values), max(values)
    span = (hi - lo) or 1
    grid = [[" "] * len(values) for _ in range(height)]
    for x, v in enumerate(values):
        y = int((v - lo) / span * (height - 1))
        grid[height - 1 - y][x] = "●"
    for row in grid:
        print("  " + " ".join(row))
    print(f"  min={lo} max={hi} points={len(values)}")

def sparkline(values):
    blocks = "▁▂▃▄▅▆▇█"
    lo, hi = min(values), max(values)
    span = (hi - lo) or 1
    return "".join(blocks[int((v - lo) / span * (len(blocks) - 1))] for v in values)

def demo(data=SAMPLE):
    bar_chart(data, title="Study hours per day (bar)")
    print()
    column_chart(data, title="Study hours per day (columns)")
    print()
    line_chart(list(data.values()), title="Study hours trend (line)")
    print("\nSparkline:", sparkline(list(data.values())))

if __name__ == "__main__":
    ap = argparse.ArgumentParser(description=__doc__)
    ap.add_argument("--demo", action="store_true")
    ap.add_argument("--json", help='JSON file like {"Mon": 4, "Tue": 6}')
    args = ap.parse_args()
    demo(json.loads(Path(args.json).read_text())) if args.json else demo()
