# VibeFlow 1.0 — Themes & Appearance Engine

## 1. Theme Engine Overview

Managed by `ThemeManager.java` and `ThemeRepository.java`, VibeFlow provides 14 dynamically selectable themes. Theme configurations are stored in `SharedPreferences` (`vibeflow_settings`).

## 2. Supported Themes

| Theme Key | Theme Style Res ID | Primary Color | Window Background |
| :--- | :--- | :--- | :--- |
| `midnight_purple` | `Theme.VibeFlow.MidnightPurple` | `#A78BFA` | `#0D0714` |
| `ocean_blue` | `Theme.VibeFlow.OceanBlue` | `#38BDF8` | `#081627` |
| `sunset_glow` | `Theme.VibeFlow.SunsetGlow` | `#FB923C` | `#1A0C05` |
| `emerald_forest` | `Theme.VibeFlow.EmeraldForest` | `#34D399` | `#041711` |
| `rose_gold` | `Theme.VibeFlow.RoseGold` | `#FB7185` | `#1C0A10` |
| `cyber_neon` | `Theme.VibeFlow.CyberNeon` | `#00F0FF` | `#050B14` |
| `arctic_glass` | `Theme.VibeFlow.ArcticGlass` | `#38BDF8` | `#0F172A` |
| `amoled` | `Theme.VibeFlow.Amoled` | `#00F0FF` | `#000000` |
| `classic_light` | `Theme.VibeFlow.ClassicLight` | `#6750A4` | `#F6F5F8` |
| `classic_dark` | `Theme.VibeFlow.ClassicDark` | `#D0BCFF` | `#1C1B1F` |
| `lavender` | `Theme.VibeFlow.Lavender` | `#C084FC` | `#12091F` |
| `solar` | `Theme.VibeFlow.Solar` | `#FACC15` | `#1C1403` |
| `graphite` | `Theme.VibeFlow.Graphite` | `#CBD5E1` | `#0F172A` |
| `aurora` | `Theme.VibeFlow.Aurora` | `#34D399` | `#041716` |

---

## 3. Dynamic Theme Switching Flow

```mermaid
graph TD
    User[User selects theme in ThemeGalleryActivity or SettingsFragment] -->|Save Res ID| Prefs[SharedPreferences: vibeflow_settings]
    Prefs -->|Notify Widgets| WidgetUtils[WidgetUtils.notifyAllWidgetsChanged]
    Prefs -->|Recreate Activity| Activity[Activity.recreate]
    Activity -->|Apply Theme| ThemeManager[ThemeManager.applyThemeToActivity]
```
