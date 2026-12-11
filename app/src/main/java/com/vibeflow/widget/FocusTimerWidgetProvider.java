package com.vibeflow.widget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import com.vibeflow.MainActivity;
import com.vibeflow.R;
import com.vibeflow.ui.todo.FocusTimerManager;

public class FocusTimerWidgetProvider extends AppWidgetProvider {

    public static final String ACTION_TIMER_START = "com.vibeflow.widget.ACTION_TIMER_START";
    public static final String ACTION_TIMER_PAUSE = "com.vibeflow.widget.ACTION_TIMER_PAUSE";
    public static final String ACTION_TIMER_RESET = "com.vibeflow.widget.ACTION_TIMER_RESET";

    @Override
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        for (int appWidgetId : appWidgetIds) {
            updateAppWidget(context, appWidgetManager, appWidgetId);
        }
    }

    public static void updateAppWidget(Context context, AppWidgetManager appWidgetManager, int appWidgetId) {
        FocusTimerManager timer = FocusTimerManager.getInstance();

        RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.widget_focus_timer);
        int bgDrawable = WidgetUtils.getWidgetBackgroundDrawable(context, appWidgetId);
        views.setInt(R.id.widget_container, "setBackgroundResource", bgDrawable);

        views.setTextViewText(R.id.text_timer_mode, timer.getModeName());
        views.setTextViewText(R.id.text_timer_time, timer.getFormattedTime());

        // Intent for Main App
        Intent mainIntent = new Intent(context, MainActivity.class);
        PendingIntent mainPendingIntent = PendingIntent.getActivity(
                context,
                0,
                mainIntent,
                PendingIntent.FLAG_IMMUTABLE
        );
        views.setOnClickPendingIntent(R.id.widget_container, mainPendingIntent);

        // Control Intents
        views.setOnClickPendingIntent(R.id.btn_timer_start, getPendingIntent(context, ACTION_TIMER_START, 301));
        views.setOnClickPendingIntent(R.id.btn_timer_pause, getPendingIntent(context, ACTION_TIMER_PAUSE, 302));
        views.setOnClickPendingIntent(R.id.btn_timer_reset, getPendingIntent(context, ACTION_TIMER_RESET, 303));

        appWidgetManager.updateAppWidget(appWidgetId, views);
    }

    private static PendingIntent getPendingIntent(Context context, String action, int requestCode) {
        Intent intent = new Intent(context, FocusTimerWidgetProvider.class);
        intent.setAction(action);
        return PendingIntent.getBroadcast(
                context,
                requestCode,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        String action = intent.getAction();

        FocusTimerManager timer = FocusTimerManager.getInstance();

        if (ACTION_TIMER_START.equals(action)) {
            timer.startTimer(context);
            notifyAllWidgets(context);
        } else if (ACTION_TIMER_PAUSE.equals(action)) {
            timer.pauseTimer(context);
            notifyAllWidgets(context);
        } else if (ACTION_TIMER_RESET.equals(action)) {
            timer.resetTimer(context);
            notifyAllWidgets(context);
        }
    }

    private void notifyAllWidgets(Context context) {
        AppWidgetManager manager = AppWidgetManager.getInstance(context);
        int[] ids = manager.getAppWidgetIds(new ComponentName(context, FocusTimerWidgetProvider.class));
        onUpdate(context, manager, ids);
    }
}
