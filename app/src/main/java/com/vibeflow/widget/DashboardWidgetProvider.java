package com.vibeflow.widget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import com.vibeflow.MainActivity;
import com.vibeflow.R;
import com.vibeflow.data.database.AppDatabase;
import com.vibeflow.data.entity.HabitEntity;
import com.vibeflow.data.entity.TaskEntity;
import com.vibeflow.ui.todo.FocusTimerManager;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executors;

public class DashboardWidgetProvider extends AppWidgetProvider {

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
                List<HabitEntity> habits = db.habitDao().getAllHabitsSync();

                int pendingTasks = 0;
                if (tasks != null) {
                    for (TaskEntity task : tasks) {
                        if (!task.isCompleted) pendingTasks++;
                    }
                }

                int activeHabits = habits != null ? habits.size() : 0;
                FocusTimerManager timer = FocusTimerManager.getInstance();

                RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.widget_dashboard);
                int bgDrawable = WidgetUtils.getWidgetBackgroundDrawable(context, appWidgetId);
                views.setInt(R.id.widget_container, "setBackgroundResource", bgDrawable);

                SimpleDateFormat timeFormat = new SimpleDateFormat("hh:mm a", Locale.getDefault());
                views.setTextViewText(R.id.dash_time, timeFormat.format(new Date()));

                views.setTextViewText(R.id.dash_text_tasks, pendingTasks + " Pending");
                views.setTextViewText(R.id.dash_text_focus, timer.getFormattedTime());
                views.setTextViewText(R.id.dash_text_habits, activeHabits + " Active");
                views.setTextViewText(R.id.dash_text_alarms, "⏰ 07:30 AM");

                // PendingIntent for Main App Navigation
                Intent appIntent = new Intent(context, MainActivity.class);
                PendingIntent mainPendingIntent = PendingIntent.getActivity(
                        context,
                        0,
                        appIntent,
                        PendingIntent.FLAG_IMMUTABLE
                );

                views.setOnClickPendingIntent(R.id.widget_container, mainPendingIntent);
                views.setOnClickPendingIntent(R.id.btn_dash_tasks, mainPendingIntent);
                views.setOnClickPendingIntent(R.id.btn_dash_music, mainPendingIntent);
                views.setOnClickPendingIntent(R.id.btn_dash_focus, mainPendingIntent);
                views.setOnClickPendingIntent(R.id.btn_dash_notes, mainPendingIntent);

                appWidgetManager.updateAppWidget(appWidgetId, views);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}
