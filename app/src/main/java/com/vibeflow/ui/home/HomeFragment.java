package com.vibeflow.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.vibeflow.data.database.AppDatabase;
import com.vibeflow.databinding.FragmentHomeBinding;
import com.vibeflow.player.MusicPlayerManager;
import com.vibeflow.ui.music.AmbientSoundDialog;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        AppDatabase.getDatabase(requireContext()).taskDao().getAllTasks().observe(getViewLifecycleOwner(), tasks -> {
            if (binding == null) return;
            if (tasks != null && !tasks.isEmpty()) {
                int total = tasks.size();
                int completed = 0;
                for (var task : tasks) {
                    if (task.isCompleted) completed++;
                }
                int pct = (completed * 100) / total;
                binding.progressTodayTasks.setProgress(pct);
                binding.textTaskStats.setText(pct + "% Completed (" + completed + "/" + total + " tasks)");
            } else {
                binding.progressTodayTasks.setProgress(0);
                binding.textTaskStats.setText("0% Completed • Add tasks to get started!");
            }
        });

        binding.btnOpenInsights.setOnClickListener(v -> {
            ProductivityInsightsDialog dialog = new ProductivityInsightsDialog();
            dialog.show(getChildFragmentManager(), "ProductivityInsights");
        });

        binding.btnOpenAmbient.setOnClickListener(v -> {
            AmbientSoundDialog dialog = new AmbientSoundDialog();
            dialog.show(getChildFragmentManager(), "AmbientSounds");
        });

        binding.btnQuickPlay.setOnClickListener(v -> {
            MusicPlayerManager playerManager = MusicPlayerManager.getInstance(requireContext());
            playerManager.togglePlayPause();
            binding.btnQuickPlay.setImageResource(
                    playerManager.isPlaying() ? android.R.drawable.ic_media_pause : android.R.drawable.ic_media_play
            );
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
