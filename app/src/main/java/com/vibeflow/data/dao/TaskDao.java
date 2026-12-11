package com.vibeflow.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import com.vibeflow.data.entity.TaskEntity;
import java.util.List;

@Dao
public interface TaskDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(TaskEntity task);

    @Update
    void update(TaskEntity task);

    @Delete
    void delete(TaskEntity task);

    @Query("DELETE FROM tasks WHERE id IN (:ids)")
    void deleteMultiple(List<Long> ids);

    @Query("SELECT * FROM tasks ORDER BY createdAt DESC")
    LiveData<List<TaskEntity>> getAllTasks();

    @Query("SELECT * FROM tasks ORDER BY createdAt DESC")
    List<TaskEntity> getAllTasksSync();

    @Query("SELECT * FROM tasks WHERE id = :id LIMIT 1")
    TaskEntity getTaskByIdSync(long id);

    @Query("SELECT * FROM tasks WHERE isCompleted = 0 ORDER BY priority DESC, dueDate ASC")
    LiveData<List<TaskEntity>> getPendingTasks();

    @Query("SELECT * FROM tasks WHERE category = :category ORDER BY dueDate ASC")
    List<TaskEntity> getTasksByCategorySync(String category);

    @Query("SELECT * FROM tasks WHERE priority = :priority ORDER BY dueDate ASC")
    List<TaskEntity> getTasksByPrioritySync(int priority);

    @Query("SELECT * FROM tasks WHERE isCompleted = :completed ORDER BY dueDate ASC")
    List<TaskEntity> getTasksByCompletedSync(boolean completed);

    @Query("SELECT * FROM tasks WHERE (title LIKE '%' || :query || '%' OR description LIKE '%' || :query || '%' OR category LIKE '%' || :query || '%' OR tags LIKE '%' || :query || '%') ORDER BY dueDate ASC")
    List<TaskEntity> searchTasksSync(String query);
}
