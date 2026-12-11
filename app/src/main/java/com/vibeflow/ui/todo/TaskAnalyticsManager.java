package com.vibeflow.ui.todo;

import com.vibeflow.data.entity.TaskEntity;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TaskAnalyticsManager {

    public static class TaskStats {
        public int totalTasks;
        public int completedTasks;
        public int pendingTasks;
        public int overdueTasks;
        public int highPriorityTasks;
        public int completionPercentage;
        public Map<String, Integer> categoryDistribution = new HashMap<>();
        public Map<Integer, Integer> priorityDistribution = new HashMap<>();
    }

    public static TaskStats calculateStats(List<TaskEntity> tasks) {
        TaskStats stats = new TaskStats();
        if (tasks == null || tasks.isEmpty()) return stats;

        long now = System.currentTimeMillis();
        stats.totalTasks = tasks.size();

        for (TaskEntity task : tasks) {
            if (task.isCompleted) {
                stats.completedTasks++;
            } else {
                stats.pendingTasks++;
                if (task.dueDate > 0 && task.dueDate < now) {
                    stats.overdueTasks++;
                }
            }

            if (task.priority >= 2) {
                stats.highPriorityTasks++;
            }

            String cat = task.category != null ? task.category : "Personal";
            stats.categoryDistribution.put(cat, stats.categoryDistribution.getOrDefault(cat, 0) + 1);
            stats.priorityDistribution.put(task.priority, stats.priorityDistribution.getOrDefault(task.priority, 0) + 1);
        }

        if (stats.totalTasks > 0) {
            stats.completionPercentage = (int) ((stats.completedTasks * 100.0f) / stats.totalTasks);
        }

        return stats;
    }
}
