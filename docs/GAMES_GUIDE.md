# VibeFlow 1.0 — Offline Games Center Guide

## 1. Mini-Games Center Overview

The Offline Games Center (`GamesActivity.java`) provides six casual offline games built with native Java and XML. High scores and performance stats are saved using `GameStatsManager.java`.

## 2. Included Games

| Game | Activity Class | Game Logic & Controls |
| :--- | :--- | :--- |
| **Tic-Tac-Toe** | `TicTacToeActivity.java` | 3x3 grid with 2-Player pass-and-play or AI single player. |
| **2048 Puzzle** | `Game2048Activity.java` | 4x4 grid swipe tile merger with target score 2048. |
| **Sudoku** | `SudokuActivity.java` | 9x9 grid number solver with error validation. |
| **Memory Match** | `MemoryMatchActivity.java` | 4x4 card flip pair matching game. |
| **Reaction Test** | `ReactionTestActivity.java` | Millisecond visual change response timer. |
| **15-Puzzle** | `NumberPuzzleActivity.java` | 4x4 sliding tile ordering puzzle. |

All stats are stored locally in `SharedPreferences` (`vibeflow_game_stats`).
