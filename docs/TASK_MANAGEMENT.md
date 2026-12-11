# VibeFlow 1.0 — Task Management System

## 1. Subsystem Architecture

The Task Management System enables users to manage daily todo items, prioritize tasks, assign categories, track completion, and receive exact alarm notifications.

```
┌────────────────────────────────────────────────────────┐
│                      TodoFragment                      │
└───────────────────────────┬────────────────────────────┘
                            │
              ┌─────────────┴─────────────┐
              ▼                           ▼
    AddTaskBottomSheet             TaskDetailDialog
              │                           │
              └─────────────┬─────────────┘
                            ▼
                     TaskRepository
                            │
                            ▼
              AppDatabase (TaskDao / TaskEntity)
                            │
                            ▼
                    TaskReminderManager
                            │
                            ▼
                      AlarmManager
```

## 2. Room Data Schema (`TaskEntity.java`)

```java
@Entity(tableName = "tasks")
public class TaskEntity {
    @PrimaryKey(autoGenerate = true)
    public long id;
    public String title;
    public String description;
    public String category; // Personal, Work, Study, Shopping, Health
    public int priority; // 1 = Low, 2 = Medium, 3 = High, 4 = Urgent
    public long dueDate;
    public boolean isCompleted;
    public long createdAt;
}
```

## 3. Key Operations (`TaskDao.java`)

- `insert(TaskEntity task)`: Inserts a new task item into Room.
- `update(TaskEntity task)`: Updates task completion status or attributes.
- `delete(TaskEntity task)`: Removes a task item.
- `getAllTasksSync()` / `getAllTasks()`: Returns synchronous and LiveData wrapped task lists.

## 4. Task Reminders & Alarms

- Triggered via `TaskReminderManager.java`.
- Schedules alarms using `AlarmManager.setExactAndAllowWhileIdle()` for precise due-date triggers.
- Receives alarms via `TaskAlarmReceiver.java` to post high-priority notifications (`CHANNEL_TASK_REMINDERS`).
