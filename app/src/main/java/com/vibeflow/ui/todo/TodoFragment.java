package com.vibeflow.ui.todo;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.snackbar.Snackbar;
import com.vibeflow.R;
import com.vibeflow.data.entity.TaskEntity;
import com.vibeflow.databinding.FragmentTodoBinding;
import com.vibeflow.ui.drawing.DrawingDialog;
import com.vibeflow.ui.notes.StickyNotesDialog;
import com.vibeflow.ui.todo.adapter.TaskAdapter;
import com.vibeflow.ui.todo.viewmodel.TodoViewModel;

public class TodoFragment extends Fragment {

    private FragmentTodoBinding binding;
    private TodoViewModel viewModel;
    private TaskAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentTodoBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(requireActivity()).get(TodoViewModel.class);

        adapter = new TaskAdapter(new TaskAdapter.OnTaskClickListener() {
            @Override
            public void onTaskCheckChanged(TaskEntity task, boolean isChecked) {
                task.isCompleted = isChecked;
                viewModel.update(task);
            }

            @Override
            public void onTaskClicked(TaskEntity task) {
                Toast.makeText(getContext(), "Clicked: " + task.title, Toast.LENGTH_SHORT).show();
            }
        });

        binding.recyclerTasks.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.recyclerTasks.setAdapter(adapter);

        // Swipe to Delete with Snackbar UNDO
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT | ItemTouchHelper.RIGHT) {
            @Override
            public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder target) {
                return false;
            }

            @Override
            public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
                int position = viewHolder.getBindingAdapterPosition();
                TaskEntity deletedTask = adapter.getTaskAt(position);

                if (deletedTask != null) {
                    viewModel.delete(deletedTask);

                    Snackbar.make(binding.getRoot(), "Task deleted", Snackbar.LENGTH_LONG)
                            .setAction("UNDO", v -> viewModel.insert(deletedTask))
                            .show();
                }
            }
        });
        itemTouchHelper.attachToRecyclerView(binding.recyclerTasks);

        viewModel.getPendingTasks().observe(getViewLifecycleOwner(), tasks -> adapter.setTasks(tasks));

        binding.editSearchTasks.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (adapter != null) {
                    adapter.filter(s != null ? s.toString() : "");
                }
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        // Priority Filter Chips
        binding.chipGroupPriority.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (adapter == null || checkedIds.isEmpty()) return;
            int checkedId = checkedIds.get(0);
            if (checkedId == R.id.chip_low) adapter.filterByPriority(0);
            else if (checkedId == R.id.chip_medium) adapter.filterByPriority(1);
            else if (checkedId == R.id.chip_high) adapter.filterByPriority(2);
            else if (checkedId == R.id.chip_urgent) adapter.filterByPriority(3);
            else adapter.filterByPriority(-1);
        });

        // Sticky Notes Board Launcher
        binding.cardStickyNotes.setOnClickListener(v -> {
            StickyNotesDialog notesDialog = new StickyNotesDialog();
            notesDialog.show(getParentFragmentManager(), "StickyNotesDialog");
        });

        // VibeDraw Sketch Pad Launcher
        binding.cardVibedraw.setOnClickListener(v -> {
            DrawingDialog drawingDialog = new DrawingDialog();
            drawingDialog.show(getParentFragmentManager(), "DrawingDialog");
        });

        binding.fabAddTask.setOnClickListener(v -> {
            AddTaskBottomSheet bottomSheet = new AddTaskBottomSheet();
            bottomSheet.show(getParentFragmentManager(), "AddTaskBottomSheet");
        });

        View.OnClickListener openFocusTimer = v -> {
            FocusTimerDialog dialog = new FocusTimerDialog();
            dialog.show(getParentFragmentManager(), "FocusTimerDialog");
        };

        binding.btnOpenFocusTimer.setOnClickListener(openFocusTimer);
        binding.cardFocusTimer.setOnClickListener(openFocusTimer);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}