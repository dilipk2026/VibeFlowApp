package com.vibeflow.widget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import com.vibeflow.MainActivity;
import com.vibeflow.R;
import com.vibeflow.data.media.Song;
import com.vibeflow.player.MusicPlayerManager;

public class MusicWidgetProvider extends AppWidgetProvider {

    public static final String ACTION_MUSIC_PLAY_PAUSE = "com.vibeflow.widget.ACTION_MUSIC_PLAY_PAUSE";
    public static final String ACTION_MUSIC_PREV = "com.vibeflow.widget.ACTION_MUSIC_PREV";
    public static final String ACTION_MUSIC_NEXT = "com.vibeflow.widget.ACTION_MUSIC_NEXT";

    @Override
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        for (int appWidgetId : appWidgetIds) {
            updateAppWidget(context, appWidgetManager, appWidgetId);
        }
    }

    public static void updateAppWidget(Context context, AppWidgetManager appWidgetManager, int appWidgetId) {
        MusicPlayerManager player = MusicPlayerManager.getInstance(context);
        Song currentSong = player.getCurrentSong();
        boolean isPlaying = player.isPlaying();

        RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.widget_music);
        int bgDrawable = WidgetUtils.getWidgetBackgroundDrawable(context, appWidgetId);
        views.setInt(R.id.widget_container, "setBackgroundResource", bgDrawable);

        if (currentSong != null) {
            views.setTextViewText(R.id.text_widget_title, currentSong.getTitle());
            views.setTextViewText(R.id.text_widget_artist, currentSong.getArtist());
        } else {
            views.setTextViewText(R.id.text_widget_title, "VibeFlow Music Player");
            views.setTextViewText(R.id.text_widget_artist, "Offline Audio Ready");
        }

        views.setImageViewResource(
                R.id.btn_widget_play_pause,
                isPlaying ? android.R.drawable.ic_media_pause : android.R.drawable.ic_media_play
        );

        // Intent for Main Player
        Intent mainIntent = new Intent(context, MainActivity.class);
        PendingIntent mainPendingIntent = PendingIntent.getActivity(
                context,
                0,
                mainIntent,
                PendingIntent.FLAG_IMMUTABLE
        );
        views.setOnClickPendingIntent(R.id.widget_container, mainPendingIntent);

        // Control Intents
        views.setOnClickPendingIntent(R.id.btn_widget_play_pause, getPendingIntent(context, ACTION_MUSIC_PLAY_PAUSE, 201));
        views.setOnClickPendingIntent(R.id.btn_widget_prev, getPendingIntent(context, ACTION_MUSIC_PREV, 202));
        views.setOnClickPendingIntent(R.id.btn_widget_next, getPendingIntent(context, ACTION_MUSIC_NEXT, 203));

        appWidgetManager.updateAppWidget(appWidgetId, views);
    }

    private static PendingIntent getPendingIntent(Context context, String action, int requestCode) {
        Intent intent = new Intent(context, MusicWidgetProvider.class);
        intent.setAction(action);
        return PendingIntent.getBroadcast(
                context,
                requestCode,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        String action = intent.getAction();

        MusicPlayerManager player = MusicPlayerManager.getInstance(context);

        if (ACTION_MUSIC_PLAY_PAUSE.equals(action)) {
            player.togglePlayPause();
            notifyAllWidgets(context);
        } else if (ACTION_MUSIC_PREV.equals(action)) {
            player.playPrevious();
            notifyAllWidgets(context);
        } else if (ACTION_MUSIC_NEXT.equals(action)) {
            player.playNext();
            notifyAllWidgets(context);
        }
    }

    private void notifyAllWidgets(Context context) {
        AppWidgetManager manager = AppWidgetManager.getInstance(context);
        int[] ids = manager.getAppWidgetIds(new ComponentName(context, MusicWidgetProvider.class));
        onUpdate(context, manager, ids);
    }
}
