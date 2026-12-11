package com.vibeflow.widget;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.vibeflow.R;

public class WidgetUtils {

    public static final String PREFS_NAME = "vibeflow_widget_prefs";
    public static final String KEY_THEME_PREFIX = "widget_theme_";
    public static final String KEY_NOTE_PREFIX = "widget_note_";

    public static void saveWidgetConfig(Context context, int appWidgetId, String themeKey, long noteId) {
        if (context == null) return;
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        prefs.edit()
                .putString(KEY_THEME_PREFIX + appWidgetId, themeKey)
                .putLong(KEY_NOTE_PREFIX + appWidgetId, noteId)
                .apply();
    }

    public static int getWidgetBackgroundDrawable(Context context, int appWidgetId) {
        if (context == null) return R.drawable.widget_bg_purple;
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        String themeKey = prefs.getString(KEY_THEME_PREFIX + appWidgetId, "midnight_purple");

        switch (themeKey) {
            case "ocean_blue": return R.drawable.widget_bg_blue;
            case "sunset_glow": return R.drawable.widget_bg_sunset;
            case "emerald_forest": return R.drawable.widget_bg_emerald;
            case "rose_gold": return R.drawable.widget_bg_rose;
            case "cyber_neon": return R.drawable.widget_bg_cyber;
            case "arctic_glass": return R.drawable.widget_bg_glass;
            case "amoled": return R.drawable.widget_bg_amoled;
            case "midnight_purple":
            default:
                return R.style.Theme_VibeFlow != 0 ? R.drawable.widget_bg_purple : R.drawable.widget_bg_purple;
        }
    }

    public static long getSelectedNoteId(Context context, int appWidgetId) {
        if (context == null) return -1;
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        return prefs.getLong(KEY_NOTE_PREFIX + appWidgetId, -1);
    }

    public static void notifyAllWidgetsChanged(Context context) {
        if (context == null) return;
        AppWidgetManager manager = AppWidgetManager.getInstance(context);

        int[] todoIds = manager.getAppWidgetIds(new ComponentName(context, TodoWidgetProvider.class));
        if (todoIds.length > 0) {
            Intent intent = new Intent(context, TodoWidgetProvider.class);
            intent.setAction(AppWidgetManager.ACTION_APPWIDGET_UPDATE);
            intent.putExtra(AppWidgetManager.EXTRA_APPWIDGET_IDS, todoIds);
            context.sendBroadcast(intent);
            manager.notifyAppWidgetViewDataChanged(todoIds, R.id.list_tasks);
        }

        int[] musicIds = manager.getAppWidgetIds(new ComponentName(context, MusicWidgetProvider.class));
        if (musicIds.length > 0) {
            Intent intent = new Intent(context, MusicWidgetProvider.class);
            intent.setAction(AppWidgetManager.ACTION_APPWIDGET_UPDATE);
            intent.putExtra(AppWidgetManager.EXTRA_APPWIDGET_IDS, musicIds);
            context.sendBroadcast(intent);
        }

        int[] clockIds = manager.getAppWidgetIds(new ComponentName(context, ClockAlarmWidgetProvider.class));
        if (clockIds.length > 0) {
            Intent intent = new Intent(context, ClockAlarmWidgetProvider.class);
            intent.setAction(AppWidgetManager.ACTION_APPWIDGET_UPDATE);
            intent.putExtra(AppWidgetManager.EXTRA_APPWIDGET_IDS, clockIds);
            context.sendBroadcast(intent);
        }

        int[] timerIds = manager.getAppWidgetIds(new ComponentName(context, FocusTimerWidgetProvider.class));
        if (timerIds.length > 0) {
            Intent intent = new Intent(context, FocusTimerWidgetProvider.class);
            intent.setAction(AppWidgetManager.ACTION_APPWIDGET_UPDATE);
            intent.putExtra(AppWidgetManager.EXTRA_APPWIDGET_IDS, timerIds);
            context.sendBroadcast(intent);
        }

        int[] noteIds = manager.getAppWidgetIds(new ComponentName(context, NotesWidgetProvider.class));
        if (noteIds.length > 0) {
            Intent intent = new Intent(context, NotesWidgetProvider.class);
            intent.setAction(AppWidgetManager.ACTION_APPWIDGET_UPDATE);
            intent.putExtra(AppWidgetManager.EXTRA_APPWIDGET_IDS, noteIds);
            context.sendBroadcast(intent);
        }

        int[] habitIds = manager.getAppWidgetIds(new ComponentName(context, HabitsWidgetProvider.class));
        if (habitIds.length > 0) {
            Intent intent = new Intent(context, HabitsWidgetProvider.class);
            intent.setAction(AppWidgetManager.ACTION_APPWIDGET_UPDATE);
            intent.putExtra(AppWidgetManager.EXTRA_APPWIDGET_IDS, habitIds);
            context.sendBroadcast(intent);
            manager.notifyAppWidgetViewDataChanged(habitIds, R.id.list_habits);
        }

        int[] dashIds = manager.getAppWidgetIds(new ComponentName(context, DashboardWidgetProvider.class));
        if (dashIds.length > 0) {
            Intent intent = new Intent(context, DashboardWidgetProvider.class);
            intent.setAction(AppWidgetManager.ACTION_APPWIDGET_UPDATE);
            intent.putExtra(AppWidgetManager.EXTRA_APPWIDGET_IDS, dashIds);
            context.sendBroadcast(intent);
        }
    }
}
