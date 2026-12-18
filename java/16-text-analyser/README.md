# Text Analyser

Analyses any text: counts, reading time, top words and a readability score.

## Features

- Character/word/sentence counts
- Average word and sentence length
- Top-8 word frequencies (stopwords removed) with bar chart
- Reading-time estimate and readability score
- Built-in sample text if you just press Enter

## How to Run

```bash
cd 16-text-analyser
javac TextAnalyser.java
java TextAnalyser          # interactive mode
java TextAnalyser --demo   # non-interactive demo with sample data
```

Requires JDK 17 or newer (developed and tested on OpenJDK 21). No external libraries.

## Concepts Used

HashMap frequency counting, regex cleanup, sorting map entries.
