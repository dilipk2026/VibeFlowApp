package com.vibeflow.ui.todo.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.vibeflow.data.dao.TaskDao;
import com.vibeflow.data.database.AppDatabase;
import com.vibeflow.data.entity.TaskEntity;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TodoViewModel extends AndroidViewModel {
    private final TaskDao taskDao;
    private final LiveData<List<TaskEntity>> pendingTasks;
    private final ExecutorService executorService;

    public TodoViewModel(Application application) {
        super(application);
        AppDatabase db = AppDatabase.getDatabase(application);
        taskDao = db.taskDao();
        pendingTasks = taskDao.getPendingTasks();
        executorService = Executors.newFixedThreadPool(2);
    }

    public LiveData<List<TaskEntity>> getPendingTasks() {
        return pendingTasks;
    }

    public void insert(TaskEntity task) {
        executorService.execute(() -> taskDao.insert(task));
    }

    public void update(TaskEntity task) {
        executorService.execute(() -> taskDao.update(task));
    }

    public void delete(TaskEntity task) {
        executorService.execute(() -> taskDao.delete(task));
    }
}