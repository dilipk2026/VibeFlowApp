package com.vibeflow.widget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import com.vibeflow.MainActivity;
import com.vibeflow.R;
import com.vibeflow.data.database.AppDatabase;
import com.vibeflow.data.entity.StickyNoteEntity;
import java.util.List;
import java.util.concurrent.Executors;

public class NotesWidgetProvider extends AppWidgetProvider {

    @Override
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        for (int appWidgetId : appWidgetIds) {
            updateAppWidget(context, appWidgetManager, appWidgetId);
        }
    }

    public static void updateAppWidget(Context context, AppWidgetManager appWidgetManager, int appWidgetId) {
        Executors.newSingleThreadExecutor().execute(() -> {
            try {
                AppDatabase db = AppDatabase.getDatabase(context);
                long selectedNoteId = WidgetUtils.getSelectedNoteId(context, appWidgetId);

                StickyNoteEntity selectedNote = null;
                if (selectedNoteId != -1) {
                    selectedNote = db.stickyNoteDao().getNoteByIdSync(selectedNoteId);
                }

                if (selectedNote == null) {
                    List<StickyNoteEntity> notes = db.stickyNoteDao().getAllNotesSync();
                    if (notes != null && !notes.isEmpty()) {
                        selectedNote = notes.get(0);
                    }
                }

                RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.widget_notes);

                int bgDrawable = WidgetUtils.getWidgetBackgroundDrawable(context, appWidgetId);
                views.setInt(R.id.widget_container, "setBackgroundResource", bgDrawable);

                if (selectedNote != null) {
                    views.setTextViewText(R.id.text_widget_note_content, selectedNote.content);
                } else {
                    views.setTextViewText(R.id.text_widget_note_content, "No sticky note found. Create a new note in VibeFlow!");
                }

                Intent intent = new Intent(context, MainActivity.class);
                PendingIntent pendingIntent = PendingIntent.getActivity(
                        context,
                        0,
                        intent,
                        PendingIntent.FLAG_IMMUTABLE
                );
                views.setOnClickPendingIntent(R.id.widget_container, pendingIntent);
                views.setOnClickPendingIntent(R.id.btn_widget_new_note, pendingIntent);

                appWidgetManager.updateAppWidget(appWidgetId, views);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}
