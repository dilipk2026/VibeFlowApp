package com.vibeflow.ui.todo;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.vibeflow.data.TaskRepository;
import com.vibeflow.data.entity.SubtaskModel;
import com.vibeflow.data.entity.TaskEntity;
import com.vibeflow.databinding.DialogTaskDetailBinding;
import com.vibeflow.ui.components.GlassBottomSheet;
import org.json.JSONArray;
import org.json.JSONObject;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class TaskDetailDialog extends GlassBottomSheet {

    private DialogTaskDetailBinding binding;
    private TaskEntity task;
    private Runnable onTaskUpdated;

    public static TaskDetailDialog newInstance(TaskEntity task, Runnable onTaskUpdated) {
        TaskDetailDialog dialog = new TaskDetailDialog();
        dialog.task = task;
        dialog.onTaskUpdated = onTaskUpdated;
        return dialog;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = DialogTaskDetailBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        if (task == null) return;

        Context context = requireContext();
        binding.detailTaskTitle.setText(task.title);
        binding.detailTaskCategory.setText("Category: " + (task.category != null ? task.category : "Personal"));
        binding.detailTaskDesc.setText(task.description != null && !task.description.isEmpty() ? task.description : "No description provided.");

        SimpleDateFormat sdf = new SimpleDateFormat("MMM d, yyyy - hh:mm a", Locale.getDefault());
        binding.detailTaskDue.setText("Due: " + (task.dueDate > 0 ? sdf.format(new Date(task.dueDate)) : "No Due Date"));

        renderSubtasks(context);

        binding.btnDetailDelete.setOnClickListener(v -> {
            TaskRepository repo = new TaskRepository(context);
            repo.delete(task, () -> {
                TaskReminderManager.cancelTaskAlarm(context, task.id);
                if (getActivity() != null) {
                    getActivity().runOnUiThread(() -> {
                        Toast.makeText(context, "Task Deleted", Toast.LENGTH_SHORT).show();
                        if (onTaskUpdated != null) onTaskUpdated.run();
                        dismiss();
                    });
                }
            });
        });

        binding.btnDetailClose.setOnClickListener(v -> dismiss());
    }

    private void renderSubtasks(Context context) {
        if (binding == null || task.subtasksJson == null) return;
        List<SubtaskModel> subtasks = parseSubtasks(task.subtasksJson);

        binding.detailSubtasksContainer.removeAllViews();
        for (SubtaskModel sub : subtasks) {
            CheckBox cb = new CheckBox(context);
            cb.setText(sub.title);
            cb.setChecked(sub.isCompleted);
            cb.setOnCheckedChangeListener((buttonView, isChecked) -> {
                sub.isCompleted = isChecked;
                task.subtasksJson = serializeSubtasks(subtasks);
                new TaskRepository(context).update(task, null);
            });
            binding.detailSubtasksContainer.addView(cb);
        }
    }

    private List<SubtaskModel> parseSubtasks(String json) {
        List<SubtaskModel> list = new ArrayList<>();
        try {
            JSONArray array = new JSONArray(json);
            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);
                list.add(new SubtaskModel(
                        obj.optString("id"),
                        obj.optString("title"),
                        obj.optBoolean("isCompleted")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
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
