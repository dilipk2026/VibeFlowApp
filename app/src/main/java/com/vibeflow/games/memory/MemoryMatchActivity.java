package com.vibeflow.games.memory;

import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.vibeflow.databinding.ActivityMemoryMatchBinding;
import com.vibeflow.themes.ThemeManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MemoryMatchActivity extends AppCompatActivity {

    private ActivityMemoryMatchBinding binding;
    private final String[] icons = {"🎵", "🚀", "⚡", "💎", "🔥", "🎧", "🌟", "🎨"};
    private final List<String> deck = new ArrayList<>();
    private final Button[] cardButtons = new Button[16];
    private final boolean[] cardMatched = new boolean[16];

    private int firstSelectedIndex = -1;
    private int secondSelectedIndex = -1;
    private boolean isBusy = false;
    private int moves = 0;
    private int matches = 0;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        ThemeManager.applyThemeToActivity(this);
        super.onCreate(savedInstanceState);
        binding = ActivityMemoryMatchBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnMemoryClose.setOnClickListener(v -> finish());
        binding.btnMemoryRestart.setOnClickListener(v -> resetGame());

        setupGrid();
        resetGame();
    }

    private void setupGrid() {
        GridLayout board = binding.gridMemoryBoard;
        board.removeAllViews();

        int size = (int) (60 * getResources().getDisplayMetrics().density);

        for (int i = 0; i < 16; i++) {
            final int index = i;
            Button btn = new Button(this);
            GridLayout.LayoutParams params = new GridLayout.LayoutParams();
            params.width = size;
            params.height = size;
            params.setMargins(4, 4, 4, 4);
            btn.setLayoutParams(params);
            btn.setTextSize(22);
            btn.setBackgroundColor(Color.parseColor("#35415A"));

            btn.setOnClickListener(v -> handleCardClick(index));
            cardButtons[i] = btn;
            board.addView(btn);
        }
    }

    private void resetGame() {
        deck.clear();
        for (String icon : icons) {
            deck.add(icon);
            deck.add(icon);
        }
        Collections.shuffle(deck);

        firstSelectedIndex = -1;
        secondSelectedIndex = -1;
        isBusy = false;
        moves = 0;
        matches = 0;

        for (int i = 0; i < 16; i++) {
            cardMatched[i] = false;
            cardButtons[i].setText("❓");
            cardButtons[i].setEnabled(true);
            cardButtons[i].setBackgroundColor(Color.parseColor("#35415A"));
        }

        updateStatusUI();
    }

    private void handleCardClick(int index) {
        if (isBusy || cardMatched[index] || index == firstSelectedIndex) return;

        cardButtons[index].setText(deck.get(index));
        cardButtons[index].setBackgroundColor(Color.parseColor("#1A2233"));

        if (firstSelectedIndex == -1) {
            firstSelectedIndex = index;
        } else {
            secondSelectedIndex = index;
            moves++;
            isBusy = true;
            updateStatusUI();

            if (deck.get(firstSelectedIndex).equals(deck.get(secondSelectedIndex))) {
                cardMatched[firstSelectedIndex] = true;
                cardMatched[secondSelectedIndex] = true;
                matches++;
                firstSelectedIndex = -1;
                secondSelectedIndex = -1;
                isBusy = false;
                updateStatusUI();

                if (matches == 8) {
                    Toast.makeText(this, "Victory! Memory Match Solved in " + moves + " moves!", Toast.LENGTH_LONG).show();
                }
            } else {
                new Handler(Looper.getMainLooper()).postDelayed(() -> {
                    if (binding != null) {
                        cardButtons[firstSelectedIndex].setText("❓");
                        cardButtons[secondSelectedIndex].setText("❓");
                        cardButtons[firstSelectedIndex].setBackgroundColor(Color.parseColor("#35415A"));
                        cardButtons[secondSelectedIndex].setBackgroundColor(Color.parseColor("#35415A"));
                        firstSelectedIndex = -1;
                        secondSelectedIndex = -1;
                        isBusy = false;
                    }
                }, 800);
            }
        }
    }

    private void updateStatusUI() {
        binding.textMemoryMoves.setText("Moves: " + moves + " | Matches: " + matches + "/8");
    }
}
