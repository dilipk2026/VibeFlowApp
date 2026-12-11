package com.vibeflow.widget;

import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import android.widget.RemoteViewsService;
import com.vibeflow.R;
import com.vibeflow.data.database.AppDatabase;
import com.vibeflow.data.entity.TaskEntity;
import java.util.ArrayList;
import java.util.List;

public class TodoRemoteViewsService extends RemoteViewsService {
    @Override
    public RemoteViewsFactory onGetViewFactory(Intent intent) {
        return new TodoRemoteViewsFactory(this.getApplicationContext());
    }
}

class TodoRemoteViewsFactory implements RemoteViewsService.RemoteViewsFactory {
    private final Context context;
    private final List<TaskEntity> pendingTasks = new ArrayList<>();

    public TodoRemoteViewsFactory(Context context) {
        this.context = context;
    }

    @Override
    public void onCreate() {}

    @Override
    public void onDataSetChanged() {
        try {
            AppDatabase db = AppDatabase.getDatabase(context);
            List<TaskEntity> tasks = db.taskDao().getAllTasksSync();
            pendingTasks.clear();
            if (tasks != null) {
                for (TaskEntity task : tasks) {
                    if (!task.isCompleted) {
                        pendingTasks.add(task);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onDestroy() {
        pendingTasks.clear();
    }

    @Override
    public int getCount() {
        return pendingTasks.size();
    }

    @Override
    public RemoteViews getViewAt(int position) {
        if (position < 0 || position >= pendingTasks.size()) return null;

        TaskEntity task = pendingTasks.get(position);
        RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.widget_todo_item);
        views.setTextViewText(R.id.text_task_title, task.title);

        String priorityStr = task.priority == 3 ? "Urgent" : (task.priority == 2 ? "High" : (task.priority == 1 ? "Medium" : "Low"));
        views.setTextViewText(R.id.text_task_priority, priorityStr);

        Intent fillInIntent = new Intent();
        fillInIntent.putExtra("extra_task_id", task.id);
        views.setOnClickFillInIntent(R.id.item_task_container, fillInIntent);

        return views;
    }

    @Override
    public RemoteViews getLoadingView() {
        return null;
    }

    @Override
    public int getViewTypeCount() {
        return 1;
    }

    @Override
    public long getItemId(int position) {
        if (position >= 0 && position < pendingTasks.size()) {
            return pendingTasks.get(position).id;
        }
        return position;
    }

    @Override
    public boolean hasStableIds() {
        return true;
    }
}
