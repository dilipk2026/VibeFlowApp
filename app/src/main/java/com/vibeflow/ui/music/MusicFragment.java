package com.vibeflow.ui.music;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.vibeflow.R;
import com.vibeflow.data.media.LocalMusicScanner;
import com.vibeflow.data.media.Song;
import com.vibeflow.databinding.FragmentMusicBinding;
import com.vibeflow.player.FullMusicPlayerActivity;
import com.vibeflow.player.MusicPlayerManager;
import com.vibeflow.ui.music.adapter.SongAdapter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;

public class MusicFragment extends Fragment {

    private FragmentMusicBinding binding;
    private SongAdapter songAdapter;
    private MusicPlayerManager playerManager;
    private List<Song> allSongs = new ArrayList<>();

    private final ActivityResultLauncher<Intent> safLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                    Uri uri = result.getData().getData();
                    if (uri != null) {
                        requireActivity().getContentResolver().takePersistableUriPermission(
                                uri, Intent.FLAG_GRANT_READ_URI_PERMISSION
                        );
                        loadLocalSongs();
                    }
                }
            });

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentMusicBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        playerManager = MusicPlayerManager.getInstance(requireContext());
        setupRecyclerView();
        setupMiniPlayer();
        setupHeaderActions();
        loadLocalSongs();
    }

    private void setupRecyclerView() {
        songAdapter = new SongAdapter((song, position) -> {
            playerManager.setPlaylist(allSongs);
            playerManager.playSongAtIndex(position);
            updateMiniPlayerUI();
        });

        binding.recyclerMusicSongs.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerMusicSongs.setAdapter(songAdapter);
    }

    private void setupMiniPlayer() {
        binding.miniPlayerBar.setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), FullMusicPlayerActivity.class);
            startActivity(intent);
        });

        binding.btnMiniPlayPause.setOnClickListener(v -> {
            playerManager.togglePlayPause();
            updateMiniPlayerUI();
        });

        binding.btnMiniNext.setOnClickListener(v -> {
            playerManager.playNext();
            updateMiniPlayerUI();
        });

        playerManager.setListener(new MusicPlayerManager.PlaybackStateListener() {
            @Override
            public void onSongChanged(Song currentSong) {
                if (getActivity() != null) {
                    getActivity().runOnUiThread(() -> updateMiniPlayerUI());
                }
            }

            @Override
            public void onPlaybackStateChanged(boolean isPlaying) {
                if (getActivity() != null) {
                    getActivity().runOnUiThread(() -> updateMiniPlayerUI());
                }
            }
        });
    }

    private void setupHeaderActions() {
        binding.btnMusicEq.setOnClickListener(v -> {
            EqualizerDialog dialog = new EqualizerDialog();
            dialog.show(getChildFragmentManager(), "EqualizerDialog");
        });

        binding.btnMusicSleep.setOnClickListener(v -> {
            SleepTimerDialog dialog = new SleepTimerDialog();
            dialog.show(getChildFragmentManager(), "SleepTimerDialog");
        });

        binding.btnMusicRescan.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT_TREE);
            safLauncher.launch(intent);
        });

        binding.editSearchMusic.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String query = s != null ? s.toString().trim().toLowerCase() : "";
                filterSongs(query);
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void loadLocalSongs() {
        Executors.newSingleThreadExecutor().execute(() -> {
            List<Song> songs = LocalMusicScanner.scanDeviceAudio(requireContext());
            this.allSongs = songs;

            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    if (binding == null) return;
                    if (songs.isEmpty()) {
                        binding.recyclerMusicSongs.setVisibility(View.GONE);
                        binding.emptyMusicView.setVisibility(View.VISIBLE);
                        binding.emptyMusicView.setEmptyState(
                                R.drawable.ic_music_stage,
                                "No Audio Files Found",
                                "Use the SAF rescan button above to select your music folder."
                        );
                    } else {
                        binding.recyclerMusicSongs.setVisibility(View.VISIBLE);
                        binding.emptyMusicView.setVisibility(View.GONE);
                        songAdapter.setSongs(songs);
                    }
                    updateMiniPlayerUI();
                });
            }
        });
    }

    private void filterSongs(String query) {
        if (query.isEmpty()) {
            songAdapter.setSongs(allSongs);
            return;
        }
        List<Song> filtered = new ArrayList<>();
        for (Song s : allSongs) {
            if ((s.getTitle() != null && s.getTitle().toLowerCase().contains(query)) ||
                (s.getArtist() != null && s.getArtist().toLowerCase().contains(query))) {
                filtered.add(s);
            }
        }
        songAdapter.setSongs(filtered);
    }

    private void updateMiniPlayerUI() {
        if (binding == null || playerManager == null) return;

        Song current = playerManager.getCurrentSong();
        if (current != null) {
            binding.textMiniTitle.setText(current.getTitle());
            binding.textMiniArtist.setText(current.getArtist());
            binding.imgMiniArt.startPulse();
        } else {
            binding.textMiniTitle.setText("No Track Selected");
            binding.textMiniArtist.setText("Tap to browse library");
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
