package com.vibeflow.ui.todo;

import android.app.DatePickerDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.vibeflow.data.TaskRepository;
import com.vibeflow.data.entity.SubtaskModel;
import com.vibeflow.data.entity.TaskEntity;
import com.vibeflow.databinding.BottomSheetAddTaskBinding;
import com.vibeflow.ui.components.GlassBottomSheet;
import org.json.JSONArray;
import org.json.JSONObject;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

public class AddTaskBottomSheet extends GlassBottomSheet {

    private BottomSheetAddTaskBinding binding;
    private long selectedDueDate = System.currentTimeMillis();
    private final List<SubtaskModel> subtasks = new ArrayList<>();
    private OnTaskAddedListener listener;

    public interface OnTaskAddedListener {
        void onTaskAdded();
    }

    public void setListener(OnTaskAddedListener listener) {
        this.listener = listener;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = BottomSheetAddTaskBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Context context = requireContext();

        // Priority Spinner
        ArrayAdapter<String> priorityAdapter = new ArrayAdapter<>(
                context,
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Low", "Medium", "High", "Critical"}
        );
        binding.spinnerPriority.setAdapter(priorityAdapter);
        binding.spinnerPriority.setSelection(1); // Default Medium

        // Category Spinner
        ArrayAdapter<String> categoryAdapter = new ArrayAdapter<>(
                context,
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Personal", "Work", "Study", "Shopping", "Health", "Other"}
        );
        binding.spinnerCategory.setAdapter(categoryAdapter);

        // Repeat Schedule Spinner
        ArrayAdapter<String> repeatAdapter = new ArrayAdapter<>(
                context,
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{"None", "Daily", "Weekly", "Monthly", "Yearly"}
        );
        binding.spinnerRepeat.setAdapter(repeatAdapter);

        // Date Picker Button
        binding.btnPickDate.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            new DatePickerDialog(context, (view1, year, month, dayOfMonth) -> {
                c.set(year, month, dayOfMonth);
                selectedDueDate = c.getTimeInMillis();
                SimpleDateFormat sdf = new SimpleDateFormat("MMM d, yyyy", Locale.getDefault());
                binding.btnPickDate.setText(sdf.format(c.getTime()));
            }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
        });

        // Add Subtask
        binding.btnAddSubtask.setOnClickListener(v -> {
            String title = binding.editSubtaskInput.getText() != null ? binding.editSubtaskInput.getText().toString().trim() : "";
            if (!title.isEmpty()) {
                subtasks.add(new SubtaskModel(UUID.randomUUID().toString(), title, false));
                binding.editSubtaskInput.setText("");
                renderSubtasks();
            }
        });

        // Save Task
        binding.buttonSaveTask.setOnClickListener(v -> {
            String title = binding.editTaskTitle.getText() != null ? binding.editTaskTitle.getText().toString().trim() : "";
            String desc = binding.editTaskDesc.getText() != null ? binding.editTaskDesc.getText().toString().trim() : "";

            if (title.isEmpty()) {
                binding.editTaskTitle.setError("Title required");
                return;
            }

            TaskEntity task = new TaskEntity(
                    title,
                    desc,
                    binding.spinnerPriority.getSelectedItemPosition(),
                    selectedDueDate,
                    System.currentTimeMillis()
            );

            task.category = (String) binding.spinnerCategory.getSelectedItem();
            task.repeatSchedule = (String) binding.spinnerRepeat.getSelectedItem();
            task.subtasksJson = serializeSubtasks(subtasks);

            TaskRepository repository = new TaskRepository(context);
            repository.insert(task, () -> {
                TaskReminderManager.scheduleTaskAlarm(context, task);
                if (getActivity() != null) {
                    getActivity().runOnUiThread(() -> {
                        Toast.makeText(context, "Task Saved!", Toast.LENGTH_SHORT).show();
                        if (listener != null) listener.onTaskAdded();
                        dismiss();
                    });
                }
            });
        });
    }

    private void renderSubtasks() {
        if (binding == null) return;
        binding.containerSubtaskList.removeAllViews();

        for (SubtaskModel subtask : subtasks) {
            CheckBox cb = new CheckBox(requireContext());
            cb.setText(subtask.title);
            cb.setChecked(subtask.isCompleted);
            cb.setOnCheckedChangeListener((buttonView, isChecked) -> subtask.isCompleted = isChecked);
            binding.containerSubtaskList.addView(cb);
        }
    }

    private String serializeSubtasks(List<SubtaskModel> list) {
        JSONArray array = new JSONArray();
        for (SubtaskModel sub : list) {
            try {
                JSONObject obj = new JSONObject();
                obj.put("id", sub.id);
                obj.put("title", sub.title);
                obj.put("isCompleted", sub.isCompleted);
                array.put(obj);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return array.toString();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
