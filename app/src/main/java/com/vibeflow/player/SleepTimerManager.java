package com.vibeflow.player;

import android.content.Context;
import android.os.CountDownTimer;
import java.util.Locale;

public class SleepTimerManager {

    private static CountDownTimer timer;
    private static long remainingTimeMs = 0;
    private static boolean isRunning = false;

    public interface OnTimerListener {
        void onTick(long remainingMs, String formattedTime);
        void onFinish();
    }

    private static OnTimerListener listener;

    public static void startTimer(Context context, long durationMs, OnTimerListener timerListener) {
        cancelTimer();
        listener = timerListener;
        isRunning = true;

        timer = new CountDownTimer(durationMs, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                remainingTimeMs = millisUntilFinished;
                long minutes = millisUntilFinished / 1000 / 60;
                long seconds = (millisUntilFinished / 1000) % 60;
                String formatted = String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds);

                if (listener != null) {
                    listener.onTick(millisUntilFinished, formatted);
                }
            }

            @Override
            public void onFinish() {
                isRunning = false;
                remainingTimeMs = 0;
                if (context != null) {
                    MusicPlayerManager.getInstance(context).getPlayer().pause();
                }
                if (listener != null) {
                    listener.onFinish();
                }
            }
        }.start();
    }

    public static void cancelTimer() {
        if (timer != null) {
            timer.cancel();
            timer = null;
        }
        isRunning = false;
        remainingTimeMs = 0;
    }

    public static boolean isRunning() {
        return isRunning;
    }

    public static long getRemainingTimeMs() {
        return remainingTimeMs;
    }
}
