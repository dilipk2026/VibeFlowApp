# VibeFlow 2.0 — Advanced Music Player System Guide

## 1. Overview
The **VibeFlow 2.0 Advanced Music Player** provides a local offline audio playback experience built on AndroidX Media3 ExoPlayer (`MusicSessionService.java`), featuring a Full-Screen Neo-Glass Player, Canvas-based Audio Visualizer, 10-preset Equalizer, Sleep Timer, Playlist Manager, and SAF folder scanner.

---

## 2. Full-Screen Neo-Glass Player (`FullMusicPlayerActivity.java`)
- **Visuals**: Animated pulse album art (`AnimatedIconView`), track title, artist name, and interactive seekbar with current and total duration indicators.
- **Controls**: Play/Pause, Previous Track, Next Track, Shuffle, Repeat Mode toggle, and Favorite Heart toggle.
- **Audio Visualizer (`VisualizerView.java`)**: Real-time frequency spectrum bar drawing in theme gradient colors (`#00F0FF` -> `#7C3AED`) with dynamic pulse animation during playback.

---

## 3. Equalizer & Audio Effects (`EqualizerManager.java` & `EqualizerDialog.java`)
- Hardware-backed wrapper around `android.media.audiofx.Equalizer` and `BassBoost`.
- **10 Equalizer Presets**: Normal, Bass, Classical, Dance, Electronic, Hip-Hop, Jazz, Pop, Rock, Vocal.
- Dynamic Bass Boost strength slider (`0 -> 1000`).

---

## 4. Sleep Timer & Playlists (`SleepTimerManager.java` & `PlaylistManager.java`)
- **Sleep Timer (`SleepTimerDialog.java`)**: Select 15m, 30m, 45m, or 60m countdown timers. Automatically pauses ExoPlayer playback when the timer expires.
- **Playlist Manager**: Create, rename, delete custom playlists and persist tracks cleanly in `SharedPreferences`.

---

## 5. Storage Access Framework (SAF) & Local MediaStore Scanner
- Uses `LocalMusicScanner.java` to scan `MediaStore.Audio.Media.EXTERNAL_CONTENT_URI` for device music files.
- Supports SAF directory selection (`ACTION_OPEN_DOCUMENT_TREE`) with persistable URI permissions.
