# 02 · Rule-Based Chatbot

"PyBot" — a chatbot built purely on regex pattern-matching rules, the classic ELIZA-style approach.

## Features
- Ordered regex rules with multiple randomised replies
- Remembers your name across the conversation
- Answers date/time questions, tells jokes, gives study tips
- Graceful fallbacks for unmatched input

## Run
```bash
python3 chatbot.py --demo   # scripted conversation
python3 chatbot.py          # chat interactively
```

## Concepts used
Regular expressions (`re`), classes & state, `random.choice`, `datetime`, string formatting.
