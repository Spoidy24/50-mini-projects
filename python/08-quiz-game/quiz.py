#!/usr/bin/env python3
"""Quiz Game - multiple-choice questions with scoring and explanations."""
import argparse, random

QUESTIONS = [
    {"q": "Which keyword defines a function in Python?", "options": ["func", "def", "function", "lambda"], "answer": 1,
     "why": "`def` starts a function definition; `lambda` makes anonymous functions."},
    {"q": "What is the time complexity of binary search?", "options": ["O(n)", "O(n log n)", "O(log n)", "O(1)"], "answer": 2,
     "why": "Each step halves the search space."},
    {"q": "Which data structure uses LIFO order?", "options": ["Queue", "Stack", "Heap", "Graph"], "answer": 1,
     "why": "A stack is Last-In-First-Out, like a pile of plates."},
    {"q": "What does `len([1, [2, 3], 4])` return?", "options": ["4", "3", "2", "Error"], "answer": 1,
     "why": "The inner list counts as one element."},
    {"q": "Which HTTP status code means 'Not Found'?", "options": ["200", "301", "404", "500"], "answer": 2,
     "why": "404 = the requested resource doesn't exist."},
    {"q": "In Java, which keyword prevents a class from being subclassed?", "options": ["static", "final", "abstract", "void"], "answer": 1,
     "why": "`final` classes cannot be extended."},
    {"q": "Which sorting algorithm is O(n log n) on average?", "options": ["Bubble sort", "Insertion sort", "Merge sort", "Selection sort"], "answer": 2,
     "why": "Merge sort divides and conquers in O(n log n)."},
    {"q": "What is 2 ** 10 in Python?", "options": ["20", "512", "1024", "2048"], "answer": 2,
     "why": "`**` is exponentiation: 2^10 = 1024."},
]

def grade(score, total):
    pct = score / total
    return "S - Outstanding!" if pct == 1 else "A - Great" if pct >= .75 else \
           "B - Good" if pct >= .5 else "C - Keep practising"

def run_quiz(answers=None, shuffle=False, seed=None):
    """answers=None -> interactive; pass a list of 0-based choices for demo/testing."""
    questions = list(QUESTIONS)
    if shuffle:
        random.Random(seed).shuffle(questions)
    score = 0
    for i, item in enumerate(questions, 1):
        print(f"\nQ{i}. {item['q']}")
        for j, opt in enumerate(item["options"]):
            print(f"   {chr(65+j)}. {opt}")
        if answers is None:
            raw = input("Your answer (A-D): ").strip().upper()
            choice = ord(raw[0]) - 65 if raw and raw[0] in "ABCD" else -1
        else:
            choice = answers[i - 1]
            print(f"Your answer: {chr(65+choice)}")
        if choice == item["answer"]:
            score += 1; print("✅ Correct!")
        else:
            print(f"❌ Wrong. Correct answer: {chr(65+item['answer'])}")
        print(f"   {item['why']}")
    print(f"\nFinal score: {score}/{len(questions)}  Grade: {grade(score, len(questions))}")
    return score

if __name__ == "__main__":
    ap = argparse.ArgumentParser(description=__doc__)
    ap.add_argument("--demo", action="store_true", help="auto-play with sample answers")
    ap.add_argument("--shuffle", action="store_true")
    args = ap.parse_args()
    if args.demo:
        run_quiz(answers=[1, 2, 1, 0, 2, 1, 2, 2])  # one deliberate mistake (Q4)
    else:
        run_quiz(shuffle=args.shuffle)
