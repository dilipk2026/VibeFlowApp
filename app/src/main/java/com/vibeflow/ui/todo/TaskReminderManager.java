package com.vibeflow.ui.todo;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.vibeflow.data.entity.TaskEntity;
import com.vibeflow.notifications.TaskAlarmReceiver;
import com.vibeflow.permissions.PermissionManager;

public class TaskReminderManager {

    public static void scheduleTaskAlarm(Context context, TaskEntity task) {
        if (context == null || task == null || task.dueDate <= System.currentTimeMillis()) return;

        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
            if (alarmManager == null) return;

            Intent intent = new Intent(context, TaskAlarmReceiver.class);
            intent.putExtra(TaskAlarmReceiver.EXTRA_TASK_TITLE, task.title);
            intent.putExtra(TaskAlarmReceiver.EXTRA_TASK_DESC, task.description);
            intent.putExtra("task_title", task.title);
            intent.putExtra("task_id", task.id);

            int flags = PendingIntent.FLAG_UPDATE_CURRENT;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                flags |= PendingIntent.FLAG_IMMUTABLE;
            }

            PendingIntent pendingIntent = PendingIntent.getBroadcast(context, (int) task.id, intent, flags);

            try {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                    if (alarmManager.canScheduleExactAlarms()) {
                        alarmManager.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, task.dueDate, pendingIntent);
                    } else {
                        alarmManager.set(AlarmManager.RTC_WAKEUP, task.dueDate, pendingIntent);
                    }
                } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    alarmManager.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, task.dueDate, pendingIntent);
                } else {
                    alarmManager.setExact(AlarmManager.RTC_WAKEUP, task.dueDate, pendingIntent);
                }
            } catch (SecurityException securityEx) {
                // Fallback to inexact alarm if exact alarm is restricted or AppOps throws SecurityException
                try {
                    alarmManager.set(AlarmManager.RTC_WAKEUP, task.dueDate, pendingIntent);
                } catch (Throwable fallbackEx) {
                    fallbackEx.printStackTrace();
                }
            } catch (Throwable exactEx) {
                try {
                    alarmManager.set(AlarmManager.RTC_WAKEUP, task.dueDate, pendingIntent);
                } catch (Throwable fallbackEx) {
                    fallbackEx.printStackTrace();
                }
            }
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

    public static void cancelTaskAlarm(Context context, long taskId) {
        if (context == null) return;
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
            if (alarmManager == null) return;

            Intent intent = new Intent(context, TaskAlarmReceiver.class);
            int flags = PendingIntent.FLAG_NO_CREATE;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                flags |= PendingIntent.FLAG_IMMUTABLE;
            }

            PendingIntent pendingIntent = PendingIntent.getBroadcast(context, (int) taskId, intent, flags);
            if (pendingIntent != null) {
                alarmManager.cancel(pendingIntent);
                pendingIntent.cancel();
            }
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }
}
