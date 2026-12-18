#!/usr/bin/env python3
"""Expense Analyser - summarise a CSV of expenses by category and month."""
import argparse, csv, statistics
from collections import defaultdict
from pathlib import Path

SAMPLE = Path(__file__).with_name("sample_expenses.csv")

def load_expenses(path):
    with open(path, newline="", encoding="utf-8") as f:
        rows = list(csv.DictReader(f))
    return [{"date": r["date"], "category": r["category"],
             "description": r["description"], "amount": float(r["amount"])} for r in rows]

def summarise(expenses):
    by_cat, by_month = defaultdict(float), defaultdict(float)
    for e in expenses:
        by_cat[e["category"]] += e["amount"]
        by_month[e["date"][:7]] += e["amount"]
    return by_cat, by_month

def bar(value, maximum, width=30):
    return "█" * int(value / maximum * width) if maximum else ""

def report(expenses):
    total = sum(e["amount"] for e in expenses)
    by_cat, by_month = summarise(expenses)
    print(f"{len(expenses)} expenses | total ₹{total:,.2f} | "
          f"average ₹{statistics.mean(e['amount'] for e in expenses):,.2f} | "
          f"biggest ₹{max(e['amount'] for e in expenses):,.2f}")
    print("\nBy category:")
    for cat, amt in sorted(by_cat.items(), key=lambda kv: -kv[1]):
        print(f"  {cat:<14} ₹{amt:>9,.2f}  {amt/total:5.1%}  {bar(amt, max(by_cat.values()))}")
    print("\nBy month:")
    for month in sorted(by_month):
        print(f"  {month}         ₹{by_month[month]:>9,.2f}  {bar(by_month[month], max(by_month.values()))}")
    top = max(expenses, key=lambda e: e["amount"])
    print(f"\nBiggest single expense: {top['description']} (₹{top['amount']:,.2f} on {top['date']})")

if __name__ == "__main__":
    ap = argparse.ArgumentParser(description=__doc__)
    ap.add_argument("csv", nargs="?", default=str(SAMPLE), help="CSV with date,category,description,amount")
    ap.add_argument("--demo", action="store_true", help="analyse the bundled sample CSV")
    args = ap.parse_args()
    report(load_expenses(SAMPLE if args.demo else args.csv))
