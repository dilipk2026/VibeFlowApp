package com.vibeflow.widget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import com.vibeflow.MainActivity;
import com.vibeflow.R;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ClockAlarmWidgetProvider extends AppWidgetProvider {

    @Override
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        for (int appWidgetId : appWidgetIds) {
            updateAppWidget(context, appWidgetManager, appWidgetId);
        }
    }

    public static void updateAppWidget(Context context, AppWidgetManager appWidgetManager, int appWidgetId) {
        RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.widget_clock_alarm);

        int bgDrawable = WidgetUtils.getWidgetBackgroundDrawable(context, appWidgetId);
        views.setInt(R.id.widget_container, "setBackgroundResource", bgDrawable);

        SimpleDateFormat timeFormat = new SimpleDateFormat("hh:mm a", Locale.getDefault());
        SimpleDateFormat dateFormat = new SimpleDateFormat("EEEE, MMM dd", Locale.getDefault());

        Date now = new Date();
        views.setTextViewText(R.id.text_widget_time, timeFormat.format(now));
        views.setTextViewText(R.id.text_widget_date, dateFormat.format(now));
        views.setTextViewText(R.id.text_widget_next_alarm, "⏰ Next Alarm: 07:30 AM • Daily Focus Session");

        Intent appIntent = new Intent(context, MainActivity.class);
        PendingIntent mainPendingIntent = PendingIntent.getActivity(
                context,
                0,
                appIntent,
                PendingIntent.FLAG_IMMUTABLE
        );
        views.setOnClickPendingIntent(R.id.widget_container, mainPendingIntent);

        appWidgetManager.updateAppWidget(appWidgetId, views);
    }
}
