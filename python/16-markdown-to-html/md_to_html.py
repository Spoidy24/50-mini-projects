#!/usr/bin/env python3
"""Markdown-to-HTML Converter - headings, emphasis, lists, links, code."""
import argparse, html, re
from pathlib import Path

SAMPLE = """# My Python Journey

Learning **Python** in 3rd semester CSE is *fun* and useful.
Check my [GitHub profile](https://github.com/Spoidy24) for projects.

## Things I have built

- Password manager CLI
- Rule-based chatbot
- Expense analyser

## Code example

Run `python3 main.py --demo` to try any project.

> Consistency beats intensity.

1. Learn the basics
2. Build projects
3. Share on GitHub
"""

def inline(text: str) -> str:
    text = html.escape(text)
    text = re.sub(r"`([^`]+)`", r"<code>\1</code>", text)
    text = re.sub(r"\*\*([^*]+)\*\*", r"<strong>\1</strong>", text)
    text = re.sub(r"\*([^*]+)\*", r"<em>\1</em>", text)
    text = re.sub(r"\[([^\]]+)\]\(([^)]+)\)", r'<a href="\2">\1</a>', text)
    return text

def convert(markdown: str) -> str:
    out, in_ul, in_ol = [], False, False
    def close_lists():
        nonlocal in_ul, in_ol
        if in_ul: out.append("</ul>"); in_ul = False
        if in_ol: out.append("</ol>"); in_ol = False
    for raw in markdown.splitlines():
        line = raw.rstrip()
        heading = re.match(r"(#{1,6})\s+(.*)", line)
        bullet = re.match(r"[-*]\s+(.*)", line)
        numbered = re.match(r"\d+\.\s+(.*)", line)
        if heading:
            close_lists()
            level = len(heading.group(1))
            out.append(f"<h{level}>{inline(heading.group(2))}</h{level}>")
        elif bullet:
            if in_ol: out.append("</ol>"); in_ol = False
            if not in_ul: out.append("<ul>"); in_ul = True
            out.append(f"  <li>{inline(bullet.group(1))}</li>")
        elif numbered:
            if in_ul: out.append("</ul>"); in_ul = False
            if not in_ol: out.append("<ol>"); in_ol = True
            out.append(f"  <li>{inline(numbered.group(1))}</li>")
        elif line.startswith("> "):
            close_lists(); out.append(f"<blockquote>{inline(line[2:])}</blockquote>")
        elif line.strip() in ("---", "***"):
            close_lists(); out.append("<hr>")
        elif line.strip():
            close_lists(); out.append(f"<p>{inline(line)}</p>")
        else:
            close_lists()
    close_lists()
    return "\n".join(out)

def full_page(markdown: str, title="Converted document") -> str:
    return (f"<!DOCTYPE html>\n<html lang=\"en\">\n<head>\n<meta charset=\"utf-8\">\n"
            f"<title>{html.escape(title)}</title>\n</head>\n<body>\n"
            f"{convert(markdown)}\n</body>\n</html>\n")

if __name__ == "__main__":
    ap = argparse.ArgumentParser(description=__doc__)
    ap.add_argument("file", nargs="?", help="markdown file to convert")
    ap.add_argument("-o", "--output", help="write full HTML page to this file")
    ap.add_argument("--demo", action="store_true", help="convert built-in sample")
    args = ap.parse_args()
    md = Path(args.file).read_text(encoding="utf-8") if args.file else SAMPLE
    if args.output:
        Path(args.output).write_text(full_page(md), encoding="utf-8")
        print(f"Wrote {args.output}")
    else:
        print(convert(md))
