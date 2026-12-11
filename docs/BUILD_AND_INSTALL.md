# VibeFlow 1.0 — Build & Installation Guide

## 1. Prerequisites

- **Java Development Kit (JDK)**: JDK 17 LTS (Java 17)
- **Android Studio**: Android Studio Ladybug (2024.2.1) or later
- **Android SDK**: API Level 36 (Compile SDK 36, Min SDK 26)
- **Gradle**: 8.x with Android Gradle Plugin 8.x

## 2. Project Import & Gradle Sync

1. Open Android Studio.
2. Select **Open an existing Android Studio project**.
3. Point to the root project folder: `C:/Users/dilip/AndroidStudioProjects/VibeFlow`.
4. Wait for Gradle to download dependencies and sync.

## 3. Command Line Build Commands

### Debug Build
```bash
./gradlew app:assembleDebug
```
Output APK file path:
`app/build/outputs/apk/debug/app-debug.apk`

### Release Build
```bash
./gradlew app:assembleRelease
```

### Run Unit Tests
```bash
./gradlew app:testDebugUnitTest
```

## 4. Installing APK onto Device / Emulator via ADB

```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
```
Or launch directly from Android Studio by selecting target device and pressing **Run ('app')**.
