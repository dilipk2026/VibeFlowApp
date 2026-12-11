package com.vibeflow.widget;

import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import android.widget.RemoteViewsService;
import com.vibeflow.R;
import com.vibeflow.data.database.AppDatabase;
import com.vibeflow.data.entity.HabitEntity;
import java.util.ArrayList;
import java.util.List;

public class HabitsRemoteViewsService extends RemoteViewsService {
    @Override
    public RemoteViewsFactory onGetViewFactory(Intent intent) {
        return new HabitsRemoteViewsFactory(this.getApplicationContext());
    }
}

class HabitsRemoteViewsFactory implements RemoteViewsService.RemoteViewsFactory {
    private final Context context;
    private final List<HabitEntity> habitList = new ArrayList<>();

    public HabitsRemoteViewsFactory(Context context) {
        this.context = context;
    }

    @Override
    public void onCreate() {}

    @Override
    public void onDataSetChanged() {
        try {
            AppDatabase db = AppDatabase.getDatabase(context);
            List<HabitEntity> habits = db.habitDao().getAllHabitsSync();
            habitList.clear();
            if (habits != null) {
                habitList.addAll(habits);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onDestroy() {
        habitList.clear();
    }

    @Override
    public int getCount() {
        return habitList.size();
    }

    @Override
    public RemoteViews getViewAt(int position) {
        if (position < 0 || position >= habitList.size()) return null;

        HabitEntity habit = habitList.get(position);
        RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.widget_habit_item);
        views.setTextViewText(R.id.text_habit_title, habit.title);
        views.setTextViewText(R.id.text_habit_streak, "🔥 " + habit.streakDays + " Days");

        Intent fillInIntent = new Intent();
        fillInIntent.putExtra("extra_habit_id", habit.id);
        views.setOnClickFillInIntent(R.id.item_habit_container, fillInIntent);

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
        if (position >= 0 && position < habitList.size()) {
            return habitList.get(position).id;
        }
        return position;
    }

    @Override
    public boolean hasStableIds() {
        return true;
    }
}
