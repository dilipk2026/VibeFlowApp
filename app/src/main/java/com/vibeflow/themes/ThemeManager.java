package com.vibeflow.themes;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import com.vibeflow.R;
import java.util.Calendar;

public class ThemeManager {
    private static final String PREFS_NAME = "vibeflow_themes_prefs";
    public static final String KEY_GLOBAL_THEME_KEY = "key_global_theme_name";
    public static final String KEY_GLOBAL_THEME = "key_global_theme_res_id";
    public static final String KEY_SCHEDULED_THEME_ENABLED = "key_scheduled_theme_enabled";

    public static int getGlobalThemeResId(Context context) {
        ThemeConfig config = getGlobalThemeConfig(context);
        return config.getStyleResId();
    }

    public static ThemeConfig getGlobalThemeConfig(Context context) {
        if (context == null) return ThemeRepository.getThemeById("midnight_purple");

        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        boolean scheduled = prefs.getBoolean(KEY_SCHEDULED_THEME_ENABLED, false);

        if (scheduled) {
            Calendar calendar = Calendar.getInstance();
            int hour = calendar.get(Calendar.HOUR_OF_DAY);
            if (hour >= 8 && hour < 20) {
                return ThemeRepository.getThemeById("classic_light"); // Day theme
            } else {
                return ThemeRepository.getThemeById("midnight_purple"); // Night theme
            }
        }

        String themeKey = prefs.getString(KEY_GLOBAL_THEME_KEY, "midnight_purple");
        return ThemeRepository.getThemeById(themeKey);
    }

    public static void setGlobalThemeResId(Context context, int themeResId) {
        String key = getKeyFromThemeResId(themeResId);
        setGlobalThemeKey(context, key);
    }

    public static void setGlobalThemeKey(Context context, String themeKey) {
        if (context == null || themeKey == null) return;
        ThemeConfig config = ThemeRepository.getThemeById(themeKey);

        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .edit()
                .putString(KEY_GLOBAL_THEME_KEY, config.getId())
                .putInt(KEY_GLOBAL_THEME, config.getStyleResId())
                .apply();

        ThemeApplier.notifyWidgetsThemeChanged(context);
    }

    public static void setScheduledThemeEnabled(Context context, boolean enabled) {
        if (context == null) return;
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .edit()
                .putBoolean(KEY_SCHEDULED_THEME_ENABLED, enabled)
                .apply();
        ThemeApplier.notifyWidgetsThemeChanged(context);
    }

    public static boolean isScheduledThemeEnabled(Context context) {
        if (context == null) return false;
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .getBoolean(KEY_SCHEDULED_THEME_ENABLED, false);
    }

    public static void applyThemeToActivity(Activity activity) {
        if (activity == null) return;
        ThemeConfig config = getGlobalThemeConfig(activity);
        ThemeApplier.applyThemeToActivity(activity, config);
    }

    public static int getThemeResIdFromKey(String key) {
        return ThemeRepository.getThemeById(key).getStyleResId();
    }

    public static String getKeyFromThemeResId(int resId) {
        for (ThemeConfig config : ThemeRepository.getAllThemes()) {
            if (config.getStyleResId() == resId) {
                return config.getId();
            }
        }
        return "midnight_purple";
    }
}
