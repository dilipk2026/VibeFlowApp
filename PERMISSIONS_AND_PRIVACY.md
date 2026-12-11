# VibeFlow 1.0 — Permissions & Privacy Documentation

## Privacy Philosophy
VibeFlow 1.0 is an **offline-first application**. All user data (tasks, notes, journal entries, habits, focus history, and game scores) is stored strictly on the local device inside Room Database and SharedPreferences. No user data is ever transmitted to remote servers.

## Runtime Permissions Used
- `POST_NOTIFICATIONS` (Android 13+): Used to display focus timer completion, alarm alerts, and task reminders.
- `READ_MEDIA_AUDIO` (Android 13+): Used by `LocalMusicScanner` to discover device music files.
- `READ_EXTERNAL_STORAGE` (Android 12 and below): Used to scan audio files on older Android versions.
- `SCHEDULE_EXACT_ALARM` (Android 12+): Used by `AlarmManager` for precise task reminders and alarm wakeups.
- `FOREGROUND_SERVICE` & `FOREGROUND_SERVICE_MEDIA_PLAYBACK`: Used by `MusicSessionService` for Media3 ExoPlayer background music playback.

All runtime permissions are strictly optional and can be managed or skipped anytime during onboarding or via **Settings > Permissions & Privacy**.
