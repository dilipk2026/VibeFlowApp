# VibeFlow 1.0 — Troubleshooting & Operations Guide

## 1. Common Runtime Issues & Solutions

### A. AppOps SecurityException (`Cannot noteOperation`)
- **Symptom**: `java.lang.SecurityException: Specified package "com.vibeflow" under uid -1 but it is not`.
- **Cause**: Invoking `AlarmManager.canScheduleExactAlarms()` or `NotificationManager.notify()` on background threads without an initialized Binder calling identity.
- **Solution**: Already remediated in `PermissionManager.java` and `TaskReminderManager.java` by wrapping calls in `try-catch (Throwable e)` and utilizing `AppOpsManager.unsafeCheckOpRawNoThrow("android:schedule_exact_alarm", Process.myUid(), context.getPackageName())`.

### B. Dark Mode Theme Attribute Resolution Failure
- **Symptom**: `java.lang.UnsupportedOperationException: Failed to resolve attribute at index 5: TypedValue{t=0x2/d=0x1010036 a=-1}`.
- **Cause**: Circular theme attribute references in dialog theme declarations (`<item name="android:textColorPrimary">?android:attr/textColorPrimary</item>`).
- **Solution**: Resolved in `res/values/themes.xml` by mapping dialog style items to concrete color resources (`@color/theme_base_text_primary`, `@color/theme_base_text_secondary`).

### C. Unreadable Mini-Player Title / Artist Text
- **Symptom**: Text "VibeFlow Player" appears nearly black on dark card backgrounds.
- **Cause**: Missing `android:textColor` on `text_mini_title` and invalid `?android:textColorSecondary` syntax (missing `attr/`).
- **Solution**: Fixed in `activity_main.xml` with `app:cardBackgroundColor="?attr/colorSurface"`, `android:textColor="?android:attr/textColorPrimary"`, and `android:textColor="?android:attr/textColorSecondary"`.

### D. Audio Equalizer Not Working on Emulator / Low-End Hardware
- **Symptom**: Equalizer sliders have no effect or fail during initialization.
- **Cause**: Device hardware kernel does not support native `Equalizer` / `BassBoost` audio effects.
- **Solution**: Handled gracefully by `EqualizerManager.java` and `AudioEffectsManager.java` via `catch (Throwable e)`.
