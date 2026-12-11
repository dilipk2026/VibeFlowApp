# VibeFlow 2.0 — Complete Theme Engine Guide

## 1. Overview
The **VibeFlow 2.0 Theme Engine** provides a production-grade, centralized, and persistent theme management architecture supporting **12 handcrafted Neo-Glass theme presets**, live color swatch previews, category filtering, search, live preview dialogs, instant activity recreation, status/navigation bar formatting, and automatic widget refreshes.

---

## 2. Supported 12 Themes

| # | Theme ID | Display Name | Category | Primary | Accent | Surface |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| 1 | `midnight_purple` | **Midnight Glass** (Default) | Dark | `#A78BFA` | `#EC4899` | `#1A162B` |
| 2 | `aurora` | **Aurora Mint** | Dark | `#34D399` | `#00F0FF` | `#0A2826` |
| 3 | `ocean_blue` | **Ocean Breeze** | Dark | `#38BDF8` | `#00E5FF` | `#0F243A` |
| 4 | `sunset_glow` | **Sunset Glow** | Dark | `#FB923C` | `#FACC15` | `#2A180E` |
| 5 | `cyber_neon` | **Cyberpunk** | Dark | `#00F0FF` | `#FF007F` | `#0D1D33` |
| 6 | `emerald_forest` | **Emerald Forest** | Dark | `#34D399` | `#6EE7B7` | `#0A291E` |
| 7 | `rose_gold` | **Rose Gold** | Dark | `#FB7185` | `#FDA4AF` | `#2B131C` |
| 8 | `classic_light` | **Minimal Light** | Light | `#6750A4` | `#625B71` | `#FFFFFF` |
| 9 | `amoled` | **Pure AMOLED** | AMOLED | `#00F0FF` | `#EC4899` | `#121212` |
| 10 | `lavender` | **Lavender Dream** | Dark | `#C084FC` | `#E879F9` | `#1F1133` |
| 11 | `solar` | **Solar Gold** | Dark | `#FACC15` | `#F59E0B` | `#2D2005` |
| 12 | `graphite` | **Graphite Slate** | Dark | `#CBD5E1` | `#38BDF8` | `#1E293B` |

---

## 3. Core Architecture

- **`ThemeConfig.java`**: Immutable metadata model containing theme ID, display name, description, category, style resource ID, primary/secondary/surface hex colors, and dark/light mode flags.
- **`ThemeRepository.java`**: Master registry returning `getAllThemes()`, `getThemesByCategory(category)`, and `getThemeById(id)` with safe fallback.
- **`ThemeApplier.java`**: Utility applying style resource IDs to Activities before layout inflation, formatting window status/navigation bar colors dynamically, and notifying home screen widgets.
- **`ThemeManager.java`**: Centralized manager providing preference persistence (`vibeflow_themes_prefs`), safe fallback handling, scheduled day/night evaluation, and activity theme application.

---

## 4. Theme Gallery & Live Preview Screen

- **`ThemeGalleryActivity.java`** & **`activity_theme_gallery.xml`**:
  - Live 2-column grid of Neo-Glass theme cards with color swatches.
  - Search input bar to filter themes by name or description.
  - Category Choice Chips: **All (12)**, **Dark**, **Light**, **AMOLED**.
  - Scheduled Auto Day/Night Mode toggle.
  - Live Preview Modal before applying.
  - Instant application & widget notification upon selection.

---

## 5. Scheduled Theme Switching & Auto Day/Night Mode
When **Scheduled Auto Day/Night Mode** is enabled (`ThemeManager.setScheduledThemeEnabled(context, true)`):
- Between **08:00 AM – 08:00 PM**: Automatically resolves **Minimal Light** (`classic_light`).
- Between **08:00 PM – 08:00 AM**: Automatically resolves **Midnight Glass** (`midnight_purple`).
