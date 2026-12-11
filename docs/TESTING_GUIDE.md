# VibeFlow 1.0 — Testing & Verification Guide

## 1. Test Suite Overview

VibeFlow 1.0 includes **41 Robolectric and JUnit unit tests** located in `app/src/test/java/com/vibeflow`:

```
app/src/test/java/com/vibeflow/
├── AdvancedMusicPlayerTest.kt
├── AdvancedTaskSystemTest.kt
├── FocusAndAlarmsTest.kt
├── MainNavigationTest.kt
├── MiniGamesTest.kt
├── OnboardingSystemTest.kt
├── PermissionSystemTest.kt
├── ThemeEngineTest.kt
└── UtilityFeaturesTest.kt
```

## 2. Test Execution Command

Run all unit tests via Gradle:
```bash
./gradlew app:testDebugUnitTest
```

Expected Output:
```
41 passed, 0 skipped, 0 failed
Build finished successfully.
```

## 3. Test Coverage Breakdown

- **`AdvancedTaskSystemTest.kt`**: Tests task insertion, subtask parsing, category filtering, priority ordering, and deletion.
- **`AdvancedMusicPlayerTest.kt`**: Tests music library scanning, playlist additions, and play/pause toggle states.
- **`FocusAndAlarmsTest.kt`**: Tests focus countdown timer ticks, session history logs, and alarm recurrence calculations.
- **`PermissionSystemTest.kt`**: Tests onboarding completion persistence, requested permission flag persistence, and `PermissionManager.checkPermissionStatus`.
- **`ThemeEngineTest.kt`**: Tests theme resource ID resolution and SharedPreference storage for all 14 themes.
- `UtilityFeaturesTest.kt`: Tests `BackupManager` JSON serialization and deserialization.
