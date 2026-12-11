package com.vibeflow.permissions;

import android.Manifest;
import android.app.Activity;
import android.app.AlarmManager;
import android.content.Context;
import android.content.Intent;
import android.content.UriPermission;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.vibeflow.R;
import java.util.List;

public class PermissionManager {

    public static PermissionStatus checkPermissionStatus(Context context, PermissionModel model) {
        if (context == null || model == null) return PermissionStatus.DENIED;

        int currentSdk = Build.VERSION.SDK_INT;
        if (currentSdk < model.getMinSdk()) {
            return PermissionStatus.GRANTED; // Not required on older Android version
        }
        if (model.getMaxSdk() > 0 && currentSdk > model.getMaxSdk()) {
            return PermissionStatus.GRANTED; // Obsolete on newer Android version
        }

        // Special handling for Exact Alarms (Android 12+)
        if ("SCHEDULE_EXACT_ALARM".equals(model.getId())) {
            if (currentSdk >= Build.VERSION_CODES.S) {
                AlarmManager alarmManager = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
                if (alarmManager != null && alarmManager.canScheduleExactAlarms()) {
                    return PermissionStatus.GRANTED;
                }
                return PermissionStatus.DENIED;
            }
            return PermissionStatus.GRANTED;
        }

        // Special handling for SAF Custom Storage
        if ("SAF_STORAGE".equals(model.getId())) {
            List<UriPermission> persistedUris = context.getContentResolver().getPersistedUriPermissions();
            if (persistedUris != null && !persistedUris.isEmpty()) {
                return PermissionStatus.GRANTED;
            }
            return PermissionStatus.DENIED;
        }

        // Standard Android Runtime Permissions
        String perm = model.getPermissionString();
        if (perm == null || perm.isEmpty()) {
            return PermissionStatus.GRANTED;
        }

        int check = ContextCompat.checkSelfPermission(context, perm);
        if (check == PackageManager.PERMISSION_GRANTED) {
            return PermissionStatus.GRANTED;
        }

        if (context instanceof Activity) {
            boolean showRationale = ActivityCompat.shouldShowRequestPermissionRationale((Activity) context, perm);
            if (!showRationale && PermissionRepository.hasBeenRequestedBefore(context, model.getId())) {
                return PermissionStatus.PERMANENTLY_DENIED;
            }
        }

        return PermissionStatus.DENIED;
    }

    public static boolean isPermissionGranted(Context context, PermissionModel model) {
        return checkPermissionStatus(context, model) == PermissionStatus.GRANTED;
    }

    public static boolean hasNotificationPermission(Context context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            return ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS)
                    == PackageManager.PERMISSION_GRANTED;
        }
        return true;
    }

    public static boolean hasAudioPermission(Context context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            return ContextCompat.checkSelfPermission(context, Manifest.permission.READ_MEDIA_AUDIO)
                    == PackageManager.PERMISSION_GRANTED;
        } else {
            return ContextCompat.checkSelfPermission(context, Manifest.permission.READ_EXTERNAL_STORAGE)
                    == PackageManager.PERMISSION_GRANTED;
        }
    }

    public static boolean hasExactAlarmPermission(Context context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
            return alarmManager != null && alarmManager.canScheduleExactAlarms();
        }
        return true;
    }

    public static String getAudioPermissionString() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            return Manifest.permission.READ_MEDIA_AUDIO;
        } else {
            return Manifest.permission.READ_EXTERNAL_STORAGE;
        }
    }

    public static void openAppSettings(Context context) {
        if (context == null) return;
        Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
        Uri uri = Uri.fromParts("package", context.getPackageName(), null);
        intent.setData(uri);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        context.startActivity(intent);
    }

    public static void openExactAlarmSettings(Context context) {
        if (context == null) return;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            Intent intent = new Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM);
            intent.setData(Uri.parse("package:" + context.getPackageName()));
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            context.startActivity(intent);
        } else {
            openAppSettings(context);
        }
    }
}
