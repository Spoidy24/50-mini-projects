# 16 · Markdown-to-HTML Converter

Converts Markdown to clean HTML — the same idea behind GitHub README rendering, built with regex and a small state machine.

## Features
- Headings (`#`–`######`), **bold**, *italic*, `code`, links, blockquotes, horizontal rules
- Bulleted and numbered lists with correct open/close tag handling
- HTML-escapes input first, so raw `<script>` in the source can't inject markup
- `-o` writes a complete HTML page

## Run
```bash
python3 md_to_html.py --demo
python3 md_to_html.py notes.md
python3 md_to_html.py notes.md -o notes.html
```

## Concepts used
Regex substitution, state machines (list tracking), `html.escape`, line-by-line parsing.
