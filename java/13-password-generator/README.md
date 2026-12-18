# Password Generator

Generates strong passwords and passphrases using SecureRandom, with a strength meter.

## Features

- Configurable length (4-64) and character classes
- Guarantees one char from each enabled class, then shuffles
- Memorable passphrase mode (word-word-word-number)
- Strength checker scoring length and variety

## How to Run

```bash
cd 13-password-generator
javac PasswordGenerator.java
java PasswordGenerator          # interactive mode
java PasswordGenerator --demo   # non-interactive demo with sample data
```

Requires JDK 17 or newer (developed and tested on OpenJDK 21). No external libraries.

## Concepts Used

SecureRandom, StringBuilder, Collections.shuffle, character classes.
