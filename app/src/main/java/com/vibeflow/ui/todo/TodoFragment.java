package com.vibeflow.ui.todo;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.vibeflow.R;
import com.vibeflow.data.TaskRepository;
import com.vibeflow.data.entity.TaskEntity;
import com.vibeflow.databinding.FragmentTodoBinding;
import com.vibeflow.ui.todo.adapter.TaskAdapter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;

public class TodoFragment extends Fragment {

    private FragmentTodoBinding binding;
    private TaskAdapter taskAdapter;
    private TaskRepository taskRepository;
    private String currentCategory = "All";
    private String currentQuery = "";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentTodoBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        taskRepository = new TaskRepository(requireContext());
        setupRecyclerView();
        setupCategoryChips();
        setupSearch();
        setupButtons();

        observeTasks();
    }

    private void setupRecyclerView() {
        taskAdapter = new TaskAdapter(new TaskAdapter.OnTaskClickListener() {
            @Override
            public void onTaskCheckChanged(TaskEntity task, boolean isChecked) {
                Executors.newSingleThreadExecutor().execute(() -> {
                    task.isCompleted = isChecked;
                    taskRepository.update(task, null);

                    if (isChecked && !"None".equalsIgnoreCase(task.repeatSchedule)) {
                        TaskEntity nextTask = RecurringTaskManager.createNextOccurrence(task);
                        if (nextTask != null) {
                            taskRepository.insert(nextTask, () -> TaskReminderManager.scheduleTaskAlarm(requireContext(), nextTask));
                        }
                    }
                });
            }

            @Override
            public void onTaskClicked(TaskEntity task) {
                TaskDetailDialog dialog = TaskDetailDialog.newInstance(task, TodoFragment.this::observeTasks);
                dialog.show(getChildFragmentManager(), "TaskDetail");
            }
        });

        binding.recyclerTasks.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerTasks.setAdapter(taskAdapter);
    }

    private void setupCategoryChips() {
        binding.chipGroupCategories.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == binding.chipCatPersonal.getId()) currentCategory = "Personal";
            else if (checkedId == binding.chipCatWork.getId()) currentCategory = "Work";
            else if (checkedId == binding.chipCatStudy.getId()) currentCategory = "Study";
            else if (checkedId == binding.chipCatShopping.getId()) currentCategory = "Shopping";
            else if (checkedId == binding.chipCatHealth.getId()) currentCategory = "Health";
            else currentCategory = "All";

            observeTasks();
        });
    }

    private void setupSearch() {
        binding.editSearchTasks.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                currentQuery = s != null ? s.toString().trim() : "";
                observeTasks();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void setupButtons() {
        binding.btnAddTask.setOnClickListener(v -> {
            AddTaskBottomSheet bottomSheet = new AddTaskBottomSheet();
            bottomSheet.setListener(this::observeTasks);
            bottomSheet.show(getChildFragmentManager(), "AddTaskTodo");
        });

        binding.btnTaskAnalytics.setOnClickListener(v -> {
            TaskAnalyticsDialog dialog = new TaskAnalyticsDialog();
            dialog.show(getChildFragmentManager(), "TaskAnalytics");
        });

        binding.btnTaskCalendar.setOnClickListener(v -> {
            TaskCalendarDialog dialog = new TaskCalendarDialog();
            dialog.show(getChildFragmentManager(), "TaskCalendar");
        });
    }

    private void observeTasks() {
        if (getContext() == null || binding == null) return;

        Executors.newSingleThreadExecutor().execute(() -> {
            List<TaskEntity> baseList;
            if (!currentQuery.isEmpty()) {
                baseList = taskRepository.searchTasksSync(currentQuery);
            } else {
                baseList = taskRepository.getAllTasksSync();
            }

            List<TaskEntity> filtered = new ArrayList<>();
            for (TaskEntity task : baseList) {
                if ("All".equalsIgnoreCase(currentCategory) || currentCategory.equalsIgnoreCase(task.category)) {
                    filtered.add(task);
                }
            }

            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    if (binding == null) return;
                    if (filtered.isEmpty()) {
                        binding.recyclerTasks.setVisibility(View.GONE);
                        binding.emptyTasksView.setVisibility(View.VISIBLE);
                        binding.emptyTasksView.setEmptyState(
                                R.drawable.ic_todo_workspace,
                                "No Tasks Found",
                                "Create a new task to get into your flow."
                        );
                    } else {
                        binding.recyclerTasks.setVisibility(View.VISIBLE);
                        binding.emptyTasksView.setVisibility(View.GONE);
                        taskAdapter.setTasks(filtered);
                    }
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
