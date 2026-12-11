# VibeFlow 1.0 — Permissions & Privacy Guide

## 1. Declared Permissions (`AndroidManifest.xml`)

| Permission String | Min / Max SDK | Requirement Type | Justification |
| :--- | :--- | :--- | :--- |
| `POST_NOTIFICATIONS` | Android 13+ (API 33+) | Runtime | Delivers task due reminders, focus session completion alerts, and exact clock alarms. |
| `READ_MEDIA_AUDIO` | Android 13+ (API 33+) | Runtime | Scans device audio files to populate the offline music player track library. |
| `READ_EXTERNAL_STORAGE` | Up to API 32 | Runtime | Scans device audio files on Android 12 and lower. |
| `SCHEDULE_EXACT_ALARM` | Android 12+ (API 31+) | System Setting | Allows scheduling millisecond-precise task reminders via `AlarmManager`. |
| `RECORD_AUDIO` | API 26+ | Runtime (Optional) | Voice note recording feature for audio journal entries. |
| `READ_CALENDAR` / `WRITE_CALENDAR` | API 26+ | Runtime (Optional) | Synchronizes tasks with the device calendar. |
| `BLUETOOTH_CONNECT` | Android 12+ (API 31+) | Runtime (Optional) | Detects connected Bluetooth headphones for seamless playback state updates. |

## 2. Privacy & Data Handling Guarantees

- **No Remote Telemetry**: VibeFlow 1.0 contains zero analytics SDKs, trackers, or network APIs.
- **Local Persistence**: All SQLite databases, shared preferences, and drawings remain exclusively on the user's local hardware.
- **Graceful Rejection Handling**: Rejection of optional permissions (e.g. `RECORD_AUDIO` or `SCHEDULE_EXACT_ALARM`) does not crash the app; features fall back gracefully to inexact alarms or text-only notes.
