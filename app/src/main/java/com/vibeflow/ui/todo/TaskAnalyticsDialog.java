package com.vibeflow.ui.todo;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.vibeflow.data.TaskRepository;
import com.vibeflow.data.entity.TaskEntity;
import com.vibeflow.databinding.DialogTaskAnalyticsBinding;
import com.vibeflow.ui.components.GlassBottomSheet;
import java.util.List;
import java.util.concurrent.Executors;

public class TaskAnalyticsDialog extends GlassBottomSheet {

    private DialogTaskAnalyticsBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = DialogTaskAnalyticsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.btnCloseAnalytics.setOnClickListener(v -> dismiss());

        Executors.newSingleThreadExecutor().execute(() -> {
            TaskRepository repo = new TaskRepository(requireContext());
            List<TaskEntity> tasks = repo.getAllTasksSync();
            TaskAnalyticsManager.TaskStats stats = TaskAnalyticsManager.calculateStats(tasks);

            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    if (binding == null) return;
                    binding.textAnalyticsCompletionRate.setText("Completion Rate: " + stats.completionPercentage + "%");
                    binding.textAnalyticsCounts.setText(
                            "Total: " + stats.totalTasks + " | Completed: " + stats.completedTasks +
                            " | Pending: " + stats.pendingTasks + " | Overdue: " + stats.overdueTasks
                    );
                    binding.textAnalyticsHighPriority.setText("High Priority Tasks: " + stats.highPriorityTasks);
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
