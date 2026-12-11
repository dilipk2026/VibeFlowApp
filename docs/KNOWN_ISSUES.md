# VibeFlow 1.0 — Known Issues & System Limitations

## 1. Known Hardware & OS Limitations

1. **Exact Alarm Restrictions (Android 12+)**:
   - On Android 12 (API 31) and higher, scheduling exact alarms via `AlarmManager.setExactAndAllowWhileIdle()` requires user permission in System Settings (`ACTION_REQUEST_SCHEDULE_EXACT_ALARM`).
   - If exact alarm permission is revoked, VibeFlow automatically falls back to inexact alarm triggers (`alarmManager.set(...)`).

2. **Equalizer Hardware Support**:
   - Audio effects (`android.media.audiofx.Equalizer` and `BassBoost`) depend on hardware kernel DSP drivers.
   - Certain Android emulators or low-end devices do not support native audio effects. VibeFlow catches these exceptions and disables equalizer processing without crashing.

3. **Storage Access Framework (SAF) Directory Access**:
   - When picking custom SAF music folders, permissions must be persisted via `ContentResolver.takePersistableUriPermission()`.
   - If storage permissions are revoked by the OS, VibeFlow falls back to scanning public `MediaStore.Audio.Media.EXTERNAL_CONTENT_URI` locations.
