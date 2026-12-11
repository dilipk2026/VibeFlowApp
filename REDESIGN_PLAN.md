# VibeFlow 2.0 - Complete Redesign & Architecture Plan

## 1. Design System & Brand Identity
- **Design Language:** Neo-Glass aesthetics, rounded Material 3 cards (`16dp` - `24dp`), smooth gradient fills, dark deep-space background (`#090D16`), Electric Cyan (`#00F0FF`), Royal Violet (`#7C3AED`), and Neon Magenta (`#EC4899`).
- **Brand Assets:** Symmetrical 5-bar VibeFlow equalizer logo enclosed in a frosted glassmorphic rounded square with vinyl groove & checkmark accents.

## 2. Navigation & Layout Architecture
- **Primary Bottom Navigation Bar:**
  1. `Home` (Dashboard Overview, Focus Stats, Task Summary, Mini-Player)
  2. `Tasks` (Advanced Todo Manager, Filter Chips, Search, Swipe UNDO)
  3. `Music` (3D Rotating Stage, Visualizer, MediaStore & SAF Scanner)
  4. `Focus` (Pomodoro Timer & Productivity Analytics)
  5. `More` (Expanded Hub: Alarms, Habits, Journal, Sticky Notes, VibeDraw, Backup, Settings)

## 3. Persistent Data & Multi-Threading Architecture
- **Room Database (v3):** `TaskEntity`, `StickyNoteEntity`, `HabitEntity`, `JournalEntity`.
- **Background Execution:** `ExecutorService` for async database and SAF operations, `LiveData` for reactive UI observations.
