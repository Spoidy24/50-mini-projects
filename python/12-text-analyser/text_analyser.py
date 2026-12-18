#!/usr/bin/env python3
"""Text Analyser - word frequency, readability and writing statistics."""
import argparse, re
from collections import Counter
from pathlib import Path

SAMPLE = """Python is a programming language that lets you work quickly and
integrate systems more effectively. Python is powerful and fast, plays well
with others, runs everywhere, and is friendly and easy to learn. Students
love Python because Python code reads almost like English, so beginners can
focus on solving problems instead of fighting syntax."""

STOPWORDS = set("a an the and or but if of at by for with to in on is are was were be been it its this that as from".split())

def analyse(text: str) -> dict:
    words = re.findall(r"[a-z']+", text.lower())
    sentences = [s for s in re.split(r"[.!?]+", text) if s.strip()]
    freq = Counter(words)
    meaningful = Counter(w for w in words if w not in STOPWORDS)
    longest = max(words, key=len) if words else ""
    avg_sentence = len(words) / len(sentences) if sentences else 0
    # Flesch-style rough estimate based on sentence length alone
    readability = ("very easy" if avg_sentence < 10 else "easy" if avg_sentence < 15
                   else "fairly difficult" if avg_sentence < 20 else "difficult")
    return {"characters": len(text), "words": len(words), "unique_words": len(freq),
            "sentences": len(sentences), "avg_words_per_sentence": round(avg_sentence, 1),
            "longest_word": longest, "readability": readability,
            "top_words": meaningful.most_common(10),
            "vocabulary_richness": round(len(freq) / len(words), 3) if words else 0}

def report(stats: dict):
    for key in ("characters", "words", "unique_words", "sentences",
                "avg_words_per_sentence", "longest_word", "vocabulary_richness", "readability"):
        print(f"{key.replace('_', ' ').title():<26} {stats[key]}")
    print("\nTop words (stopwords removed):")
    peak = stats["top_words"][0][1] if stats["top_words"] else 1
    for word, count in stats["top_words"]:
        print(f"  {word:<14} {count:>3}  {'█' * int(count / peak * 25)}")

if __name__ == "__main__":
    ap = argparse.ArgumentParser(description=__doc__)
    ap.add_argument("file", nargs="?", help="text file to analyse")
    ap.add_argument("--demo", action="store_true", help="analyse built-in sample text")
    ap.add_argument("--text", help="analyse this string directly")
    args = ap.parse_args()
    text = args.text or (Path(args.file).read_text(encoding="utf-8") if args.file else SAMPLE)
    report(analyse(text))
