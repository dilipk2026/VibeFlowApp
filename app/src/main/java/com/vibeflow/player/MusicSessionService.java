package com.vibeflow.player;

import androidx.annotation.NonNull;
import androidx.media3.session.MediaSession;
import androidx.media3.session.MediaSessionService;

public class MusicSessionService extends MediaSessionService {
    private MediaSession mediaSession = null;

    @Override
    public void onCreate() {
        super.onCreate();
        MusicPlayerManager playerManager = MusicPlayerManager.getInstance(this);
        mediaSession = new MediaSession.Builder(this, playerManager.getPlayer()).build();
    }

    @Override
    public void onDestroy() {
        if (mediaSession != null) {
            mediaSession.getPlayer().release();
            mediaSession.release();
            mediaSession = null;
        }
        super.onDestroy();
    }

    @Override
    public MediaSession onGetSession(@NonNull MediaSession.ControllerInfo controllerInfo) {
        return mediaSession;
    }
}