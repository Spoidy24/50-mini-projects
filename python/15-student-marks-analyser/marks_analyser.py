#!/usr/bin/env python3
"""Student Marks Analyser - grades, ranks, subject stats and topper report."""
import argparse, statistics

SAMPLE = {
    "Aarav":  {"Maths": 88, "Physics": 76, "Chemistry": 82, "CS": 95, "English": 79},
    "Priya":  {"Maths": 94, "Physics": 89, "Chemistry": 91, "CS": 97, "English": 93},
    "Rahul":  {"Maths": 81, "Physics": 74, "Chemistry": 78, "CS": 92, "English": 85},
    "Sneha":  {"Maths": 67, "Physics": 71, "Chemistry": 64, "CS": 80, "English": 88},
    "Vikram": {"Maths": 52, "Physics": 48, "Chemistry": 55, "CS": 63, "English": 59},
    "Ananya": {"Maths": 90, "Physics": 85, "Chemistry": 88, "CS": 90, "English": 91},
}

def grade(pct):
    return "A+" if pct >= 90 else "A" if pct >= 80 else "B" if pct >= 70 else \
           "C" if pct >= 60 else "D" if pct >= 50 else "F"

def analyse(students: dict) -> list:
    rows = []
    for name, marks in students.items():
        total, pct = sum(marks.values()), sum(marks.values()) / (len(marks) * 100) * 100
        rows.append({"name": name, "total": total, "pct": round(pct, 1),
                     "grade": grade(pct), "best": max(marks, key=marks.get),
                     "weakest": min(marks, key=marks.get)})
    rows.sort(key=lambda r: -r["total"])
    for i, row in enumerate(rows, 1):
        row["rank"] = i
    return rows

def subject_stats(students: dict) -> dict:
    subjects = next(iter(students.values())).keys()
    return {s: {"avg": round(statistics.mean(m[s] for m in students.values()), 1),
                "high": max(m[s] for m in students.values()),
                "low": min(m[s] for m in students.values())} for s in subjects}

def report(students=SAMPLE):
    rows = analyse(students)
    print(f"{'Rank':<5}{'Name':<10}{'Total':<8}{'%':<7}{'Grade':<7}{'Best':<12}{'Weakest'}")
    print("-" * 62)
    for r in rows:
        print(f"{r['rank']:<5}{r['name']:<10}{r['total']:<8}{r['pct']:<7}{r['grade']:<7}"
              f"{r['best']:<12}{r['weakest']}")
    print(f"\n🏆 Topper: {rows[0]['name']} with {rows[0]['pct']}%")
    print(f"Class average: {statistics.mean(r['pct'] for r in rows):.1f}%  |  "
          f"Pass rate: {sum(r['pct'] >= 50 for r in rows)}/{len(rows)}")
    print("\nSubject statistics (avg / high / low):")
    for subject, s in subject_stats(students).items():
        print(f"  {subject:<10} {s['avg']:>5} / {s['high']} / {s['low']}")

if __name__ == "__main__":
    ap = argparse.ArgumentParser(description=__doc__)
    ap.add_argument("--demo", action="store_true", help="analyse sample class data")
    args = ap.parse_args()
    report()  # sample data is the demo; edit SAMPLE or import analyse() for your own
