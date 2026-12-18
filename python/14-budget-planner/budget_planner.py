#!/usr/bin/env python3
"""Budget Planner - 50/30/20 rule check, savings goal and what-if analysis."""
import argparse

def plan(income: float, spending: dict, savings_goal: float = 0, months: int = 12) -> dict:
    total_spent = sum(spending.values())
    leftover = income - total_spent
    needs = sum(v for k, v in spending.items() if k.lower() in
                ("rent", "hostel", "food", "groceries", "transport", "utilities", "fees"))
    wants = total_spent - needs
    return {
        "income": income, "total_spent": total_spent, "leftover": leftover,
        "needs_pct": needs / income * 100 if income else 0,
        "wants_pct": wants / income * 100 if income else 0,
        "savings_pct": leftover / income * 100 if income else 0,
        "months_to_goal": (savings_goal / leftover) if leftover > 0 and savings_goal else None,
        "projected_savings": leftover * months,
    }

def verdict(p: dict) -> list:
    notes = []
    notes.append("✅ Needs within 50% target" if p["needs_pct"] <= 50
                 else f"⚠ Needs are {p['needs_pct']:.0f}% of income (target ≤ 50%)")
    notes.append("✅ Wants within 30% target" if p["wants_pct"] <= 30
                 else f"⚠ Wants are {p['wants_pct']:.0f}% of income (target ≤ 30%)")
    notes.append("✅ Saving at least 20%" if p["savings_pct"] >= 20
                 else f"⚠ Saving only {p['savings_pct']:.0f}% (target ≥ 20%)")
    if p["leftover"] < 0:
        notes.append("🚨 You are spending more than your income!")
    return notes

def report(income, spending, goal=0, months=12):
    p = plan(income, spending, goal, months)
    print(f"Monthly income: ₹{income:,.0f}")
    for name, amount in sorted(spending.items(), key=lambda kv: -kv[1]):
        print(f"  {name:<16} ₹{amount:>9,.0f}  {amount/income:5.1%}")
    print(f"  {'TOTAL SPENT':<16} ₹{p['total_spent']:>9,.0f}")
    print(f"  {'LEFTOVER':<16} ₹{p['leftover']:>9,.0f}  ({p['savings_pct']:.1f}% saved)")
    print("\n50/30/20 rule check (needs/wants/savings):")
    print(f"  Yours: {p['needs_pct']:.0f}% / {p['wants_pct']:.0f}% / {p['savings_pct']:.0f}%")
    for note in verdict(p):
        print(" ", note)
    print(f"\nProjected savings in {months} months: ₹{p['projected_savings']:,.0f}")
    if goal and p["months_to_goal"]:
        print(f"Goal ₹{goal:,.0f} reached in ~{p['months_to_goal']:.1f} months")

def demo():
    print("=== Student monthly budget demo ===\n")
    report(income=12000,
           spending={"Hostel": 3500, "Food": 3000, "Transport": 600,
                     "Utilities": 300, "Entertainment": 1200, "Shopping": 900},
           goal=30000, months=12)

if __name__ == "__main__":
    ap = argparse.ArgumentParser(description=__doc__)
    ap.add_argument("--demo", action="store_true")
    ap.add_argument("--income", type=float, help="monthly income in ₹")
    ap.add_argument("--spend", action="append", default=[],
                    help="category=amount, repeatable, e.g. --spend Food=3000")
    ap.add_argument("--goal", type=float, default=0)
    args = ap.parse_args()
    if args.demo or not args.income:
        demo()
    else:
        spending = dict(item.split("=", 1) for item in args.spend)
        report(args.income, {k: float(v) for k, v in spending.items()}, args.goal)
