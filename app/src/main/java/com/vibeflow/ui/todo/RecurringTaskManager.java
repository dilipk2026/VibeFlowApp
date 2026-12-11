package com.vibeflow.ui.todo;

import com.vibeflow.data.entity.TaskEntity;
import java.util.Calendar;

public class RecurringTaskManager {

    public static TaskEntity createNextOccurrence(TaskEntity completedTask) {
        if (completedTask == null || "None".equalsIgnoreCase(completedTask.repeatSchedule)) {
            return null;
        }

        Calendar calendar = Calendar.getInstance();
        if (completedTask.dueDate > 0) {
            calendar.setTimeInMillis(completedTask.dueDate);
        }

        String schedule = completedTask.repeatSchedule.trim();
        if ("Daily".equalsIgnoreCase(schedule)) {
            calendar.add(Calendar.DAY_OF_YEAR, 1);
        } else if ("Weekly".equalsIgnoreCase(schedule)) {
            calendar.add(Calendar.WEEK_OF_YEAR, 1);
        } else if ("Monthly".equalsIgnoreCase(schedule)) {
            calendar.add(Calendar.MONTH, 1);
        } else if ("Yearly".equalsIgnoreCase(schedule)) {
            calendar.add(Calendar.YEAR, 1);
        } else {
            return null;
        }

        TaskEntity nextTask = new TaskEntity(
                completedTask.title,
                completedTask.description,
                completedTask.priority,
                calendar.getTimeInMillis(),
                System.currentTimeMillis()
        );
        nextTask.category = completedTask.category;
        nextTask.tags = completedTask.tags;
        nextTask.repeatSchedule = completedTask.repeatSchedule;
        nextTask.subtasksJson = completedTask.subtasksJson;
        nextTask.colorLabel = completedTask.colorLabel;
        nextTask.estimatedMinutes = completedTask.estimatedMinutes;
        nextTask.isCompleted = false;

        return nextTask;
    }
}
