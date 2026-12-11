# VibeFlow 1.0 — Known Issues and Launcher Limitations

## Launcher & OS Limitations
1. **Widget Background Glassmorphism**: On certain third-party Android launchers, real-time background blur is restricted by launcher RemoteViews limitations. In these environments, VibeFlow automatically falls back to clean, semi-transparent rounded vector gradient card backgrounds (`widget_bg_purple`, etc.).
2. **Exact Alarm Restrictions (Android 12+)**: On devices running Android 12+, exact alarms for reminders require `SCHEDULE_EXACT_ALARM` permission. If disabled by the user, VibeFlow gracefully falls back to standard `AlarmManager` wakeup timing.
3. **Audio Equalizer Hardware Support**: On certain low-end or emulator hardware without audio effect DSPs, hardware equalizer features are safely disabled without crashing.
