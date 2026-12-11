package com.vibeflow.widget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.RemoteViews;
import com.vibeflow.MainActivity;
import com.vibeflow.R;
import com.vibeflow.data.database.AppDatabase;
import com.vibeflow.data.entity.TaskEntity;
import java.util.List;
import java.util.concurrent.Executors;

public class TodoWidgetProvider extends AppWidgetProvider {

    public static final String ACTION_CHECK_TASK = "com.vibeflow.widget.ACTION_CHECK_TASK";
    public static final String ACTION_REFRESH_TODO = "com.vibeflow.widget.ACTION_REFRESH_TODO";
    public static final String EXTRA_TASK_ID = "extra_task_id";

    @Override
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        for (int appWidgetId : appWidgetIds) {
            updateAppWidget(context, appWidgetManager, appWidgetId);
        }
    }

    public static void updateAppWidget(Context context, AppWidgetManager appWidgetManager, int appWidgetId) {
        Executors.newSingleThreadExecutor().execute(() -> {
            try {
                AppDatabase db = AppDatabase.getDatabase(context);
                List<TaskEntity> tasks = db.taskDao().getAllTasksSync();

                int totalCount = tasks != null ? tasks.size() : 0;
                int completedCount = 0;
                int pendingCount = 0;

                StringBuilder sb = new StringBuilder();

                if (tasks != null) {
                    for (TaskEntity task : tasks) {
                        if (task.isCompleted) {
                            completedCount++;
                        } else {
                            pendingCount++;
                            if (pendingCount <= 3) {
                                String priorityTag = task.priority == 3 ? "🔴 " : (task.priority == 2 ? "🟠 " : "• ");
                                sb.append(priorityTag).append(task.title).append("\n");
                            }
                        }
                    }
                }

                if (pendingCount == 0) {
                    sb.append("🎉 All tasks completed!");
                }

                int bgDrawable = WidgetUtils.getWidgetBackgroundDrawable(context, appWidgetId);

                RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.widget_todo_large);
                views.setInt(R.id.widget_container, "setBackgroundResource", bgDrawable);
                views.setTextViewText(R.id.widget_task_count, pendingCount + " Pending • " + completedCount + " Done");

                // RemoteViews ListView setup
                Intent serviceIntent = new Intent(context, TodoRemoteViewsService.class);
                serviceIntent.putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, appWidgetId);
                serviceIntent.setData(Uri.parse(serviceIntent.toUri(Intent.URI_INTENT_SCHEME)));
                views.setRemoteAdapter(R.id.list_tasks, serviceIntent);

                // List Item PendingIntent Template for checking off tasks
                Intent checkIntent = new Intent(context, TodoWidgetProvider.class);
                checkIntent.setAction(ACTION_CHECK_TASK);
                PendingIntent checkPendingIntent = PendingIntent.getBroadcast(
                        context,
                        1001,
                        checkIntent,
                        PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_MUTABLE
                );
                views.setPendingIntentTemplate(R.id.list_tasks, checkPendingIntent);

                // Main App PendingIntent
                Intent appIntent = new Intent(context, MainActivity.class);
                PendingIntent mainPendingIntent = PendingIntent.getActivity(
                        context,
                        0,
                        appIntent,
                        PendingIntent.FLAG_IMMUTABLE
                );
                views.setOnClickPendingIntent(R.id.widget_title, mainPendingIntent);
                views.setOnClickPendingIntent(R.id.btn_quick_add, mainPendingIntent);

                // Refresh Action PendingIntent
                Intent refreshIntent = new Intent(context, TodoWidgetProvider.class);
                refreshIntent.setAction(ACTION_REFRESH_TODO);
                PendingIntent refreshPendingIntent = PendingIntent.getBroadcast(
                        context,
                        1002,
                        refreshIntent,
                        PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
                );
                views.setOnClickPendingIntent(R.id.btn_refresh, refreshPendingIntent);

                appWidgetManager.updateAppWidget(appWidgetId, views);
                appWidgetManager.notifyAppWidgetViewDataChanged(appWidgetId, R.id.list_tasks);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        String action = intent.getAction();

        if (ACTION_CHECK_TASK.equals(action)) {
            long taskId = intent.getLongExtra(EXTRA_TASK_ID, -1);
            if (taskId != -1) {
                Executors.newSingleThreadExecutor().execute(() -> {
                    AppDatabase db = AppDatabase.getDatabase(context);
                    TaskEntity task = db.taskDao().getTaskByIdSync(taskId);
                    if (task != null) {
                        task.isCompleted = !task.isCompleted;
                        db.taskDao().update(task);
                        notifyAllWidgets(context);
                    }
                });
            }
        } else if (ACTION_REFRESH_TODO.equals(action)) {
            notifyAllWidgets(context);
        }
    }

    private void notifyAllWidgets(Context context) {
        AppWidgetManager manager = AppWidgetManager.getInstance(context);
        int[] ids = manager.getAppWidgetIds(new ComponentName(context, TodoWidgetProvider.class));
        onUpdate(context, manager, ids);
        manager.notifyAppWidgetViewDataChanged(ids, R.id.list_tasks);
    }
}
