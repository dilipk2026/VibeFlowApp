package com.vibeflow.ui.todo.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.vibeflow.R;
import com.vibeflow.data.entity.TaskEntity;
import java.util.ArrayList;
import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    private List<TaskEntity> originalTasks = new ArrayList<>();
    private List<TaskEntity> filteredTasks = new ArrayList<>();
    private final OnTaskClickListener listener;

    public interface OnTaskClickListener {
        void onTaskCheckChanged(TaskEntity task, boolean isChecked);
        void onTaskClicked(TaskEntity task);
    }

    public TaskAdapter(OnTaskClickListener listener) {
        this.listener = listener;
    }

    public void setTasks(List<TaskEntity> tasks) {
        this.originalTasks = tasks != null ? tasks : new ArrayList<>();
        this.filteredTasks = new ArrayList<>(this.originalTasks);
        notifyDataSetChanged();
    }

    public TaskEntity getTaskAt(int position) {
        if (position >= 0 && position < filteredTasks.size()) {
            return filteredTasks.get(position);
        }
        return null;
    }

    public void filter(String query) {
        if (query == null || query.trim().isEmpty()) {
            filteredTasks = new ArrayList<>(originalTasks);
        } else {
            String lowerQuery = query.toLowerCase().trim();
            List<TaskEntity> temp = new ArrayList<>();
            for (TaskEntity task : originalTasks) {
                if ((task.title != null && task.title.toLowerCase().contains(lowerQuery)) ||
                    (task.description != null && task.description.toLowerCase().contains(lowerQuery))) {
                    temp.add(task);
                }
            }
            filteredTasks = temp;
        }
        notifyDataSetChanged();
    }

    public void filterByPriority(int priority) {
        if (priority < 0) {
            filteredTasks = new ArrayList<>(originalTasks);
        } else {
            List<TaskEntity> temp = new ArrayList<>();
            for (TaskEntity task : originalTasks) {
                if (task.priority == priority) {
                    temp.add(task);
                }
            }
            filteredTasks = temp;
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        TaskEntity task = filteredTasks.get(position);
        holder.title.setText(task.title);
        holder.description.setText(task.description);

        if (task.description == null || task.description.isEmpty()) {
            holder.description.setVisibility(View.GONE);
        } else {
            holder.description.setVisibility(View.VISIBLE);
        }

        // Priority Badges
        switch (task.priority) {
            case 0:
                holder.priorityBadge.setText("Low");
                holder.priorityBadge.setBackgroundColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.priority_low));
                break;
            case 2:
                holder.priorityBadge.setText("High");
                holder.priorityBadge.setBackgroundColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.priority_high));
                break;
            case 3:
                holder.priorityBadge.setText("Urgent");
                holder.priorityBadge.setBackgroundColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.priority_urgent));
                break;
            case 1:
            default:
                holder.priorityBadge.setText("Medium");
                holder.priorityBadge.setBackgroundColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.priority_medium));
                break;
        }

        holder.checkBox.setOnCheckedChangeListener(null);
        holder.checkBox.setChecked(task.isCompleted);
        holder.checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (listener != null) {
                listener.onTaskCheckChanged(task, isChecked);
            }
        });

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onTaskClicked(task);
            }
        });
    }

    @Override
    public int getItemCount() {
        return filteredTasks.size();
    }

    static class TaskViewHolder extends RecyclerView.ViewHolder {
        CheckBox checkBox;
        TextView title;
        TextView description;
        TextView priorityBadge;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            checkBox = itemView.findViewById(R.id.checkbox_completed);
            title = itemView.findViewById(R.id.text_task_title);
            description = itemView.findViewById(R.id.text_task_desc);
            priorityBadge = itemView.findViewById(R.id.text_priority_badge);
        }
    }
}