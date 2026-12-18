# 06 · Offline Web Scraper

Extracts the title, headings, links and paragraphs from an HTML page using only the standard library.

## Features
- Bundled `sample.html` (a mock college news page) — **no network needed**
- Works on any local HTML file; the same parser would handle fetched web pages
- Human-readable report or raw `--json` output

## Run
```bash
python3 scraper.py --demo
python3 scraper.py --demo --json
python3 scraper.py some_page.html
```

## Concepts used
`html.parser.HTMLParser` subclassing, event-driven parsing, regex whitespace cleanup, JSON output.
