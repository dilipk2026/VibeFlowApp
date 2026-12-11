package com.vibeflow.ui.todo;

import android.content.Context;
import android.os.CountDownTimer;
import com.vibeflow.data.database.AppDatabase;
import com.vibeflow.data.entity.FocusSessionEntity;
import com.vibeflow.notifications.NotificationHelper;
import com.vibeflow.widget.WidgetUtils;
import java.util.Locale;
import java.util.concurrent.Executors;

public class FocusTimerManager {

    private static FocusTimerManager instance;
    private CountDownTimer countDownTimer;
    private long durationMillis = 25 * 60 * 1000L;
    private long timeLeftMillis = durationMillis;
    private boolean isRunning = false;
    private String modeName = "Study Mode";

    public interface TimerListener {
        void onTick(long timeLeftMillis, String formattedTime);
        void onFinish();
    }

    private TimerListener listener;

    public static synchronized FocusTimerManager getInstance() {
        if (instance == null) {
            instance = new FocusTimerManager();
        }
        return instance;
    }

    private FocusTimerManager() {}

    public void setListener(TimerListener listener) {
        this.listener = listener;
    }

    public synchronized void startTimer(Context context) {
        if (isRunning) return;

        countDownTimer = new CountDownTimer(timeLeftMillis, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeLeftMillis = millisUntilFinished;
                if (listener != null) {
                    listener.onTick(timeLeftMillis, getFormattedTime());
                }
                WidgetUtils.notifyAllWidgetsChanged(context);
            }

            @Override
            public void onFinish() {
                isRunning = false;
                long sessionDurationMins = durationMillis / 1000 / 60;
                timeLeftMillis = durationMillis;

                if (context != null) {
                    Executors.newSingleThreadExecutor().execute(() -> {
                        AppDatabase db = AppDatabase.getDatabase(context.getApplicationContext());
                        db.focusSessionDao().insert(new FocusSessionEntity(modeName, (int) sessionDurationMins, System.currentTimeMillis(), true));
                    });

                    NotificationHelper.createNotificationChannels(context);
                    NotificationHelper.showNotification(
                            context,
                            NotificationHelper.CHANNEL_FOCUS_TIMER,
                            2001,
                            "Focus Session Complete!",
                            "Great job completing your " + modeName + "! Take a break."
                    );
                    WidgetUtils.notifyAllWidgetsChanged(context);
                }

                if (listener != null) {
                    listener.onFinish();
                }
            }
        }.start();

        isRunning = true;
        WidgetUtils.notifyAllWidgetsChanged(context);
    }

    public synchronized void pauseTimer(Context context) {
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        isRunning = false;
        WidgetUtils.notifyAllWidgetsChanged(context);
    }

    public synchronized void resetTimer(Context context) {
        pauseTimer(context);
        timeLeftMillis = durationMillis;
        WidgetUtils.notifyAllWidgetsChanged(context);
    }

    public synchronized void setDuration(Context context, long durationMs, String name) {
        pauseTimer(context);
        this.durationMillis = durationMs;
        this.timeLeftMillis = durationMs;
        this.modeName = name;
        WidgetUtils.notifyAllWidgetsChanged(context);
    }

    public String getFormattedTime() {
        int minutes = (int) (timeLeftMillis / 1000) / 60;
        int seconds = (int) (timeLeftMillis / 1000) % 60;
        return String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds);
    }

    public long getTimeLeftMillis() { return timeLeftMillis; }
    public boolean isRunning() { return isRunning; }
    public String getModeName() { return modeName; }
}
