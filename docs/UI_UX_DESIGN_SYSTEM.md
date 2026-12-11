# VibeFlow 1.0 — UI/UX & Design System Guide

## 1. Neo-Glassmorphism Design Language

VibeFlow 1.0 uses a modern **Neo-Glassmorphic Design System** built with XML layouts and custom views:

- **Frosted Translucency**: Sub-surface cards and bottom sheets use subtle background tinting paired with stroke borders (`#35415A`).
- **Rounded Containers**: 16dp corner radiuses across cards, buttons, dialogs, and input fields.
- **Vibrant Accent Gradients**: Primary buttons use a cyan-to-purple gradient (`#00F0FF` to `#7C3AED`).

---

## 2. Reusable UI Components (`com.vibeflow.ui.components`)

| Component Class | Purpose | Key Attributes |
| :--- | :--- | :--- |
| `GlassCard.java` | Frosted container card | `app:cardCornerRadius="16dp"`, `app:strokeColor="#35415A"` |
| `GlassBottomSheet.java` | Standard modal dialog base | Uses `Theme.VibeFlow.BottomSheetDialog` |
| `GradientButton.java` | Action button with gradient fill | Vibrant cyan/purple styling |
| `AnimatedIconView.java` | Pulsing artwork view | Smooth scale pulse animation |
| `EmptyStateView.java` | Reusable empty state holder | Vector graphic, title, and description message |
| `HabitHeatmapView.java` | Habit activity grid | Custom canvas grid rendering habit completion streaks |
| `VisualizerView.java` | Simulated 24-bar equalizer | Gradient-filled animated audio frequency bars |

---

## 3. Typography & Accessibility

- **Font Family**: System Default Sans-Serif / Medium.
- **Headings**: 22sp Bold (`?attr/colorPrimary`).
- **Subheadings / Card Titles**: 16sp Bold (`?android:attr/textColorPrimary`).
- **Body Text**: 14sp Regular (`?android:attr/textColorPrimary`).
- **Secondary / Subtitles**: 12sp Regular (`?android:attr/textColorSecondary`).
- **Accessibility**: All interactive buttons specify `android:contentDescription` for TalkBack compatibility.
