package com.vibeflow.data;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.vibeflow.data.dao.TaskDao;
import com.vibeflow.data.database.AppDatabase;
import com.vibeflow.data.entity.TaskEntity;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TaskRepository {

    private final TaskDao taskDao;
    private final ExecutorService executor;

    public TaskRepository(Context context) {
        AppDatabase db = AppDatabase.getDatabase(context);
        this.taskDao = db.taskDao();
        this.executor = Executors.newSingleThreadExecutor();
    }

    public LiveData<List<TaskEntity>> getAllTasks() {
        return taskDao.getAllTasks();
    }

    public List<TaskEntity> getAllTasksSync() {
        return taskDao.getAllTasksSync();
    }

    public void insert(TaskEntity task, Runnable onComplete) {
        executor.execute(() -> {
            taskDao.insert(task);
            if (onComplete != null) onComplete.run();
        });
    }

    public void update(TaskEntity task, Runnable onComplete) {
        executor.execute(() -> {
            taskDao.update(task);
            if (onComplete != null) onComplete.run();
        });
    }

    public void delete(TaskEntity task, Runnable onComplete) {
        executor.execute(() -> {
            taskDao.delete(task);
            if (onComplete != null) onComplete.run();
        });
    }

    public void deleteMultiple(List<Long> ids, Runnable onComplete) {
        executor.execute(() -> {
            taskDao.deleteMultiple(ids);
            if (onComplete != null) onComplete.run();
        });
    }

    public List<TaskEntity> searchTasksSync(String query) {
        return taskDao.searchTasksSync(query);
    }
}
