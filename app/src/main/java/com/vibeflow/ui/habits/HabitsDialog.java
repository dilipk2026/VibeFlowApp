package com.vibeflow.ui.habits;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.vibeflow.data.database.AppDatabase;
import com.vibeflow.data.entity.HabitEntity;
import com.vibeflow.databinding.DialogHabitsBinding;
import com.vibeflow.ui.habits.adapter.HabitAdapter;
import java.util.concurrent.Executors;

public class HabitsDialog extends BottomSheetDialogFragment {

    private DialogHabitsBinding binding;
    private HabitAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = DialogHabitsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        adapter = new HabitAdapter(habit -> {
            habit.streakDays += 1;
            habit.isCompletedToday = true;
            Executors.newSingleThreadExecutor().execute(() -> {
                AppDatabase.getDatabase(requireContext()).habitDao().update(habit);
            });
            Toast.makeText(requireContext(), "Habit Checked In! 🔥 " + habit.streakDays + " Days", Toast.LENGTH_SHORT).show();
        });

        binding.recyclerHabits.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerHabits.setAdapter(adapter);

        AppDatabase.getDatabase(requireContext()).habitDao().getAllHabits().observe(getViewLifecycleOwner(), habits -> {
            adapter.setHabits(habits);
        });

        binding.btnSaveHabit.setOnClickListener(v -> {
            String title = binding.editHabitTitle.getText() != null ? binding.editHabitTitle.getText().toString().trim() : "";
            if (title.isEmpty()) {
                binding.editHabitTitle.setError("Habit title required");
                return;
            }

            HabitEntity habit = new HabitEntity(title, 1, System.currentTimeMillis());
            Executors.newSingleThreadExecutor().execute(() -> {
                AppDatabase.getDatabase(requireContext()).habitDao().insert(habit);
            });

            binding.editHabitTitle.setText("");
            Toast.makeText(requireContext(), "Habit Created!", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}