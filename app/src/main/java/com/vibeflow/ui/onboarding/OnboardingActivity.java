package com.vibeflow.ui.onboarding;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.vibeflow.MainActivity;
import com.vibeflow.R;
import com.vibeflow.permissions.PermissionRepository;
import com.vibeflow.themes.ThemeManager;

public class OnboardingActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private Button btnBack, btnNext, btnSkip;
    private TextView textIndicator;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        ThemeManager.applyThemeToActivity(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);

        viewPager = findViewById(R.id.view_pager_onboarding);
        btnBack = findViewById(R.id.btn_onboarding_back);
        btnNext = findViewById(R.id.btn_onboarding_next);
        btnSkip = findViewById(R.id.btn_onboarding_skip);
        textIndicator = findViewById(R.id.text_page_indicator);

        OnboardingPagerAdapter adapter = new OnboardingPagerAdapter(this);
        if (viewPager != null) {
            viewPager.setAdapter(adapter);
            viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
                @Override
                public void onPageSelected(int position) {
                    updateNavigationUI(position);
                }
            });
        }

        if (btnBack != null) {
            btnBack.setOnClickListener(v -> {
                if (viewPager != null && viewPager.getCurrentItem() > 0) {
                    viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
                }
            });
        }

        if (btnNext != null) {
            btnNext.setOnClickListener(v -> {
                if (viewPager != null) {
                    int current = viewPager.getCurrentItem();
                    if (current < 4) {
                        viewPager.setCurrentItem(current + 1);
                    } else {
                        finishOnboarding();
                    }
                }
            });
        }

        if (btnSkip != null) {
            btnSkip.setOnClickListener(v -> finishOnboarding());
        }

        updateNavigationUI(0);
    }

    private void updateNavigationUI(int position) {
        if (textIndicator != null) {
            textIndicator.setText("Step " + (position + 1) + " of 5");
        }

        if (btnBack != null) {
            btnBack.setVisibility(position == 0 ? View.INVISIBLE : View.VISIBLE);
        }

        if (btnNext != null) {
            btnNext.setText(position == 4 ? "Finish" : "Next");
        }
    }

    private void finishOnboarding() {
        PermissionRepository.setCompletedOnboarding(this, true);
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
        finish();
    }

    private static class OnboardingPagerAdapter extends FragmentStateAdapter {
        public OnboardingPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        @NonNull
        @Override
        public Fragment createFragment(int position) {
            switch (position) {
                case 0: return new WelcomeFragment();
                case 1: return new DiscoverFragment();
                case 2: return new PersonalizationFragment();
                case 3: return new PermissionGuideFragment();
                case 4:
                default:
                    return new CompleteSetupFragment();
            }
        }

        @Override
        public int getItemCount() {
            return 5;
        }
    }
}
