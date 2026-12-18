# 13 · Caesar Cipher Tool

Encrypt and decrypt with the classic Caesar shift — and crack unknown messages with frequency analysis.

## Features
- Preserves case, spaces and punctuation
- `--crack` tries all 25 shifts and ranks them by chi-squared distance from English letter frequencies

## Run
```bash
python3 cipher.py --demo
python3 cipher.py "Hello World" --shift 5
python3 cipher.py "Mjqqt Btwqi" --shift 5 --decrypt
python3 cipher.py "Tlla tl ha aol s piyhyf" --crack
```

## Concepts used
Modular arithmetic, character codes (`ord`/`chr`), frequency analysis, sorting by score.
