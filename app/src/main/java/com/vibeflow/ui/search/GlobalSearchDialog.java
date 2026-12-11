package com.vibeflow.ui.search;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.vibeflow.data.database.AppDatabase;
import com.vibeflow.data.entity.HabitEntity;
import com.vibeflow.data.entity.JournalEntity;
import com.vibeflow.data.entity.StickyNoteEntity;
import com.vibeflow.data.entity.TaskEntity;
import com.vibeflow.databinding.DialogGlobalSearchBinding;
import java.util.List;
import java.util.concurrent.Executors;

public class GlobalSearchDialog extends BottomSheetDialogFragment {

    private DialogGlobalSearchBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = DialogGlobalSearchBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.editGlobalSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                performSearch(s != null ? s.toString().trim() : "");
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void performSearch(String query) {
        if (query.isEmpty()) {
            binding.textSearchResults.setText("Type keywords above to search across all workspaces...");
            return;
        }

        Executors.newSingleThreadExecutor().execute(() -> {
            try {
                AppDatabase db = AppDatabase.getDatabase(requireContext());
                List<TaskEntity> tasks = db.taskDao().getAllTasksSync();
                List<StickyNoteEntity> notes = db.stickyNoteDao().getAllNotesSync();
                List<HabitEntity> habits = db.habitDao().getAllHabitsSync();
                List<JournalEntity> journalEntries = db.journalDao().getAllEntriesSync();

                StringBuilder sb = new StringBuilder("Search Results:\n\n");
                int matches = 0;

                String lower = query.toLowerCase();

                if (tasks != null) {
                    for (TaskEntity task : tasks) {
                        if (task.title != null && task.title.toLowerCase().contains(lower)) {
                            sb.append("✅ Task: ").append(task.title).append("\n");
                            matches++;
                        }
                    }
                }

                if (notes != null) {
                    for (StickyNoteEntity note : notes) {
                        if (note.content != null && note.content.toLowerCase().contains(lower)) {
                            sb.append("📌 Note: ").append(note.content).append("\n");
                            matches++;
                        }
                    }
                }

                if (habits != null) {
                    for (HabitEntity habit : habits) {
                        if (habit.title != null && habit.title.toLowerCase().contains(lower)) {
                            sb.append("🔥 Habit: ").append(habit.title).append("\n");
                            matches++;
                        }
                    }
                }

                if (journalEntries != null) {
                    for (JournalEntity entry : journalEntries) {
                        if (entry.title != null && entry.title.toLowerCase().contains(lower)) {
                            sb.append("📖 Journal: ").append(entry.title).append("\n");
                            matches++;
                        }
                    }
                }

                if (matches == 0) {
                    sb.append("No results found for '").append(query).append("'.");
                }

                requireActivity().runOnUiThread(() -> {
                    if (binding != null) {
                        binding.textSearchResults.setText(sb.toString());
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}