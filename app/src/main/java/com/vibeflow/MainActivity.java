package com.vibeflow;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.NavigationUI;
import com.bumptech.glide.Glide;
import com.vibeflow.data.media.Song;
import com.vibeflow.databinding.ActivityMainBinding;
import com.vibeflow.permissions.PermissionOnboardingActivity;
import com.vibeflow.permissions.PermissionRepository;
import com.vibeflow.player.MusicPlayerManager;
import com.vibeflow.themes.ThemeManager;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private MusicPlayerManager playerManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeManager.applyThemeToActivity(this);
        super.onCreate(savedInstanceState);

        if (!PermissionRepository.hasCompletedOnboarding(this)) {
            Intent onboardingIntent = new Intent(this, PermissionOnboardingActivity.class);
            startActivity(onboardingIntent);
            finish();
            return;
        }

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment);

        if (navHostFragment != null) {
            NavController navController = navHostFragment.getNavController();
            NavigationUI.setupWithNavController(binding.bottomNavView, navController);
        }

        setupMiniPlayer();
    }

    private void setupMiniPlayer() {
        playerManager = MusicPlayerManager.getInstance(this);

        binding.btnMiniPlayPause.setOnClickListener(v -> {
            playerManager.togglePlayPause();
            updateMiniPlayPauseState(playerManager.isPlaying());
        });

        binding.btnMiniNext.setOnClickListener(v -> playerManager.playNext());

        binding.cardMiniPlayer.setOnClickListener(v -> {
            NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                    .findFragmentById(R.id.nav_host_fragment);
            if (navHostFragment != null) {
                navHostFragment.getNavController().navigate(R.id.navigation_music);
            }
        });

        playerManager.setListener(new MusicPlayerManager.PlaybackStateListener() {
            @Override
            public void onSongChanged(Song currentSong) {
                updateMiniSongInfo(currentSong);
            }

            @Override
            public void onPlaybackStateChanged(boolean isPlaying) {
                updateMiniPlayPauseState(isPlaying);
            }
        });

        if (playerManager.getCurrentSong() != null) {
            updateMiniSongInfo(playerManager.getCurrentSong());
            updateMiniPlayPauseState(playerManager.isPlaying());
        }
    }

    private void updateMiniSongInfo(Song song) {
        if (song == null || binding == null) return;
        binding.textMiniTitle.setText(song.getTitle());
        binding.textMiniArtist.setText(song.getArtist());

        if (song.getAlbumArtUri() != null) {
            Glide.with(this)
                    .load(song.getAlbumArtUri())
                    .placeholder(R.drawable.cover_default_1)
                    .error(R.drawable.cover_default_1)
                    .into(binding.imgMiniCover);
        } else {
            binding.imgMiniCover.setImageResource(R.drawable.cover_default_1);
        }
    }

    private void updateMiniPlayPauseState(boolean isPlaying) {
        if (binding == null) return;
        binding.btnMiniPlayPause.setImageResource(
                isPlaying ? android.R.drawable.ic_media_pause : android.R.drawable.ic_media_play
        );
    }
}
