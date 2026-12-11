package com.vibeflow.ui.components;

import android.os.Bundle;
import android.widget.Button;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.vibeflow.R;
import com.vibeflow.themes.ThemeManager;

public class ThemePreviewActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        ThemeManager.applyThemeToActivity(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_theme_preview);

        AnimatedProgressRing ring = findViewById(R.id.ring_demo);
        if (ring != null) {
            ring.setProgressAnimated(85f);
        }

        AnimatedIconView icon = findViewById(R.id.icon_demo);
        if (icon != null) {
            icon.startPulse();
        }

        GlassButton btnGlass = findViewById(R.id.btn_demo_glass);
        if (btnGlass != null) {
            btnGlass.setOnClickListener(v -> GlassDialog.createGlassDialog(
                    this,
                    "Neo-Glass Dialog Test",
                    "This is a glassmorphic dialog with translucent surface and custom action buttons.",
                    "Awesome",
                    null
            ).show());
        }
    }
}
