# 04 · Batch File Renamer

Renames every file in a folder to clean, URL-friendly names — **dry-run by default**, so it can never surprise you.

## Features
- Slugifies names (`My Photo (1).JPG` → `my-photo-1.jpg`)
- Optional prefix and `001`-style numbering
- Collision detection (never overwrites an existing file)
- `--apply` required before anything on disk changes

## Run
```bash
python3 file_renamer.py --demo                       # safe demo in a temp folder
python3 file_renamer.py ~/Downloads --prefix rahul   # preview (dry-run)
python3 file_renamer.py ~/Downloads --prefix rahul --number --apply
```

## Concepts used
`pathlib`, regex slugification, `argparse` flags, planning vs. applying changes, `tempfile`.
