# VibeFlow 1.0 — Navigation Guide & Architecture

## 1. Primary 5-Section Navigation

VibeFlow 1.0 uses a 5-section bottom navigation bar backed by Jetpack Navigation (`nav_graph.xml`):

| Section | Destination ID | Fragment Class | Purpose |
| :--- | :--- | :--- | :--- |
| **Home** | `@id/navigation_home` | `HomeFragment` | Central dashboard with KPI cards, habit streaks, quick actions, and task lists. |
| **Tasks** | `@id/navigation_todo` | `TodoFragment` | Task workspace with category filtering, subtasks, and task detail creation. |
| **Music** | `@id/navigation_music` | `MusicFragment` | MediaStore audio library scanner, SAF folder tree launcher, and mini-player. |
| **Focus** | `@id/navigation_focus` | `FocusFragment` | Pomodoro countdown timer ring, mode selector presets, and session logs. |
| **More** | `@id/navigation_more` | `MoreFragment` | Categorized launcher for games, drawing canvas, backup, settings, and about dialogs. |

## 2. Navigation Graph Diagram

```mermaid
graph LR
    NavHost[NavHostFragment] --> Home[HomeFragment]
    NavHost --> Tasks[TodoFragment]
    NavHost --> Music[MusicFragment]
    NavHost --> Focus[FocusFragment]
    NavHost --> More[MoreFragment]
    
    Home -->|Navigate| Settings[SettingsFragment]
    Home -->|Navigate| Tasks
    Home -->|Navigate| Music
    Home -->|Navigate| Focus
    
    More -->|Navigate| Alarms[AlarmsFragment]
    More -->|Navigate| Settings
    More -->|Intent Launch| Games[GamesActivity]
```

## 3. Deep Link Scheme (`vibeflow://`)

VibeFlow supports URL-based deep links registered in `nav_graph.xml` and `AndroidManifest.xml`:

```xml
<activity
    android:name=".MainActivity"
    android:exported="true">
    <intent-filter>
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data android:scheme="vibeflow" />
    </intent-filter>
</activity>
```

| Deep Link URI | Target Destination |
| :--- | :--- |
| `vibeflow://home` | Home Dashboard |
| `vibeflow://tasks` | Tasks Workspace |
| `vibeflow://music` | Music Player |
| `vibeflow://focus` | Focus Timer |
| `vibeflow://more` | More Menu |
| `vibeflow://alarms` | Alarms & Timers |
| `vibeflow://settings` | Application Settings |

## 4. Back-Stack Management & Tab Switching

- **Multiple Back Stacks**: Enabled by default with `NavigationUI.setupWithNavController(bottomNavView, navController)`.
- **Top-Level Back Behavior**: Pressing Back on any primary tab (`Tasks`, `Music`, `Focus`, `More`) returns to the `Home` destination before exiting the app.
- **Dialog & Sheet Dismissal**: Custom dialogs (`GlassBottomSheet`) pop themselves off the fragment manager stack cleanly without altering the primary navigation graph.
