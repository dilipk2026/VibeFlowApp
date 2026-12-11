package com.vibeflow.games.reaction;

import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.vibeflow.databinding.ActivityReactionTestBinding;
import com.vibeflow.games.GameStatsManager;
import com.vibeflow.themes.ThemeManager;
import java.util.Random;

public class ReactionTestActivity extends AppCompatActivity {

    private ActivityReactionTestBinding binding;

    private enum State { READY, WAITING, CLICK_NOW, RESULT }
    private State currentState = State.READY;

    private long startTimeMs = 0;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Random random = new Random();
    private Runnable signalRunnable;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        ThemeManager.applyThemeToActivity(this);
        super.onCreate(savedInstanceState);
        binding = ActivityReactionTestBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnReactionClose.setOnClickListener(v -> finish());
        binding.containerReactionBg.setOnClickListener(v -> handleScreenClick());

        updateUI();
    }

    private void handleScreenClick() {
        switch (currentState) {
            case READY:
            case RESULT:
                startTest();
                break;
            case WAITING:
                // Early click penalty!
                handler.removeCallbacks(signalRunnable);
                currentState = State.READY;
                Toast.makeText(this, "Too early! Wait for GREEN signal.", Toast.LENGTH_SHORT).show();
                updateUI();
                break;
            case CLICK_NOW:
                long reactionMs = SystemClock.elapsedRealtime() - startTimeMs;
                currentState = State.RESULT;
                GameStatsManager.saveBestTimeMs(this, "reaction", reactionMs);
                binding.textReactionTitle.setText(reactionMs + " ms!");
                binding.textReactionDesc.setText("Great reaction time! Tap anywhere to try again.");
                binding.containerReactionBg.setBackgroundColor(Color.parseColor("#1E293B"));
                long best = GameStatsManager.getBestTimeMs(this, "reaction");
                binding.textReactionResult.setText("Best Reaction: " + best + " ms");
                break;
        }
    }

    private void startTest() {
        currentState = State.WAITING;
        binding.containerReactionBg.setBackgroundColor(Color.parseColor("#EF4444")); // RED
        binding.textReactionTitle.setText("Wait for Green...");
        binding.textReactionDesc.setText("Do not tap yet!");

        long delay = 1500 + random.nextInt(2500); // 1.5s - 4s
        signalRunnable = () -> {
            currentState = State.CLICK_NOW;
            startTimeMs = SystemClock.elapsedRealtime();
            binding.containerReactionBg.setBackgroundColor(Color.parseColor("#22C55E")); // GREEN
            binding.textReactionTitle.setText("TAP NOW!");
            binding.textReactionDesc.setText("Tap the screen as fast as possible!");
        };
        handler.postDelayed(signalRunnable, delay);
    }

    private void updateUI() {
        binding.containerReactionBg.setBackgroundColor(Color.parseColor("#1E293B"));
        binding.textReactionTitle.setText("Tap to Start Test");
        binding.textReactionDesc.setText("When the screen turns GREEN, tap as fast as you can!");
        long best = GameStatsManager.getBestTimeMs(this, "reaction");
        binding.textReactionResult.setText(best > 0 ? "Best Reaction: " + best + " ms" : "Best Reaction: -- ms");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (handler != null && signalRunnable != null) {
            handler.removeCallbacks(signalRunnable);
        }
    }
}
