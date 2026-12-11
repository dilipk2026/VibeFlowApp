package com.vibeflow.ui.todo;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.vibeflow.databinding.DialogFocusTimerBinding;
import com.vibeflow.notifications.NotificationHelper;
import java.util.Locale;

public class FocusTimerDialog extends BottomSheetDialogFragment {

    private DialogFocusTimerBinding binding;
    private CountDownTimer countDownTimer;
    private long timerDurationMillis = 25 * 60 * 1000L; // default 25 min
    private long timeLeftMillis = timerDurationMillis;
    private boolean isTimerRunning = false;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = DialogFocusTimerBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        updateCountDownText();

        binding.btnModeStudy.setOnClickListener(v -> setDuration(25 * 60 * 1000L, "Study Mode"));
        binding.btnModeWork.setOnClickListener(v -> setDuration(45 * 60 * 1000L, "Work Mode"));
        binding.btnModeShortBreak.setOnClickListener(v -> setDuration(5 * 60 * 1000L, "Short Break Mode"));
        binding.btnModeLongBreak.setOnClickListener(v -> setDuration(15 * 60 * 1000L, "Long Break Mode"));

        binding.btnStartTimer.setOnClickListener(v -> startTimer());
        binding.btnPauseTimer.setOnClickListener(v -> pauseTimer());
        binding.btnResetTimer.setOnClickListener(v -> resetTimer());
    }

    private void setDuration(long durationMillis, String modeTitle) {
        pauseTimer();
        timerDurationMillis = durationMillis;
        timeLeftMillis = durationMillis;
        binding.textFocusTitle.setText("Focus Timer - " + modeTitle);
        updateCountDownText();
    }

    private void startTimer() {
        if (isTimerRunning) return;

        countDownTimer = new CountDownTimer(timeLeftMillis, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeLeftMillis = millisUntilFinished;
                updateCountDownText();
            }

            @Override
            public void onFinish() {
                isTimerRunning = false;
                updateCountDownText();
                NotificationHelper.createNotificationChannels(requireContext());
                NotificationHelper.showNotification(
                        requireContext(),
                        NotificationHelper.CHANNEL_FOCUS_TIMER,
                        2001,
                        "Focus Timer Complete!",
                        "Great job! Take a well-deserved break."
                );
            }
        }.start();

        isTimerRunning = true;
    }

    private void pauseTimer() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        isTimerRunning = false;
    }

    private void resetTimer() {
        pauseTimer();
        timeLeftMillis = timerDurationMillis;
        updateCountDownText();
    }

    private void updateCountDownText() {
        int minutes = (int) (timeLeftMillis / 1000) / 60;
        int seconds = (int) (timeLeftMillis / 1000) % 60;
        String timeFormatted = String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds);
        binding.textTimerCountdown.setText(timeFormatted);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        pauseTimer();
        binding = null;
    }
}