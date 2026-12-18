# Tic-Tac-Toe

Play tic-tac-toe two-player or against an unbeatable minimax AI.

## Features

- 2-player mode on one terminal
- Vs-AI mode: minimax with full game-tree search (never loses)
- Win/draw detection across all 8 lines
- Cells numbered 1-9 for easy input

## How to Run

```bash
cd 07-tic-tac-toe
javac TicTacToe.java
java TicTacToe          # interactive mode
java TicTacToe --demo   # non-interactive demo with sample data
```

Requires JDK 17 or newer (developed and tested on OpenJDK 21). No external libraries.

## Concepts Used

2D logic on a 1D board, recursion (minimax), game-tree search.
