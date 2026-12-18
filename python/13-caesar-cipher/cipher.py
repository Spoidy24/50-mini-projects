#!/usr/bin/env python3
"""Caesar Cipher Tool - encrypt, decrypt and brute-force crack messages."""
import argparse, string

# Rough English letter frequencies (%) for scoring brute-force attempts
FREQ = dict(zip(string.ascii_lowercase,
                [8.2,1.5,2.8,4.3,12.7,2.2,2.0,6.1,7.0,0.15,0.77,4.0,2.4,
                 6.7,7.5,1.9,0.095,6.0,6.3,9.1,2.8,0.98,2.4,0.15,2.0,0.074]))

def shift_text(text: str, shift: int) -> str:
    shift %= 26
    out = []
    for ch in text:
        if ch.isalpha():
            base = ord("A") if ch.isupper() else ord("a")
            out.append(chr((ord(ch) - base + shift) % 26 + base))
        else:
            out.append(ch)
    return "".join(out)

def encrypt(text, shift):
    return shift_text(text, shift)

def decrypt(text, shift):
    return shift_text(text, -shift)

def score(text: str) -> float:
    """Chi-squared distance from English letter frequencies (lower = better)."""
    letters = [c.lower() for c in text if c.isalpha()]
    if not letters:
        return float("inf")
    total = len(letters)
    return sum((letters.count(c) - FREQ[c] / 100 * total) ** 2 / (FREQ[c] / 100 * total)
               for c in string.ascii_lowercase)

def crack(ciphertext: str):
    """Try all 25 shifts, return [(shift, plaintext, score)] best-first."""
    attempts = [(s, decrypt(ciphertext, s), score(decrypt(ciphertext, s))) for s in range(1, 26)]
    return sorted(attempts, key=lambda a: a[2])

def demo():
    message = "Meet me at the library after the Python class tomorrow morning"
    secret = encrypt(message, 7)
    print(f"Plaintext : {message}\nEncrypted (shift 7): {secret}")
    print(f"Decrypted : {decrypt(secret, 7)}")
    print("\nBrute-force cracking (top 3 guesses by frequency analysis):")
    for shift, plain, s in crack(secret)[:3]:
        print(f"  shift {shift:>2} (score {s:6.1f}): {plain}")

if __name__ == "__main__":
    ap = argparse.ArgumentParser(description=__doc__)
    ap.add_argument("text", nargs="?", help="text to process")
    ap.add_argument("--shift", type=int, default=3)
    ap.add_argument("--decrypt", action="store_true")
    ap.add_argument("--crack", action="store_true", help="brute-force all shifts")
    ap.add_argument("--demo", action="store_true")
    args = ap.parse_args()
    if args.demo or not args.text:
        demo()
    elif args.crack:
        for shift, plain, s in crack(args.text)[:5]:
            print(f"shift {shift:>2} (score {s:6.1f}): {plain}")
    elif args.decrypt:
        print(decrypt(args.text, args.shift))
    else:
        print(encrypt(args.text, args.shift))
