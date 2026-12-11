package com.vibeflow.themes;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import com.vibeflow.R;

public class ThemeManager {
    private static final String PREFS_NAME = "vibeflow_themes_prefs";
    public static final String KEY_GLOBAL_THEME_KEY = "key_global_theme_name";
    public static final String KEY_GLOBAL_THEME = "key_global_theme_res_id";

    public static int getGlobalThemeResId(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        String themeKey = prefs.getString(KEY_GLOBAL_THEME_KEY, null);
        int resId;
        if (themeKey != null) {
            resId = getThemeResIdFromKey(themeKey);
        } else {
            resId = R.style.Theme_VibeFlow_MidnightPurple;
        }

        try {
            context.getResources().getResourceName(resId);
            return resId;
        } catch (Exception e) {
            return R.style.Theme_VibeFlow_MidnightPurple;
        }
    }

    public static void setGlobalThemeResId(Context context, int themeResId) {
        String key = getKeyFromThemeResId(themeResId);
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .edit()
                .putString(KEY_GLOBAL_THEME_KEY, key)
                .putInt(KEY_GLOBAL_THEME, themeResId)
                .apply();
    }

    public static void applyThemeToActivity(Activity activity) {
        int themeResId = getGlobalThemeResId(activity);
        activity.setTheme(themeResId);
    }

    public static int getThemeResIdFromKey(String key) {
        if (key == null) return R.style.Theme_VibeFlow_MidnightPurple;
        switch (key) {
            case "ocean_blue": return R.style.Theme_VibeFlow_OceanBlue;
            case "sunset_glow": return R.style.Theme_VibeFlow_SunsetGlow;
            case "emerald_forest": return R.style.Theme_VibeFlow_EmeraldForest;
            case "rose_gold": return R.style.Theme_VibeFlow_RoseGold;
            case "cyber_neon": return R.style.Theme_VibeFlow_CyberNeon;
            case "arctic_glass": return R.style.Theme_VibeFlow_ArcticGlass;
            case "amoled": return R.style.Theme_VibeFlow_Amoled;
            case "classic_light": return R.style.Theme_VibeFlow_ClassicLight;
            case "classic_dark": return R.style.Theme_VibeFlow_ClassicDark;
            case "midnight_purple":
            default:
                return R.style.Theme_VibeFlow_MidnightPurple;
        }
    }

    public static String getKeyFromThemeResId(int resId) {
        if (resId == R.style.Theme_VibeFlow_OceanBlue) return "ocean_blue";
        if (resId == R.style.Theme_VibeFlow_SunsetGlow) return "sunset_glow";
        if (resId == R.style.Theme_VibeFlow_EmeraldForest) return "emerald_forest";
        if (resId == R.style.Theme_VibeFlow_RoseGold) return "rose_gold";
        if (resId == R.style.Theme_VibeFlow_CyberNeon) return "cyber_neon";
        if (resId == R.style.Theme_VibeFlow_ArcticGlass) return "arctic_glass";
        if (resId == R.style.Theme_VibeFlow_Amoled) return "amoled";
        if (resId == R.style.Theme_VibeFlow_ClassicLight) return "classic_light";
        if (resId == R.style.Theme_VibeFlow_ClassicDark) return "classic_dark";
        return "midnight_purple";
    }
}
