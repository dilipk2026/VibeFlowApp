# VibeFlow 1.0 — Offline Music Player & Audio Subsystem

## 1. Subsystem Architecture

The Offline Music Player provides local audio library scanning, storage access framework (SAF) folder tree selection, AndroidX Media3 ExoPlayer playback, frequency visualizers, and equalizers.

```
┌────────────────────────────────────────────────────────┐
│             MusicFragment & FullMusicPlayer            │
└───────────────────────────┬────────────────────────────┘
                            │
              ┌─────────────┴─────────────┐
              ▼                           ▼
     LocalMusicScanner            MusicPlayerManager
  (MediaStore / SAF Trees)       (Media3 ExoPlayer)
                                          │
                                          ▼
                                 MusicSessionService
                                (MediaSession & Notif)
```

## 2. Core Audio Components

| Component | Responsibility |
| :--- | :--- |
| `LocalMusicScanner.java` | Queries `MediaStore.Audio.Media.EXTERNAL_CONTENT_URI` for audio tracks. |
| `MusicPlayerManager.java` | Singleton managing `ExoPlayer` instance, playlist indices, and state listeners. |
| `MusicSessionService.java` | Extends `MediaSessionService` to keep playback active in the background. |
| `EqualizerManager.java` | Hardware wrapper around `android.media.audiofx.Equalizer` and `BassBoost`. |
| `AmbientSoundManager.java` | Synthesizes soft ambient audio (Rain, Alpha Binaural, Coffee Shop, Forest). |
| `VisualizerView.java` | Custom 24-bar frequency spectrum animation view. |

## 3. Equalizer Presets
1. Normal
2. Bass
3. Classical
4. Dance
5. Electronic
6. Hip-Hop
7. Jazz
8. Pop
9. Rock
10. Vocal
