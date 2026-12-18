#!/usr/bin/env python3
"""Hangman - guess the word before the drawing is complete."""
import argparse, random

WORDS = {"python": "Programming language named after a comedy troupe",
         "algorithm": "Step-by-step procedure to solve a problem",
         "database": "Organised collection of structured data",
         "compiler": "Translates source code to machine code",
         "recursion": "A function that calls itself",
         "variable": "Named storage location for a value",
         "internet": "Global network of connected computers",
         "keyboard": "You type on it"}

STAGES = [
    "\n\n\n\n\n___",
    " O\n\n\n\n\n___",
    " O\n |\n |\n\n\n___",
    " O\n/| \n |\n\n\n___",
    " O\n/|\\\n |\n\n\n___",
    " O\n/|\\\n |\n/ \n\n___",
    " O\n/|\\\n |\n/ \\\n\n___",
]

class Hangman:
    def __init__(self, word, max_wrong=6):
        self.word, self.max_wrong = word.lower(), max_wrong
        self.guessed, self.wrong = set(), 0

    @property
    def display(self):
        return " ".join(c if c in self.guessed else "_" for c in self.word)

    @property
    def won(self):
        return all(c in self.guessed for c in self.word)

    @property
    def lost(self):
        return self.wrong >= self.max_wrong

    def guess(self, letter):
        letter = letter.lower()
        if len(letter) != 1 or not letter.isalpha():
            return "Enter a single letter."
        if letter in self.guessed:
            return f"You already guessed '{letter}'."
        self.guessed.add(letter)
        if letter in self.word:
            return f"✅ '{letter}' is in the word!"
        self.wrong += 1
        return f"❌ No '{letter}'. {self.max_wrong - self.wrong} wrong guesses left."

def play(word=None, guesses=None):
    word = word or random.choice(list(WORDS))
    game = Hangman(word)
    print(f"Hint: {WORDS.get(word, 'no hint')}")
    stream = iter(guesses) if guesses is not None else None
    while not game.won and not game.lost:
        print(f"\n{STAGES[game.wrong]}\nWord: {game.display}   Guessed: {''.join(sorted(game.guessed)) or '-'}")
        letter = next(stream) if stream else input("Guess a letter: ")
        if stream:
            print(f"Guess: {letter}")
        print(game.guess(letter))
    print(f"\n{STAGES[game.wrong]}\nWord: {game.display}")
    print("🎉 You won!" if game.won else f"💀 Game over! The word was '{word}'.")
    return game.won

if __name__ == "__main__":
    ap = argparse.ArgumentParser(description=__doc__)
    ap.add_argument("--demo", action="store_true", help="auto-play a scripted game")
    args = ap.parse_args()
    if args.demo:
        play("python", guesses=list("aeiopythn"))  # some misses, then solves it
    else:
        play()
