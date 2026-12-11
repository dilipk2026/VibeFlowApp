package com.vibeflow.ui.music;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.vibeflow.databinding.DialogSleepTimerBinding;
import com.vibeflow.player.SleepTimerManager;
import com.vibeflow.ui.components.GlassBottomSheet;

public class SleepTimerDialog extends GlassBottomSheet {

    private DialogSleepTimerBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = DialogSleepTimerBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.btnSleep15.setOnClickListener(v -> startSleepTimer(15 * 60 * 1000L, "15 minutes"));
        binding.btnSleep30.setOnClickListener(v -> startSleepTimer(30 * 60 * 1000L, "30 minutes"));
        binding.btnSleep45.setOnClickListener(v -> startSleepTimer(45 * 60 * 1000L, "45 minutes"));
        binding.btnSleep60.setOnClickListener(v -> startSleepTimer(60 * 60 * 1000L, "60 minutes"));

        binding.btnCancelSleepTimer.setOnClickListener(v -> {
            SleepTimerManager.cancelTimer();
            Toast.makeText(requireContext(), "Sleep Timer Cancelled", Toast.LENGTH_SHORT).show();
            dismiss();
        });
    }

    private void startSleepTimer(long durationMs, String label) {
        SleepTimerManager.startTimer(requireContext(), durationMs, new SleepTimerManager.OnTimerListener() {
            @Override
            public void onTick(long remainingMs, String formattedTime) {}

            @Override
            public void onFinish() {
                if (getContext() != null) {
                    Toast.makeText(getContext(), "Sleep Timer Expired - Playback Paused", Toast.LENGTH_SHORT).show();
                }
            }
        });
        Toast.makeText(requireContext(), "Sleep Timer set for " + label, Toast.LENGTH_SHORT).show();
        dismiss();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
