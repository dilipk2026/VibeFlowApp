# VibeFlow 1.0 — Notes, Journal & Habits Guide

## 1. Sticky Notes Board

- **Dialog**: `StickyNotesDialog.java` (extends `GlassBottomSheet`).
- **Entity**: `StickyNoteEntity.java` (`id`, `content`, `colorHex`, `createdAt`).
- **Palette Colors**: Yellow (`#FFF59D`), Cyan (`#80DEEA`), Pink (`#F48FB1`), Violet (`#C5CAE9`), Green (`#C8E6C9`).
- **Grid Layout**: Displayed using a 2-column `GridLayoutManager`.

## 2. Personal Journal

- **Dialog**: `JournalDialog.java` (extends `GlassBottomSheet`).
- **Entity**: `JournalEntity.java` (`id`, `title`, `content`, `moodTag`, `createdAt`).
- **Mood Tags**: Focused, Happy, Calm, Productive, Relaxed.

## 3. Daily Habit Tracker

- **Dialog**: `HabitsDialog.java` (extends `GlassBottomSheet`).
- **Entity**: `HabitEntity.java` (`id`, `title`, `streakCount`, `completedDaysMask`, `createdAt`).
- **Heatmap**: Rendered via `HabitHeatmapView.java` custom grid canvas view.
