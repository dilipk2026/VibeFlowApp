package com.vibeflow.ui.onboarding;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.vibeflow.R;
import com.vibeflow.themes.ThemeManager;

public class PersonalizationFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_personalization, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        RadioGroup radioGroup = view.findViewById(R.id.radio_group_onboarding_theme);

        if (radioGroup != null) {
            radioGroup.setOnCheckedChangeListener((group, checkedId) -> {
                String key = "midnight_purple";
                if (checkedId == R.id.onboard_theme_aurora) key = "aurora";
                else if (checkedId == R.id.onboard_theme_ocean) key = "ocean_blue";
                else if (checkedId == R.id.onboard_theme_sunset) key = "sunset_glow";
                else if (checkedId == R.id.onboard_theme_cyber) key = "cyber_neon";
                else if (checkedId == R.id.onboard_theme_amoled) key = "amoled";
                else if (checkedId == R.id.onboard_theme_light) key = "classic_light";

                ThemeManager.setGlobalThemeKey(requireContext(), key);
            });
        }
    }
}
