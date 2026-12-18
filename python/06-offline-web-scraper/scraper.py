#!/usr/bin/env python3
"""Offline Web Scraper - parses HTML with html.parser.

Offline-safe by design: it scrapes a bundled sample page (or any local
HTML file you pass). The parsing logic is exactly what you'd use on HTML
fetched from the web, but no network access is required or attempted.
"""
import argparse, json, re
from html.parser import HTMLParser
from pathlib import Path

SAMPLE = Path(__file__).with_name("sample.html")

class PageScraper(HTMLParser):
    def __init__(self):
        super().__init__()
        self.title, self.headings, self.links, self.paragraphs = "", [], [], []
        self._tag, self._href = None, None

    def handle_starttag(self, tag, attrs):
        self._tag = tag
        if tag == "a":
            self._href = dict(attrs).get("href", "")

    def handle_endtag(self, tag):
        self._tag = None

    def handle_data(self, data):
        text = re.sub(r"\s+", " ", data).strip()
        if not text:
            return
        if self._tag == "title":
            self.title = text
        elif self._tag in ("h1", "h2", "h3"):
            self.headings.append((self._tag, text))
        elif self._tag == "a":
            self.links.append({"text": text, "href": self._href})
        elif self._tag == "p":
            self.paragraphs.append(text)

def scrape(html: str) -> dict:
    parser = PageScraper()
    parser.feed(html)
    words = sum(len(p.split()) for p in parser.paragraphs)
    return {"title": parser.title, "headings": parser.headings,
            "links": parser.links, "paragraphs": parser.paragraphs,
            "paragraph_word_count": words}

def report(result: dict):
    print(f"Title: {result['title']}")
    print("\nHeadings:")
    for tag, text in result["headings"]:
        print(f"  {'  ' if tag != 'h1' else ''}<{tag}> {text}")
    print("\nLinks:")
    for link in result["links"]:
        print(f"  {link['text']} -> {link['href']}")
    print(f"\n{len(result['paragraphs'])} paragraphs, {result['paragraph_word_count']} words")
    for p in result["paragraphs"]:
        print(f"  • {p[:100]}{'...' if len(p) > 100 else ''}")

if __name__ == "__main__":
    ap = argparse.ArgumentParser(description=__doc__)
    ap.add_argument("html", nargs="?", default=str(SAMPLE), help="local HTML file to scrape")
    ap.add_argument("--demo", action="store_true", help="scrape the bundled sample page")
    ap.add_argument("--json", action="store_true", help="output raw JSON instead")
    args = ap.parse_args()
    result = scrape(Path(SAMPLE if args.demo else args.html).read_text(encoding="utf-8"))
    print(json.dumps(result, indent=2)) if args.json else report(result)
