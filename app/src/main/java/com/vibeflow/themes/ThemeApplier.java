package com.vibeflow.themes;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.view.Window;
import android.view.WindowManager;
import com.vibeflow.widget.WidgetUtils;

public class ThemeApplier {

    public static void applyThemeToActivity(Activity activity, ThemeConfig themeConfig) {
        if (activity == null || themeConfig == null) return;

        activity.setTheme(themeConfig.getStyleResId());

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Window window = activity.getWindow();
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            try {
                int statusBarColor = Color.parseColor(themeConfig.getSurfaceColorHex());
                window.setStatusBarColor(statusBarColor);
                window.setNavigationBarColor(statusBarColor);
            } catch (Exception e) {
                // Fallback
            }
        }
    }

    public static void notifyWidgetsThemeChanged(Context context) {
        WidgetUtils.notifyAllWidgetsChanged(context);
    }
}
