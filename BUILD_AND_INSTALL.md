# VibeFlow 2.0 — Build and Installation Guide

## System Requirements
- **JDK Version**: Java 17 (OpenJDK 17 or JetBrains Runtime 17).
- **Android SDK**: `compileSdk = 36`, `targetSdk = 36`, `minSdk = 26`.
- **Gradle Version**: Gradle 8.x + AGP.

## Build Commands

### 1. Execute Automated Unit Tests
```bash
./gradlew app:testDebugUnitTest
```

### 2. Compile Debug APK
```bash
./gradlew app:assembleDebug
```
Output path: `app/build/outputs/apk/debug/app-debug.apk`

### 3. Compile Release APK
```bash
./gradlew app:assembleRelease
```
Output path: `app/build/outputs/apk/release/app-release-unsigned.apk`

## Installation
Install the compiled debug APK directly to a connected Android device or emulator:
```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```
