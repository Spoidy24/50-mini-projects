#!/usr/bin/env python3
"""Batch File Renamer - SAFE by default: dry-run unless --apply is given."""
import argparse, re
from pathlib import Path

def slugify(name: str) -> str:
    stem = re.sub(r"[^a-z0-9]+", "-", name.lower()).strip("-")
    return stem or "file"

def plan_renames(folder: Path, prefix: str = "", slug: bool = True, number: bool = False):
    """Return list of (old_path, new_path) without touching the filesystem."""
    files = sorted(p for p in folder.iterdir() if p.is_file())
    plan, taken = [], set()
    for i, path in enumerate(files, 1):
        stem = slugify(path.stem) if slug else path.stem
        parts = [p for p in [prefix, f"{i:03d}" if number else "", stem] if p]
        new_name = "-".join(parts) + path.suffix.lower()
        candidate, n = new_name, 2
        while candidate in taken or (folder / candidate).exists() and candidate != path.name:
            candidate = f"{Path(new_name).stem}-{n}{path.suffix.lower()}"; n += 1
        taken.add(candidate)
        if candidate != path.name:
            plan.append((path, folder / candidate))
    return plan

def apply_plan(plan):
    for old, new in plan:
        old.rename(new)
        print(f"  {old.name}  ->  {new.name}")
    print(f"Renamed {len(plan)} file(s).")

def demo():
    import tempfile
    with tempfile.TemporaryDirectory() as tmp:
        folder = Path(tmp)
        for name in ["My Photo (1).JPG", "notes FINAL.txt", "My Photo (1).png", "report.pdf"]:
            (folder / name).write_text("demo")
        print("Dry-run plan (nothing changed):")
        for old, new in plan_renames(folder, prefix="rahul", number=True):
            print(f"  {old.name}  ->  {new.name}")
        print("Files still named:", sorted(p.name for p in folder.iterdir()))

if __name__ == "__main__":
    ap = argparse.ArgumentParser(description=__doc__)
    ap.add_argument("folder", nargs="?", help="folder to rename files in")
    ap.add_argument("--prefix", default="", help="prefix for every file")
    ap.add_argument("--number", action="store_true", help="add 001, 002, ... numbering")
    ap.add_argument("--apply", action="store_true", help="actually rename (default: dry-run)")
    ap.add_argument("--demo", action="store_true", help="demo in a temp folder")
    args = ap.parse_args()
    if args.demo or not args.folder:
        demo()
    else:
        plan = plan_renames(Path(args.folder), args.prefix, number=args.number)
        if not plan:
            print("Nothing to rename.")
        elif args.apply:
            apply_plan(plan)
        else:
            print("DRY RUN - re-run with --apply to rename:")
            for old, new in plan:
                print(f"  {old.name}  ->  {new.name}")
