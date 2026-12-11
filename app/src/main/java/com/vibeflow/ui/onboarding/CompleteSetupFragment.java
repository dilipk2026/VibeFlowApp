package com.vibeflow.ui.onboarding;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.vibeflow.MainActivity;
import com.vibeflow.R;
import com.vibeflow.permissions.PermissionRepository;
import com.vibeflow.themes.ThemeConfig;
import com.vibeflow.themes.ThemeManager;

public class CompleteSetupFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_complete_setup, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        TextView textTheme = view.findViewById(R.id.text_summary_theme);
        Button btnFinish = view.findViewById(R.id.btn_finish_setup);

        ThemeConfig config = ThemeManager.getGlobalThemeConfig(requireContext());
        if (textTheme != null) {
            textTheme.setText("• Selected Theme: " + config.getDisplayName());
        }

        if (btnFinish != null) {
            btnFinish.setOnClickListener(v -> {
                PermissionRepository.setCompletedOnboarding(requireContext(), true);
                Intent intent = new Intent(requireContext(), MainActivity.class);
                startActivity(intent);
                if (getActivity() != null) {
                    getActivity().finish();
                }
            });
        }
    }
}
