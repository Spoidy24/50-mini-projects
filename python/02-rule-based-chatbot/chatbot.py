#!/usr/bin/env python3
"""Rule-based chatbot - pattern matching with regex, no ML libraries."""
import argparse, random, re
from datetime import datetime

RULES = [
    (r"\b(hi|hello|hey|namaste)\b", ["Hello! How can I help?", "Hey there! What's up?"]),
    (r"your name", ["I'm PyBot, a rule-based chatbot written in pure Python."]),
    (r"how are you", ["Running at 100% CPU and feeling great!", "All systems nominal. You?"]),
    (r"\b(time|date|day)\b", ["TIME"]),  # special-cased below
    (r"my name is (\w+)", ["Nice to meet you, {0}! I'll remember that."]),
    (r"what is my name", ["MEMORY"]),
    (r"(joke|funny)", ["Why do programmers prefer dark mode? Because light attracts bugs.",
                        "There are only 10 types of people: those who understand binary and those who don't."]),
    (r"(python|programming|coding)", ["Python is great for beginners and pros alike. Try `import this`!"]),
    (r"(college|exam|study)", ["Tip: revise in short focused sessions and sleep well before exams."]),
    (r"(thank|thanks)", ["You're welcome!", "Anytime!"]),
    (r"\b(bye|exit|quit)\b", ["Goodbye! Keep coding."]),
    (r"(help|what can you do)", ["Ask me the time, tell me your name, ask for a joke or a study tip."]),
]
FALLBACKS = ["Interesting... tell me more.", "I don't have a rule for that yet. Try 'help'.",
             "Hmm, could you rephrase that?"]

class ChatBot:
    def __init__(self):
        self.memory = {}
        self.rules = [(re.compile(p, re.I), r) for p, r in RULES]

    def respond(self, text: str) -> str:
        for pattern, replies in self.rules:
            m = pattern.search(text)
            if not m:
                continue
            reply = random.choice(replies)
            if reply == "TIME":
                return datetime.now().strftime("It's %A, %d %B %Y, %I:%M %p.")
            if reply == "MEMORY":
                name = self.memory.get("name")
                return f"You're {name}, of course!" if name else "You haven't told me yet."
            if m.groups():
                self.memory["name"] = m.group(1).title()
                return reply.format(self.memory["name"])
            return reply
        return random.choice(FALLBACKS)

def demo():
    bot = ChatBot()
    script = ["Hello!", "My name is Rahul", "What is my name?", "What time is it?",
              "Tell me a joke", "Any study tips for exams?", "blargh xyz", "Thanks, bye!"]
    for line in script:
        print(f"You : {line}\nBot : {bot.respond(line)}")

def interactive():
    bot = ChatBot()
    print("PyBot ready. Type 'bye' to quit.")
    while True:
        text = input("You: ").strip()
        if not text:
            continue
        print("Bot:", bot.respond(text))
        if re.search(r"\b(bye|exit|quit)\b", text, re.I):
            break

if __name__ == "__main__":
    ap = argparse.ArgumentParser(description=__doc__)
    ap.add_argument("--demo", action="store_true")
    args = ap.parse_args()
    demo() if args.demo else interactive()
