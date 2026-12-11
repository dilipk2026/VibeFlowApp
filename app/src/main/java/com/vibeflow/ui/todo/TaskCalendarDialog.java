package com.vibeflow.ui.todo;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.vibeflow.data.TaskRepository;
import com.vibeflow.data.entity.TaskEntity;
import com.vibeflow.databinding.DialogTaskCalendarBinding;
import com.vibeflow.ui.components.GlassBottomSheet;
import com.vibeflow.ui.todo.adapter.TaskAdapter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.Executors;

public class TaskCalendarDialog extends GlassBottomSheet {

    private DialogTaskCalendarBinding binding;
    private TaskAdapter taskAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = DialogTaskCalendarBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        taskAdapter = new TaskAdapter(new TaskAdapter.OnTaskClickListener() {
            @Override
            public void onTaskCheckChanged(TaskEntity task, boolean isChecked) {
                Executors.newSingleThreadExecutor().execute(() -> {
                    task.isCompleted = isChecked;
                    new TaskRepository(requireContext()).update(task, null);
                });
            }

            @Override
            public void onTaskClicked(TaskEntity task) {}
        });

        binding.recyclerCalendarTasks.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerCalendarTasks.setAdapter(taskAdapter);

        binding.calendarViewTasks.setOnDateChangeListener((view1, year, month, dayOfMonth) -> {
            Calendar selected = Calendar.getInstance();
            selected.set(year, month, dayOfMonth, 0, 0, 0);
            loadTasksForDate(selected.getTimeInMillis());
        });

        loadTasksForDate(System.currentTimeMillis());
    }

    private void loadTasksForDate(long selectedMillis) {
        Executors.newSingleThreadExecutor().execute(() -> {
            TaskRepository repo = new TaskRepository(requireContext());
            List<TaskEntity> all = repo.getAllTasksSync();
            List<TaskEntity> matched = new ArrayList<>();

            Calendar cal1 = Calendar.getInstance();
            cal1.setTimeInMillis(selectedMillis);

            Calendar cal2 = Calendar.getInstance();

            for (TaskEntity task : all) {
                if (task.dueDate > 0) {
                    cal2.setTimeInMillis(task.dueDate);
                    if (cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR) &&
                        cal1.get(Calendar.DAY_OF_YEAR) == cal2.get(Calendar.DAY_OF_YEAR)) {
                        matched.add(task);
                    }
                }
            }

            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    if (binding == null) return;
                    taskAdapter.setTasks(matched);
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
