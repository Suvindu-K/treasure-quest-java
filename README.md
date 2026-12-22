# Treasure Quest

A small text-based Java game created as a beginner programming portfolio project.

## About the game

Explore a 5x5 map, collect all three treasures, avoid traps, and reach the exit to win.

## Features

- Keyboard controls (W, A, S, D)
- A map represented by a two-dimensional character array
- Treasure collection and score tracking
- Traps and a limited number of lives
- Separate `Game`, `Player`, and `Main` classes

## Requirements

- Java JDK 8 or newer
- A terminal or command prompt

## How to run

1. Open a terminal in the project folder.
2. Compile the source files:

   ```bash
   javac -d out src/*.java
   ```

3. Start the game:

   ```bash
   java -cp out Main
   ```

## Controls

| Key | Action |
|---|---|
| W | Move up |
| A | Move left |
| S | Move down |
| D | Move right |
| Q | Quit |

## Map symbols

- `P` — Player
- `T` — Treasure
- `#` — Trap
- `E` — Exit
- `.` — Empty space

## What I practised

This project helped me practise Java classes and objects, encapsulation, methods, loops, conditional statements, arrays, user input, and basic game-state management.

## Possible future improvements

- Add randomly generated maps
- Add different levels and difficulty settings
- Add a high-score system
- Create a graphical user interface

---

Created as a learning project for my software development portfolio.
