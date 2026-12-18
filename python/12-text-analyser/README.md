# 12 · Text Analyser

Word-frequency and writing statistics for any text: counts, vocabulary richness, longest word, readability estimate, and a top-words chart.

## Features
- Stopword filtering so "the/and/is" don't dominate the chart
- Works on a file, a `--text` string, or the built-in sample

## Run
```bash
python3 text_analyser.py --demo
python3 text_analyser.py essay.txt
python3 text_analyser.py --text "to be or not to be"
```

## Concepts used
`collections.Counter`, regex tokenisation, sets for stopwords, descriptive statistics.
