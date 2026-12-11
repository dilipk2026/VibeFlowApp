package com.vibeflow.notifications;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class TaskAlarmReceiver extends BroadcastReceiver {
    public static final String EXTRA_TASK_TITLE = "extra_task_title";
    public static final String EXTRA_TASK_DESC = "extra_task_desc";

    @Override
    public void onReceive(Context context, Intent intent) {
        String title = intent.getStringExtra(EXTRA_TASK_TITLE);
        String desc = intent.getStringExtra(EXTRA_TASK_DESC);

        if (title == null) {
            title = "Task Reminder";
        }
        if (desc == null) {
            desc = "You have a task due now!";
        }

        NotificationHelper.createNotificationChannels(context);
        NotificationHelper.showNotification(
                context,
                NotificationHelper.CHANNEL_TASK_REMINDERS,
                (int) System.currentTimeMillis(),
                title,
                desc
        );
    }
}