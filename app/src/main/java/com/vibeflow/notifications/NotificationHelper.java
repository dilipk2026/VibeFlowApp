package com.vibeflow.notifications;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.vibeflow.R;
import com.vibeflow.permissions.PermissionManager;

public class NotificationHelper {
    public static final String CHANNEL_TASK_REMINDERS = "vibe_task_reminders";
    public static final String CHANNEL_FOCUS_TIMER = "vibe_focus_timer";

    public static void createNotificationChannels(Context context) {
        if (context == null) return;
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                NotificationChannel taskChannel = new NotificationChannel(
                        CHANNEL_TASK_REMINDERS,
                        "Task Reminders",
                        NotificationManager.IMPORTANCE_HIGH
                );
                taskChannel.setDescription("Notifications for task due dates and reminders");

                NotificationChannel focusChannel = new NotificationChannel(
                        CHANNEL_FOCUS_TIMER,
                        "Focus Timer Alerts",
                        NotificationManager.IMPORTANCE_DEFAULT
                );
                focusChannel.setDescription("Notifications for Pomodoro focus sessions and breaks");

                NotificationManager manager = context.getSystemService(NotificationManager.class);
                if (manager != null) {
                    manager.createNotificationChannel(taskChannel);
                    manager.createNotificationChannel(focusChannel);
                }
            }
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

    public static void showNotification(Context context, String channelId, int id, String title, String message) {
        if (context == null) return;
        try {
            if (!PermissionManager.hasNotificationPermission(context)) {
                return; // Gracefully suppress notification when permission is denied
            }

            NotificationCompat.Builder builder = new NotificationCompat.Builder(context, channelId)
                    .setSmallIcon(R.mipmap.ic_launcher)
                    .setContentTitle(title)
                    .setContentText(message)
                    .setPriority(NotificationCompat.PRIORITY_HIGH)
                    .setAutoCancel(true);

            NotificationManager manager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
            if (manager != null) {
                manager.notify(id, builder.build());
            }
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }
}
