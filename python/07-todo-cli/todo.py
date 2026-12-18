#!/usr/bin/env python3
"""To-Do CLI - tasks with priorities and due dates, stored in JSON."""
import argparse, json
from datetime import date
from pathlib import Path

STORE = Path(__file__).with_name("tasks.json")

class TodoList:
    def __init__(self, path=STORE):
        self.path = Path(path)
        self.tasks = json.loads(self.path.read_text()) if self.path.exists() else []

    def save(self):
        self.path.write_text(json.dumps(self.tasks, indent=2))

    def add(self, title, priority="medium", due=""):
        task = {"id": max((t["id"] for t in self.tasks), default=0) + 1,
                "title": title, "priority": priority, "due": due, "done": False}
        self.tasks.append(task); self.save(); return task

    def complete(self, task_id):
        for t in self.tasks:
            if t["id"] == task_id:
                t["done"] = True; self.save(); return t
        raise KeyError(f"No task #{task_id}")

    def remove(self, task_id):
        before = len(self.tasks)
        self.tasks = [t for t in self.tasks if t["id"] != task_id]
        if len(self.tasks) == before:
            raise KeyError(f"No task #{task_id}")
        self.save()

    def show(self):
        if not self.tasks:
            print("No tasks. Enjoy the free time!"); return
        order = {"high": 0, "medium": 1, "low": 2}
        for t in sorted(self.tasks, key=lambda t: (t["done"], order[t["priority"]], t["due"] or "9999")):
            mark = "x" if t["done"] else " "
            overdue = "  ⚠ OVERDUE" if t["due"] and not t["done"] and t["due"] < date.today().isoformat() else ""
            print(f"[{mark}] #{t['id']} ({t['priority']:<6}) {t['title']}"
                  f"{'  due ' + t['due'] if t['due'] else ''}{overdue}")
        done = sum(t["done"] for t in self.tasks)
        print(f"\n{done}/{len(self.tasks)} done")

def demo():
    import tempfile
    with tempfile.TemporaryDirectory() as tmp:
        todo = TodoList(Path(tmp) / "tasks.json")
        todo.add("Revise Java matrices", "high", "2026-12-20")
        todo.add("Push Python projects to GitHub", "medium", "2026-12-19")
        todo.add("Buy hostel snacks", "low")
        todo.complete(2)
        todo.show()

if __name__ == "__main__":
    ap = argparse.ArgumentParser(description=__doc__)
    sub = ap.add_subparsers(dest="cmd")
    p = sub.add_parser("add"); p.add_argument("title")
    p.add_argument("--priority", choices=["low", "medium", "high"], default="medium")
    p.add_argument("--due", default="", help="YYYY-MM-DD")
    sub.add_parser("list")
    p = sub.add_parser("done"); p.add_argument("id", type=int)
    p = sub.add_parser("remove"); p.add_argument("id", type=int)
    ap.add_argument("--demo", action="store_true")
    args = ap.parse_args()
    if args.demo or not args.cmd:
        demo()
    else:
        todo = TodoList()
        if args.cmd == "add":
            print("Added:", todo.add(args.title, args.priority, args.due)["title"])
        elif args.cmd == "list":
            todo.show()
        elif args.cmd == "done":
            print("Completed:", todo.complete(args.id)["title"])
        elif args.cmd == "remove":
            todo.remove(args.id); print(f"Removed #{args.id}")
