package com.vibeflow.ui.splash;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.vibeflow.MainActivity;
import com.vibeflow.R;
import com.vibeflow.permissions.PermissionRepository;
import com.vibeflow.themes.ThemeManager;
import com.vibeflow.ui.components.AnimatedIconView;
import com.vibeflow.ui.components.AnimatedProgressRing;
import com.vibeflow.ui.onboarding.OnboardingActivity;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        ThemeManager.applyThemeToActivity(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        AnimatedIconView logoView = findViewById(R.id.img_splash_logo);
        AnimatedProgressRing ringView = findViewById(R.id.progress_splash);

        if (logoView != null) {
            logoView.startPulse();
        }

        if (ringView != null) {
            ringView.setProgressAnimated(100f);
        }

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            Intent intent;
            if (PermissionRepository.hasCompletedOnboarding(this)) {
                intent = new Intent(SplashActivity.this, MainActivity.class);
            } else {
                intent = new Intent(SplashActivity.this, OnboardingActivity.class);
            }
            startActivity(intent);
            finish();
        }, 1800);
    }
}
