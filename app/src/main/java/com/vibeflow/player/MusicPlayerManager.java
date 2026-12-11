package com.vibeflow.player;

import android.content.Context;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Player;
import androidx.media3.exoplayer.ExoPlayer;
import com.vibeflow.data.media.Song;
import java.util.ArrayList;
import java.util.List;

public class MusicPlayerManager {
    private static MusicPlayerManager instance;
    private ExoPlayer player;
    private List<Song> playlist = new ArrayList<>();
    private int currentSongIndex = -1;
    private PlaybackStateListener listener;

    public interface PlaybackStateListener {
        void onSongChanged(Song currentSong);
        void onPlaybackStateChanged(boolean isPlaying);
    }

    public static synchronized MusicPlayerManager getInstance(Context context) {
        if (instance == null) {
            instance = new MusicPlayerManager(context.getApplicationContext());
        }
        return instance;
    }

    private MusicPlayerManager(Context context) {
        player = new ExoPlayer.Builder(context).build();
        player.addListener(new Player.Listener() {
            @Override
            public void onIsPlayingChanged(boolean isPlaying) {
                if (listener != null) {
                    listener.onPlaybackStateChanged(isPlaying);
                }
            }

            @Override
            public void onMediaItemTransition(MediaItem mediaItem, int reason) {
                if (listener != null && currentSongIndex >= 0 && currentSongIndex < playlist.size()) {
                    listener.onSongChanged(playlist.get(currentSongIndex));
                }
            }
        });
    }

    public ExoPlayer getPlayer() {
        return player;
    }

    public void setPlaylist(List<Song> songs) {
        this.playlist = songs != null ? songs : new ArrayList<>();
    }

    public List<Song> getPlaylist() {
        return playlist;
    }

    public void setListener(PlaybackStateListener listener) {
        this.listener = listener;
    }

    public void playSongAtIndex(int index) {
        if (playlist == null || index < 0 || index >= playlist.size()) return;
        currentSongIndex = index;
        Song song = playlist.get(index);

        MediaItem mediaItem = MediaItem.fromUri(song.getUri());
        player.setMediaItem(mediaItem);
        player.prepare();
        player.play();

        if (listener != null) {
            listener.onSongChanged(song);
        }
    }

    public void togglePlayPause() {
        if (player.isPlaying()) {
            player.pause();
        } else {
            if (player.getPlaybackState() == Player.STATE_IDLE && !playlist.isEmpty()) {
                playSongAtIndex(0);
            } else {
                player.play();
            }
        }
    }

    public void playNext() {
        if (playlist.isEmpty()) return;
        int nextIndex = (currentSongIndex + 1) % playlist.size();
        playSongAtIndex(nextIndex);
    }

    public void playPrevious() {
        if (playlist.isEmpty()) return;
        int prevIndex = (currentSongIndex - 1 + playlist.size()) % playlist.size();
        playSongAtIndex(prevIndex);
    }

    public void seekTo(long positionMs) {
        player.seekTo(positionMs);
    }

    public boolean isPlaying() {
        return player.isPlaying();
    }

    public Song getCurrentSong() {
        if (currentSongIndex >= 0 && currentSongIndex < playlist.size()) {
            return playlist.get(currentSongIndex);
        }
        return null;
    }

    public long getCurrentPosition() {
        return player.getCurrentPosition();
    }

    public long getDuration() {
        return player.getDuration();
    }
}