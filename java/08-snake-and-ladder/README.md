# Snake and Ladder

The classic board game for 2-4 players with snakes, ladders and exact-finish rule.

## Features

- 2-4 named players
- All standard snakes and ladders
- Rolling a 6 earns another turn
- Exact roll needed to land on 100
- Seeded demo mode for reproducible runs

## How to Run

```bash
cd 08-snake-and-ladder
javac SnakeAndLadder.java
java SnakeAndLadder          # interactive mode
java SnakeAndLadder --demo   # non-interactive demo with sample data
```

Requires JDK 17 or newer (developed and tested on OpenJDK 21). No external libraries.

## Concepts Used

HashMap lookups, Random dice, arrays, turn management.
