package com.vibeflow.ui.focus;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.vibeflow.databinding.FragmentFocusBinding;
import com.vibeflow.ui.music.AmbientSoundDialog;
import com.vibeflow.ui.todo.FocusTimerManager;

public class FocusFragment extends Fragment {

    private FragmentFocusBinding binding;
    private final FocusTimerManager timerManager = FocusTimerManager.getInstance();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentFocusBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        updateTimerUI();

        timerManager.setListener(new FocusTimerManager.TimerListener() {
            @Override
            public void onTick(long timeLeftMillis, String formattedTime) {
                if (binding != null) {
                    binding.textFocusCountdown.setText(formattedTime);
                }
            }

            @Override
            public void onFinish() {
                if (binding != null) {
                    updateTimerUI();
                }
            }
        });

        binding.btnFocusHistory.setOnClickListener(v -> {
            FocusHistoryDialog dialog = new FocusHistoryDialog();
            dialog.show(getChildFragmentManager(), "FocusHistoryDialog");
        });

        binding.btnFocusStudy.setOnClickListener(v -> {
            timerManager.setDuration(requireContext(), 25 * 60 * 1000L, "Study Session");
            updateTimerUI();
        });

        binding.btnFocusWork.setOnClickListener(v -> {
            timerManager.setDuration(requireContext(), 45 * 60 * 1000L, "Work Session");
            updateTimerUI();
        });

        binding.btnFocusBreak.setOnClickListener(v -> {
            timerManager.setDuration(requireContext(), 5 * 60 * 1000L, "Short Break");
            updateTimerUI();
        });

        binding.btnFocusRest.setOnClickListener(v -> {
            timerManager.setDuration(requireContext(), 15 * 60 * 1000L, "Long Rest");
            updateTimerUI();
        });

        binding.btnFocusStart.setOnClickListener(v -> {
            timerManager.startTimer(requireContext());
            updateTimerUI();
        });

        binding.btnFocusPause.setOnClickListener(v -> {
            timerManager.pauseTimer(requireContext());
            updateTimerUI();
        });

        binding.btnFocusReset.setOnClickListener(v -> {
            timerManager.resetTimer(requireContext());
            updateTimerUI();
        });

        binding.btnFocusAmbient.setOnClickListener(v -> {
            AmbientSoundDialog dialog = new AmbientSoundDialog();
            dialog.show(getChildFragmentManager(), "AmbientSoundsFocus");
        });
    }

    private void updateTimerUI() {
        if (binding == null) return;
        binding.textFocusMode.setText(timerManager.getModeName());
        binding.textFocusCountdown.setText(timerManager.getFormattedTime());
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
