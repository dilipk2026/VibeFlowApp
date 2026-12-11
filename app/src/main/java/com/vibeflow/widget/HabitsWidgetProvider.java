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
import com.vibeflow.data.entity.HabitEntity;
import java.util.List;
import java.util.concurrent.Executors;

public class HabitsWidgetProvider extends AppWidgetProvider {

    public static final String ACTION_CHECK_HABIT = "com.vibeflow.widget.ACTION_CHECK_HABIT";
    public static final String EXTRA_HABIT_ID = "extra_habit_id";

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
                List<HabitEntity> habits = db.habitDao().getAllHabitsSync();

                int habitCount = habits != null ? habits.size() : 0;

                RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.widget_habits);
                int bgDrawable = WidgetUtils.getWidgetBackgroundDrawable(context, appWidgetId);
                views.setInt(R.id.widget_container, "setBackgroundResource", bgDrawable);

                views.setTextViewText(R.id.widget_habit_count, habitCount + " Active Habits");

                // RemoteViews ListView setup
                Intent serviceIntent = new Intent(context, HabitsRemoteViewsService.class);
                serviceIntent.putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, appWidgetId);
                serviceIntent.setData(Uri.parse(serviceIntent.toUri(Intent.URI_INTENT_SCHEME)));
                views.setRemoteAdapter(R.id.list_habits, serviceIntent);

                // List Item PendingIntent Template
                Intent checkIntent = new Intent(context, HabitsWidgetProvider.class);
                checkIntent.setAction(ACTION_CHECK_HABIT);
                PendingIntent checkPendingIntent = PendingIntent.getBroadcast(
                        context,
                        1101,
                        checkIntent,
                        PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_MUTABLE
                );
                views.setPendingIntentTemplate(R.id.list_habits, checkPendingIntent);

                // App PendingIntent
                Intent appIntent = new Intent(context, MainActivity.class);
                PendingIntent mainPendingIntent = PendingIntent.getActivity(
                        context,
                        0,
                        appIntent,
                        PendingIntent.FLAG_IMMUTABLE
                );
                views.setOnClickPendingIntent(R.id.widget_container, mainPendingIntent);

                appWidgetManager.updateAppWidget(appWidgetId, views);
                appWidgetManager.notifyAppWidgetViewDataChanged(appWidgetId, R.id.list_habits);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        String action = intent.getAction();

        if (ACTION_CHECK_HABIT.equals(action)) {
            long habitId = intent.getLongExtra(EXTRA_HABIT_ID, -1);
            if (habitId != -1) {
                Executors.newSingleThreadExecutor().execute(() -> {
                    AppDatabase db = AppDatabase.getDatabase(context);
                    HabitEntity habit = db.habitDao().getHabitByIdSync(habitId);
                    if (habit != null) {
                        habit.streakDays += 1;
                        habit.isCompletedToday = true;
                        db.habitDao().update(habit);
                        notifyAllWidgets(context);
                    }
                });
            }
        }
    }

    private void notifyAllWidgets(Context context) {
        AppWidgetManager manager = AppWidgetManager.getInstance(context);
        int[] ids = manager.getAppWidgetIds(new ComponentName(context, HabitsWidgetProvider.class));
        onUpdate(context, manager, ids);
        manager.notifyAppWidgetViewDataChanged(ids, R.id.list_habits);
    }
}
