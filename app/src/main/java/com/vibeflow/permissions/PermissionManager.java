package com.vibeflow.permissions;

import android.Manifest;
import android.app.Activity;
import android.app.AlarmManager;
import android.app.AppOpsManager;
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
            return hasExactAlarmPermission(context) ? PermissionStatus.GRANTED : PermissionStatus.DENIED;
        }

        // Special handling for SAF Custom Storage
        if ("SAF_STORAGE".equals(model.getId())) {
            try {
                List<UriPermission> persistedUris = context.getContentResolver().getPersistedUriPermissions();
                if (persistedUris != null && !persistedUris.isEmpty()) {
                    return PermissionStatus.GRANTED;
                }
            } catch (Throwable ignored) {
            }
            return PermissionStatus.DENIED;
        }

        // Standard Android Runtime Permissions
        String perm = model.getPermissionString();
        if (perm == null || perm.isEmpty()) {
            return PermissionStatus.GRANTED;
        }

        try {
            int check = ContextCompat.checkSelfPermission(context, perm);
            if (check == PackageManager.PERMISSION_GRANTED) {
                return PermissionStatus.GRANTED;
            }
        } catch (Throwable ignored) {
        }

        if (context instanceof Activity) {
            try {
                boolean showRationale = ActivityCompat.shouldShowRequestPermissionRationale((Activity) context, perm);
                if (!showRationale && PermissionRepository.hasBeenRequestedBefore(context, model.getId())) {
                    return PermissionStatus.PERMANENTLY_DENIED;
                }
            } catch (Throwable ignored) {
            }
        }

        return PermissionStatus.DENIED;
    }

    public static boolean isPermissionGranted(Context context, PermissionModel model) {
        return checkPermissionStatus(context, model) == PermissionStatus.GRANTED;
    }

    public static boolean hasNotificationPermission(Context context) {
        if (context == null) return false;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            try {
                return ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS)
                        == PackageManager.PERMISSION_GRANTED;
            } catch (Throwable e) {
                return false;
            }
        }
        return true;
    }

    public static boolean hasAudioPermission(Context context) {
        if (context == null) return false;
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                return ContextCompat.checkSelfPermission(context, Manifest.permission.READ_MEDIA_AUDIO)
                        == PackageManager.PERMISSION_GRANTED;
            } else {
                return ContextCompat.checkSelfPermission(context, Manifest.permission.READ_EXTERNAL_STORAGE)
                        == PackageManager.PERMISSION_GRANTED;
            }
        } catch (Throwable e) {
            return false;
        }
    }

    public static boolean hasExactAlarmPermission(Context context) {
        if (context == null) return false;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            try {
                AlarmManager alarmManager = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
                if (alarmManager != null && alarmManager.canScheduleExactAlarms()) {
                    return true;
                }
            } catch (Throwable ignored) {
            }

            try {
                AppOpsManager appOps = (AppOpsManager) context.getSystemService(Context.APP_OPS_SERVICE);
                if (appOps != null) {
                    int mode = appOps.unsafeCheckOpRawNoThrow(
                            "android:schedule_exact_alarm",
                            android.os.Process.myUid(),
                            context.getPackageName()
                    );
                    return mode == AppOpsManager.MODE_ALLOWED;
                }
            } catch (Throwable ignored) {
            }

            return false;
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
        try {
            Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
            Uri uri = Uri.fromParts("package", context.getPackageName(), null);
            intent.setData(uri);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            context.startActivity(intent);
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

    public static void openExactAlarmSettings(Context context) {
        if (context == null) return;
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                Intent intent = new Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM);
                intent.setData(Uri.parse("package:" + context.getPackageName()));
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(intent);
            } else {
                openAppSettings(context);
            }
        } catch (Throwable e) {
            openAppSettings(context);
        }
    }
}
