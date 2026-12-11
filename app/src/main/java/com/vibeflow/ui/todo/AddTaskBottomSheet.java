package com.vibeflow.ui.todo;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.vibeflow.data.entity.TaskEntity;
import com.vibeflow.databinding.BottomSheetAddTaskBinding;
import com.vibeflow.ui.todo.viewmodel.TodoViewModel;
import java.util.Calendar;

public class AddTaskBottomSheet extends BottomSheetDialogFragment {

    private BottomSheetAddTaskBinding binding;
    private TodoViewModel viewModel;
    private long selectedDate = 0;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = BottomSheetAddTaskBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(requireActivity()).get(TodoViewModel.class);

        ArrayAdapter<String> priorityAdapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Low", "Medium", "High", "Urgent"}
        );
        binding.spinnerPriority.setAdapter(priorityAdapter);
        binding.spinnerPriority.setSelection(1); // default Medium

        binding.btnPickDate.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            new DatePickerDialog(requireContext(), (view1, year, month, dayOfMonth) -> {
                c.set(year, month, dayOfMonth);
                selectedDate = c.getTimeInMillis();
                binding.btnPickDate.setText(dayOfMonth + "/" + (month + 1) + "/" + year);
            }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
        });

        binding.buttonSaveTask.setOnClickListener(v -> {
            String title = binding.editTaskTitle.getText() != null ? binding.editTaskTitle.getText().toString().trim() : "";
            String desc = binding.editTaskDesc.getText() != null ? binding.editTaskDesc.getText().toString().trim() : "";
            int priority = binding.spinnerPriority.getSelectedItemPosition();

            if (title.isEmpty()) {
                binding.editTaskTitle.setError("Title required");
                return;
            }

            if (selectedDate == 0) {
                selectedDate = System.currentTimeMillis();
            }

            TaskEntity task = new TaskEntity(title, desc, priority, selectedDate, System.currentTimeMillis());
            viewModel.insert(task);
            dismiss();
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}