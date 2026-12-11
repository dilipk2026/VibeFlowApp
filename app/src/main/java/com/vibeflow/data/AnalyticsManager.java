package com.vibeflow.data;

import android.content.Context;
import com.vibeflow.data.database.AppDatabase;
import com.vibeflow.data.entity.HabitEntity;
import com.vibeflow.data.entity.TaskEntity;
import com.vibeflow.ui.todo.FocusTimerManager;
import java.util.List;

public class AnalyticsManager {

    public static class AnalyticsResult {
        public final int score;
        public final int totalTasks;
        public final int completedTasks;
        public final int focusMinutes;
        public final int activeHabits;
        public final int maxStreakDays;
        public final String aiRecommendation;

        public AnalyticsResult(int score, int totalTasks, int completedTasks,
                               int focusMinutes, int activeHabits, int maxStreakDays,
                               String aiRecommendation) {
            this.score = score;
            this.totalTasks = totalTasks;
            this.completedTasks = completedTasks;
            this.focusMinutes = focusMinutes;
            this.activeHabits = activeHabits;
            this.maxStreakDays = maxStreakDays;
            this.aiRecommendation = aiRecommendation;
        }
    }

    public static AnalyticsResult computeAnalyticsSync(Context context) {
        AppDatabase db = AppDatabase.getDatabase(context);
        List<TaskEntity> tasks = db.taskDao().getAllTasksSync();
        List<HabitEntity> habits = db.habitDao().getAllHabitsSync();

        int totalTasks = tasks != null ? tasks.size() : 0;
        int completedTasks = 0;
        if (tasks != null) {
            for (TaskEntity t : tasks) {
                if (t.isCompleted) completedTasks++;
            }
        }

        int activeHabits = habits != null ? habits.size() : 0;
        int maxStreak = 0;
        if (habits != null) {
            for (HabitEntity h : habits) {
                if (h.streakDays > maxStreak) {
                    maxStreak = h.streakDays;
                }
            }
        }

        FocusTimerManager timer = FocusTimerManager.getInstance();
        int focusMinutes = (int) ((timer.getTimeLeftMillis()) / (1000 * 60));

        // Compute Weighted Productivity Score (0 - 100)
        int taskScore = totalTasks > 0 ? (completedTasks * 60) / totalTasks : 30;
        int streakBonus = Math.min(20, maxStreak * 4);
        int habitBonus = Math.min(20, activeHabits * 5);

        int finalScore = Math.min(100, Math.max(10, taskScore + streakBonus + habitBonus));

        // Generate Dynamic AI Advice Recommendation
        String advice;
        if (finalScore >= 80) {
            advice = "🔥 Exceptional Momentum! Your " + maxStreak + "-day streak and " + completedTasks + "/" + totalTasks + " task completion rate place you in top peak focus performance.";
        } else if (finalScore >= 50) {
            advice = "⚡ Steady Productivity Flow! Complete 2 more tasks or check in on your habits to push your score above 80%.";
        } else {
            advice = "💡 Room to Accelerate! Start a 25-minute Pomodoro session or complete urgent tasks to boost your flow score.";
        }

        return new AnalyticsResult(
                finalScore, totalTasks, completedTasks, focusMinutes, activeHabits, maxStreak, advice
        );
    }
}
