package com.vibeflow.permissions;

import android.Manifest;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.vibeflow.R;
import java.util.ArrayList;
import java.util.List;

public class PermissionRepository {

    private static final String PREFS_NAME = "vibeflow_permissions_prefs";
    private static final String KEY_ONBOARDING_COMPLETED = "key_onboarding_completed";
    private static final String KEY_REQUESTED_PREFIX = "key_requested_";

    public static boolean hasCompletedOnboarding(Context context) {
        if (context == null) return false;
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        return prefs.getBoolean(KEY_ONBOARDING_COMPLETED, false);
    }

    public static void setCompletedOnboarding(Context context, boolean completed) {
        if (context == null) return;
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .edit()
                .putBoolean(KEY_ONBOARDING_COMPLETED, completed)
                .apply();
    }

    public static boolean hasBeenRequestedBefore(Context context, String permissionId) {
        if (context == null || permissionId == null) return false;
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        return prefs.getBoolean(KEY_REQUESTED_PREFIX + permissionId, false);
    }

    public static void markAsRequested(Context context, String permissionId) {
        if (context == null || permissionId == null) return;
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .edit()
                .putBoolean(KEY_REQUESTED_PREFIX + permissionId, true)
                .apply();
    }

    public static List<PermissionModel> getAppPermissions(Context context) {
        List<PermissionModel> list = new ArrayList<>();

        // 1. Notifications (Android 13+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            list.add(new PermissionModel(
                    "POST_NOTIFICATIONS",
                    "Notifications & Task Reminders",
                    "Sends real-time task alerts, focus timer completions, and alarm notifications.",
                    "Without notification permission, task alerts and timer alarms will not ring in the background.",
                    Manifest.permission.POST_NOTIFICATIONS,
                    R.drawable.ic_perm_notification,
                    true,
                    Build.VERSION_CODES.TIRAMISU,
                    0,
                    PermissionStatus.DENIED
            ));
        }

        // 2. Media & Local Audio
        list.add(new PermissionModel(
                "READ_MEDIA_AUDIO",
                "Music & Local Audio Library",
                "Scans and plays your local music collection in the offline mini player.",
                "Denying music access will prevent local audio playback, but Todo and habits remain fully functional.",
                PermissionManager.getAudioPermissionString(),
                R.drawable.ic_perm_audio,
                true,
                Build.VERSION_CODES.O,
                0,
                PermissionStatus.DENIED
        ));

        // 3. Exact Alarms (Android 12+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            list.add(new PermissionModel(
                    "SCHEDULE_EXACT_ALARM",
                    "Exact Alarms & Precise Timers",
                    "Schedules millisecond-precise alarms and Pomodoro focus timer notifications.",
                    "Without exact alarm permission, alarms will fall back to approximate time scheduling.",
                    "SCHEDULE_EXACT_ALARM",
                    R.drawable.ic_perm_alarm,
                    true,
                    Build.VERSION_CODES.S,
                    0,
                    PermissionStatus.DENIED
            ));
        }

        // 4. Calendar Integration
        list.add(new PermissionModel(
                "READ_CALENDAR",
                "Calendar Task Integration",
                "Syncs VibeFlow todo tasks and habit reminders with your device calendar.",
                "Optional. Denying calendar access disables calendar task sync without affecting local tasks.",
                Manifest.permission.READ_CALENDAR,
                R.drawable.ic_perm_calendar,
                true,
                Build.VERSION_CODES.O,
                0,
                PermissionStatus.DENIED
        ));

        // 5. Bluetooth Connections (Android 12+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            list.add(new PermissionModel(
                    "BLUETOOTH_CONNECT",
                    "Bluetooth Audio & Headsets",
                    "Detects connected Bluetooth headphones for seamless audio playback controls.",
                    "Optional. Denying Bluetooth access disables wireless headset state detection.",
                    Manifest.permission.BLUETOOTH_CONNECT,
                    R.drawable.ic_perm_bluetooth,
                    true,
                    Build.VERSION_CODES.S,
                    0,
                    PermissionStatus.DENIED
            ));
        }

        // 6. Microphone / Voice Journal
        list.add(new PermissionModel(
                "RECORD_AUDIO",
                "Voice Memos & Audio Journal",
                "Records quick voice notes in your sticky notes board and personal journal.",
                "Optional. Denying microphone access disables voice recording without affecting text notes.",
                Manifest.permission.RECORD_AUDIO,
                R.drawable.ic_perm_mic,
                true,
                Build.VERSION_CODES.O,
                0,
                PermissionStatus.DENIED
        ));

        // 7. Storage Access Framework (SAF Custom Folder)
        list.add(new PermissionModel(
                "SAF_STORAGE",
                "SAF Custom Storage Folders",
                "Allows picking custom music and backup folders via Android Storage Access Framework.",
                "Optional. Denying SAF folder picking limits audio scanning to standard public music folders.",
                "SAF_STORAGE",
                R.drawable.ic_perm_saf,
                true,
                Build.VERSION_CODES.O,
                0,
                PermissionStatus.DENIED
        ));

        // Update live status for each permission
        for (PermissionModel model : list) {
            model.setStatus(PermissionManager.checkPermissionStatus(context, model));
        }

        return list;
    }
}
