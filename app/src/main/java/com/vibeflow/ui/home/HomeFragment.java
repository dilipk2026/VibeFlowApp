package com.vibeflow.ui.home;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.vibeflow.R;
import com.vibeflow.data.database.AppDatabase;
import com.vibeflow.data.entity.TaskEntity;
import com.vibeflow.databinding.FragmentHomeBinding;
import com.vibeflow.ui.journal.JournalDialog;
import com.vibeflow.ui.notes.StickyNotesDialog;
import com.vibeflow.ui.todo.AddTaskBottomSheet;
import com.vibeflow.ui.todo.adapter.TaskAdapter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executors;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;
    private TaskAdapter taskAdapter;
    private static final String PREFS_DASH = "vibeflow_dashboard_prefs";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        setupHeaderGreeting();
        setupQuickActions();
        setupTaskList();
        applyCustomizationPrefs();
        loadRoomData();
    }

    private void setupHeaderGreeting() {
        Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        String greeting;
        if (hour >= 5 && hour < 12) {
            greeting = "Good Morning, Flow Master! 👋";
        } else if (hour >= 12 && hour < 18) {
            greeting = "Good Afternoon, Flow Master! ☀️";
        } else {
            greeting = "Good Evening, Flow Master! 🌙";
        }
        binding.textHomeGreeting.setText(greeting);

        SimpleDateFormat sdf = new SimpleDateFormat("EEEE, MMMM d", Locale.getDefault());
        binding.textHomeDate.setText(sdf.format(new Date()));

        binding.btnHomeCustomize.setOnClickListener(v -> {
            DashboardCustomizerDialog dialog = new DashboardCustomizerDialog();
            dialog.setListener(this::applyCustomizationPrefs);
            dialog.show(getChildFragmentManager(), "DashboardCustomizer");
        });

        binding.btnHomeSettings.setOnClickListener(v ->
                NavHostFragment.findNavController(this).navigate(R.id.navigation_settings));
    }

    private void setupQuickActions() {
        binding.btnActionAddTask.setOnClickListener(v -> {
            AddTaskBottomSheet bottomSheet = new AddTaskBottomSheet();
            bottomSheet.show(getChildFragmentManager(), "AddTaskHome");
        });

        binding.btnActionMusic.setOnClickListener(v ->
                NavHostFragment.findNavController(this).navigate(R.id.navigation_music));

        binding.btnActionFocus.setOnClickListener(v ->
                NavHostFragment.findNavController(this).navigate(R.id.navigation_focus));

        binding.btnActionNote.setOnClickListener(v -> {
            StickyNotesDialog dialog = new StickyNotesDialog();
            dialog.show(getChildFragmentManager(), "StickyNotesHome");
        });

        binding.btnActionJournal.setOnClickListener(v -> {
            JournalDialog dialog = new JournalDialog();
            dialog.show(getChildFragmentManager(), "JournalHome");
        });

        binding.btnHomeViewAllTasks.setOnClickListener(v ->
                NavHostFragment.findNavController(this).navigate(R.id.navigation_todo));
    }

    private void setupTaskList() {
        taskAdapter = new TaskAdapter(new TaskAdapter.OnTaskClickListener() {
            @Override
            public void onTaskCheckChanged(TaskEntity task, boolean isChecked) {
                Executors.newSingleThreadExecutor().execute(() -> {
                    task.isCompleted = isChecked;
                    AppDatabase.getDatabase(requireContext()).taskDao().update(task);
                    requireActivity().runOnUiThread(() -> loadRoomData());
                });
            }

            @Override
            public void onTaskClicked(TaskEntity task) {}
        });

        binding.recyclerHomeTasks.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerHomeTasks.setAdapter(taskAdapter);
    }

    private void applyCustomizationPrefs() {
        if (getContext() == null || binding == null) return;
        SharedPreferences prefs = requireContext().getSharedPreferences(PREFS_DASH, Context.MODE_PRIVATE);

        boolean showKpi = prefs.getBoolean("show_kpi", true);
        boolean showHeatmap = prefs.getBoolean("show_heatmap", true);

        binding.containerKpiSection.setVisibility(showKpi ? View.VISIBLE : View.GONE);
        binding.heatmapHomeHabits.setVisibility(showHeatmap ? View.VISIBLE : View.GONE);
    }

    private void loadRoomData() {
        if (getContext() == null || binding == null) return;
        Executors.newSingleThreadExecutor().execute(() -> {
            AppDatabase db = AppDatabase.getDatabase(requireContext());
            List<TaskEntity> allTasks = db.taskDao().getAllTasksSync();

            int pendingCount = 0;
            int completedCount = 0;
            List<TaskEntity> pendingTasks = new ArrayList<>();

            for (TaskEntity t : allTasks) {
                if (t.isCompleted) {
                    completedCount++;
                } else {
                    pendingCount++;
                    pendingTasks.add(t);
                }
            }

            final int pCount = pendingCount;
            final int cCount = completedCount;
            final List<TaskEntity> pTasks = pendingTasks;

            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    if (binding == null) return;
                    binding.textKpiTasks.setText(pCount + " Tasks");
                    binding.textKpiCompleted.setText(cCount + " Done");

                    if (pTasks.isEmpty()) {
                        binding.recyclerHomeTasks.setVisibility(View.GONE);
                        binding.emptyHomeTasks.setVisibility(View.VISIBLE);
                        binding.emptyHomeTasks.setEmptyState(
                                R.drawable.ic_todo_workspace,
                                "No Pending Tasks Today",
                                "All priority tasks are completed! High five! 🎉"
                        );
                    } else {
                        binding.recyclerHomeTasks.setVisibility(View.VISIBLE);
                        binding.emptyHomeTasks.setVisibility(View.GONE);
                        taskAdapter.setTasks(pTasks);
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
