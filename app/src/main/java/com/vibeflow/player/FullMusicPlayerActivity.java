package com.vibeflow.player;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.SeekBar;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.vibeflow.R;
import com.vibeflow.data.media.Song;
import com.vibeflow.databinding.ActivityFullMusicPlayerBinding;
import com.vibeflow.themes.ThemeManager;
import java.util.Locale;

public class FullMusicPlayerActivity extends AppCompatActivity {

    private ActivityFullMusicPlayerBinding binding;
    private MusicPlayerManager playerManager;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private Runnable updateProgressRunnable;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        ThemeManager.applyThemeToActivity(this);
        super.onCreate(savedInstanceState);
        binding = ActivityFullMusicPlayerBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        playerManager = MusicPlayerManager.getInstance(this);

        binding.btnFullClose.setOnClickListener(v -> finish());

        binding.btnFullPlayPause.setOnClickListener(v -> {
            playerManager.togglePlayPause();
            updatePlaybackStateUI();
        });

        binding.btnFullNext.setOnClickListener(v -> {
            playerManager.playNext();
            updateSongInfoUI();
        });

        binding.btnFullPrev.setOnClickListener(v -> {
            playerManager.playPrevious();
            updateSongInfoUI();
        });

        binding.btnFullFavorite.setOnClickListener(v -> {
            Toast.makeText(this, "Added to Favorites!", Toast.LENGTH_SHORT).show();
        });

        binding.seekbarFull.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser) {
                    playerManager.seekTo(progress);
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        playerManager.setListener(new MusicPlayerManager.PlaybackStateListener() {
            @Override
            public void onSongChanged(Song currentSong) {
                runOnUiThread(() -> updateSongInfoUI());
            }

            @Override
            public void onPlaybackStateChanged(boolean isPlaying) {
                runOnUiThread(() -> updatePlaybackStateUI());
            }
        });

        updateSongInfoUI();
        updatePlaybackStateUI();
        startProgressUpdater();
    }

    private void updateSongInfoUI() {
        Song song = playerManager.getCurrentSong();
        if (song != null) {
            binding.textFullTitle.setText(song.getTitle());
            binding.textFullArtist.setText(song.getArtist());
            binding.imgFullArtwork.startPulse();
        } else {
            binding.textFullTitle.setText("No Song Selected");
            binding.textFullArtist.setText("Select a track to start playback");
        }
    }

    private void updatePlaybackStateUI() {
        boolean isPlaying = playerManager.isPlaying();
        binding.btnFullPlayPause.setText(isPlaying ? "❚❚" : "▶");
        binding.visualizerFull.setPlaying(isPlaying);
    }

    private void startProgressUpdater() {
        updateProgressRunnable = new Runnable() {
            @Override
            public void run() {
                if (binding != null && playerManager != null) {
                    long current = playerManager.getCurrentPosition();
                    long duration = playerManager.getDuration();

                    if (duration > 0) {
                        binding.seekbarFull.setMax((int) duration);
                        binding.seekbarFull.setProgress((int) current);

                        binding.textFullTime.setText(formatTime(current));
                        binding.textFullDuration.setText(formatTime(duration));
                    }
                }
                handler.postDelayed(this, 1000);
            }
        };
        handler.post(updateProgressRunnable);
    }

    private String formatTime(long millis) {
        long minutes = millis / 1000 / 60;
        long seconds = (millis / 1000) % 60;
        return String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (handler != null && updateProgressRunnable != null) {
            handler.removeCallbacks(updateProgressRunnable);
        }
        binding = null;
    }
}
