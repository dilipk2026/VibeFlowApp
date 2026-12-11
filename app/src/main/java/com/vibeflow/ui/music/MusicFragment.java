package com.vibeflow.ui.music;

import android.Manifest;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.SeekBar;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.bumptech.glide.Glide;
import com.vibeflow.R;
import com.vibeflow.data.media.LocalMusicScanner;
import com.vibeflow.data.media.Song;
import com.vibeflow.databinding.FragmentMusicBinding;
import com.vibeflow.player.MusicPlayerManager;
import com.vibeflow.ui.music.adapter.SongAdapter;
import com.vibeflow.ui.settings.SettingsFragment;
import java.util.List;
import java.util.Locale;

public class MusicFragment extends Fragment {

    private FragmentMusicBinding binding;
    private ObjectAnimator rotationAnimator;
    private ObjectAnimator barAnimator1, barAnimator2, barAnimator3, barAnimator4;
    private MusicPlayerManager playerManager;
    private SongAdapter songAdapter;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private Runnable updateProgressRunnable;

    private final ActivityResultLauncher<String> permissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
                if (isGranted) {
                    loadLocalAudio();
                } else {
                    Toast.makeText(requireContext(), "Storage permission required to scan music", Toast.LENGTH_SHORT).show();
                }
            });

    private final ActivityResultLauncher<Intent> folderPickerLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                    Uri treeUri = result.getData().getData();
                    if (treeUri != null) {
                        requireActivity().getContentResolver().takePersistableUriPermission(
                                treeUri, Intent.FLAG_GRANT_READ_URI_PERMISSION);
                        binding.textSelectedFolder.setText("Folder selected: " + treeUri.getPath());
                        Toast.makeText(requireContext(), "Folder permissions granted!", Toast.LENGTH_SHORT).show();
                    }
                }
            });

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        SharedPreferences prefs = requireActivity().getSharedPreferences(SettingsFragment.PREFS_NAME, Context.MODE_PRIVATE);
        int themeResId = prefs.getInt(SettingsFragment.KEY_MUSIC_THEME_RES, R.style.Theme_Music_Spotify);
        ContextThemeWrapper themedContext = new ContextThemeWrapper(requireContext(), themeResId);
        LayoutInflater themedInflater = inflater.cloneInContext(themedContext);

        binding = FragmentMusicBinding.inflate(themedInflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        playerManager = MusicPlayerManager.getInstance(requireContext());

        // Setup Song Adapter
        songAdapter = new SongAdapter((song, position) -> {
            playerManager.playSongAtIndex(position);
            updateSongInfo(song);
        });
        binding.recyclerSongs.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerSongs.setAdapter(songAdapter);

        // 3D Rotation Animation on Album Art Card
        rotationAnimator = ObjectAnimator.ofFloat(binding.cardAlbumArt, "rotationY", 0f, 360f);
        rotationAnimator.setDuration(12000);
        rotationAnimator.setRepeatCount(ValueAnimator.INFINITE);
        rotationAnimator.setInterpolator(new LinearInterpolator());
        rotationAnimator.start();

        // Equalizer Visualizer Spectrum Bar Scale Animations
        barAnimator1 = createBarAnimator(binding.bar1, 300);
        barAnimator2 = createBarAnimator(binding.bar2, 450);
        barAnimator3 = createBarAnimator(binding.bar3, 250);
        barAnimator4 = createBarAnimator(binding.bar4, 500);

        // Playback Controls
        binding.btnPlayPause.setOnClickListener(v -> {
            playerManager.togglePlayPause();
            updatePlayPauseState(playerManager.isPlaying());
        });

        binding.btnNext.setOnClickListener(v -> playerManager.playNext());
        binding.btnPrev.setOnClickListener(v -> playerManager.playPrevious());

        binding.seekbarPlayback.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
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

        binding.btnSelectFolder.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT_TREE);
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            folderPickerLauncher.launch(intent);
        });

        playerManager.setListener(new MusicPlayerManager.PlaybackStateListener() {
            @Override
            public void onSongChanged(Song currentSong) {
                updateSongInfo(currentSong);
            }

            @Override
            public void onPlaybackStateChanged(boolean isPlaying) {
                updatePlayPauseState(isPlaying);
            }
        });

        checkPermissionAndLoad();
        setupProgressUpdater();
    }

    private void checkPermissionAndLoad() {
        String perm = Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU ?
                Manifest.permission.READ_MEDIA_AUDIO : Manifest.permission.READ_EXTERNAL_STORAGE;

        if (ContextCompat.checkSelfPermission(requireContext(), perm) == PackageManager.PERMISSION_GRANTED) {
            loadLocalAudio();
        } else {
            permissionLauncher.launch(perm);
        }
    }

    private void loadLocalAudio() {
        List<Song> songs = LocalMusicScanner.scanDeviceAudio(requireContext());
        playerManager.setPlaylist(songs);
        songAdapter.setSongs(songs);

        if (!songs.isEmpty() && playerManager.getCurrentSong() == null) {
            updateSongInfo(songs.get(0));
        }
    }

    private void updateSongInfo(Song song) {
        if (song == null || binding == null) return;
        binding.textNowPlayingTitle.setText(song.getTitle());
        binding.textNowPlayingArtist.setText(song.getArtist());

        if (song.getAlbumArtUri() != null) {
            Glide.with(requireContext())
                    .load(song.getAlbumArtUri())
                    .placeholder(R.drawable.cover_default_1)
                    .error(R.drawable.cover_default_1)
                    .into(binding.imageAlbumArt);
        } else {
            binding.imageAlbumArt.setImageResource(R.drawable.cover_default_1);
        }
    }

    private void updatePlayPauseState(boolean isPlaying) {
        if (binding == null) return;
        binding.btnPlayPause.setImageResource(
                isPlaying ? android.R.drawable.ic_media_pause : android.R.drawable.ic_media_play
        );
    }

    private void setupProgressUpdater() {
        updateProgressRunnable = new Runnable() {
            @Override
            public void run() {
                if (binding != null && playerManager != null && playerManager.isPlaying()) {
                    long current = playerManager.getCurrentPosition();
                    long duration = playerManager.getDuration();

                    if (duration > 0) {
                        binding.seekbarPlayback.setMax((int) duration);
                        binding.seekbarPlayback.setProgress((int) current);

                        long curMin = (current / 1000) / 60;
                        long curSec = (current / 1000) % 60;
                        long durMin = (duration / 1000) / 60;
                        long durSec = (duration / 1000) % 60;

                        binding.textCurrentTime.setText(String.format(Locale.getDefault(), "%02d:%02d", curMin, curSec));
                        binding.textTotalTime.setText(String.format(Locale.getDefault(), "%02d:%02d", durMin, durSec));
                    }
                }
                handler.postDelayed(this, 1000);
            }
        };
        handler.post(updateProgressRunnable);
    }

    private ObjectAnimator createBarAnimator(View bar, long duration) {
        ObjectAnimator anim = ObjectAnimator.ofFloat(bar, "scaleY", 0.3f, 1.2f);
        anim.setDuration(duration);
        anim.setRepeatCount(ValueAnimator.INFINITE);
        anim.setRepeatMode(ValueAnimator.REVERSE);
        anim.start();
        return anim;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (updateProgressRunnable != null) {
            handler.removeCallbacks(updateProgressRunnable);
        }
        if (rotationAnimator != null) rotationAnimator.cancel();
        if (barAnimator1 != null) barAnimator1.cancel();
        if (barAnimator2 != null) barAnimator2.cancel();
        if (barAnimator3 != null) barAnimator3.cancel();
        if (barAnimator4 != null) barAnimator4.cancel();
        binding = null;
    }
}