package com.vibeflow.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.vibeflow.data.AnalyticsManager;
import com.vibeflow.databinding.DialogProductivityInsightsBinding;
import java.util.concurrent.Executors;

public class ProductivityInsightsDialog extends BottomSheetDialogFragment {

    private DialogProductivityInsightsBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = DialogProductivityInsightsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Executors.newSingleThreadExecutor().execute(() -> {
            AnalyticsManager.AnalyticsResult result = AnalyticsManager.computeAnalyticsSync(requireContext());
            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    if (binding == null) return;
                    binding.textScoreNumber.setText(result.score + "%");
                    binding.textInsightTasks.setText(result.completedTasks + "/" + result.totalTasks + " Tasks");
                    binding.textInsightStreak.setText("🔥 " + result.maxStreakDays + " Days");
                    binding.textInsightHabits.setText(result.activeHabits + " Active");
                    binding.textAiAdvice.setText(result.aiRecommendation);
                });
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
