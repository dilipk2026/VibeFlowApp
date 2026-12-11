# VibeFlow 1.0 — Six Offline Mini-Games Guide

## 1. Overview
The **VibeFlow 1.0 Offline Games Center** provides 6 playable offline mini-games built natively in Java 17 with Neo-Glass 3D UI, high score persistence (`GameStatsManager.java`), and zero internet dependencies.

---

## 2. Included Games & Algorithms

1. **Tic-Tac-Toe (`TicTacToeActivity.java`)**:
   - Modes: PvP and Player vs Computer (Easy, Medium, Hard).
   - **Hard AI Minimax Strategy**: Evaluates future board states recursively using the optimal **Minimax algorithm** to make unbeatable computer moves.

2. **2048 Number Puzzle (`Game2048Activity.java`)**:
   - 4x4 tile grid with direction controls.
   - Merging logic, score tracking, high score persistence, and undo move.

3. **Classic Sudoku (`SudokuActivity.java`)**:
   - 9x9 grid with number pad input (1–9).
   - Validation checks for rows, columns, and 3x3 blocks, mistake counter (0/3), and completion detection.

4. **Memory Match (`MemoryMatchActivity.java`)**:
   - 4x4 grid featuring 8 pairs of icons (🎵, 🚀, ⚡, 💎, 🔥, 🎧, 🌟, 🎨).
   - Click-lock protection preventing >2 cards opened simultaneously, shuffle algorithm, move counter.

5. **Reaction Speed Test (`ReactionTestActivity.java`)**:
   - Monotonic clock timing via `SystemClock.elapsedRealtime()`.
   - Randomized delay (1.5s–4.0s) before green signal.
   - Early click / false start detection and best reaction time persistence.

6. **15-Puzzle Sliding Tiles (`NumberPuzzleActivity.java`)**:
   - 4x4 grid with 15 numbered tiles and 1 empty space.
   - Solvable shuffle algorithm verifying **inversion parity** so every generated puzzle is guaranteed to have a valid solution.
