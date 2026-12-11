# VibeFlow 1.0 — First-Time Onboarding & Permission Guide

## 1. Overview
The **VibeFlow 1.0 Onboarding System** provides a 5-step interactive setup experience for new users, guiding them through feature discovery, theme personalization, individual permission management, and setup completion.

---

## 2. Onboarding Flow Screens

1. **Screen 1 — Welcome (`WelcomeFragment`)**:
   - VibeFlow 1.0 logo with pulse animation.
   - App tagline: `YOUR MUSIC. YOUR TASKS. YOUR FLOW.`
   - Overview card explaining the unified productivity & audio experience.

2. **Screen 2 — Discover Features (`DiscoverFragment`)**:
   - Interactive glass cards showcasing Smart Tasks, Offline Music, Focus Timer, Alarms, Notes, Habits, and 6 Offline Games.

3. **Screen 3 — Personalize Your Vibe (`PersonalizationFragment`)**:
   - Live theme selection (Midnight Glass, Aurora Mint, Ocean Breeze, Sunset Glow, Cyberpunk, Pure AMOLED, Minimal Light).

4. **Screen 4 — Permissions & Privacy Guide (`PermissionGuideFragment`)**:
   - Rationale cards for runtime permissions (`POST_NOTIFICATIONS`, `READ_MEDIA_AUDIO`, `SCHEDULE_EXACT_ALARM`, `READ_CALENDAR`, `BLUETOOTH_CONNECT`, `RECORD_AUDIO`, `SAF_STORAGE`).
   - Individual Allow, Not Now, and "Skip All Permissions" controls.
   - All permissions are strictly optional and do not block app launch.

5. **Screen 5 — Setup Complete (`CompleteSetupFragment`)**:
   - Summary card showing selected theme and permission configuration.
   - "Launch VibeFlow 1.0" button proceeding to `MainActivity`.

---

## 3. Onboarding Activity Container (`OnboardingActivity.java`)
- Hosted inside `OnboardingActivity.java` with a `ViewPager2` and `OnboardingPagerAdapter`.
- Includes bottom navigation bar with:
  - **Back Button**: Navigates to previous step (hidden on Step 1).
  - **Step Indicator**: "Step 1 of 5" .. "Step 5 of 5".
  - **Skip All Button**: Bypasses remaining onboarding steps and launches `MainActivity`.
  - **Next / Finish Button**: Advances to next step or launches `MainActivity`.

---

## 4. Settings Integration & Reset Flow
Users can access onboarding controls anytime via **Settings > First-Time Guide & Setup**:
- **Reopen Welcome & Feature Guide**: Re-launches `OnboardingActivity`.
- **Reset Onboarding Preferences**: Displays a confirmation dialog (`GlassDialog`) and resets `PermissionRepository.setCompletedOnboarding(context, false)`.
