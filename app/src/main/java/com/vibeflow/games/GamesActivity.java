package com.vibeflow.games;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.vibeflow.databinding.ActivityGamesBinding;
import com.vibeflow.games.game2048.Game2048Activity;
import com.vibeflow.games.memory.MemoryMatchActivity;
import com.vibeflow.games.numberpuzzle.NumberPuzzleActivity;
import com.vibeflow.games.reaction.ReactionTestActivity;
import com.vibeflow.games.sudoku.SudokuActivity;
import com.vibeflow.games.tictactoe.TicTacToeActivity;
import com.vibeflow.themes.ThemeManager;

public class GamesActivity extends AppCompatActivity {

    private ActivityGamesBinding binding;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        ThemeManager.applyThemeToActivity(this);
        super.onCreate(savedInstanceState);
        binding = ActivityGamesBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnGamesClose.setOnClickListener(v -> finish());

        // 1. Tic-Tac-Toe
        binding.btnPlayTictactoe.setOnClickListener(v -> {
            startActivity(new Intent(this, TicTacToeActivity.class));
        });
        binding.cardGameTictactoe.setOnClickListener(v -> {
            startActivity(new Intent(this, TicTacToeActivity.class));
        });

        // 2. 2048
        binding.btnPlay2048.setOnClickListener(v -> {
            startActivity(new Intent(this, Game2048Activity.class));
        });
        binding.cardGame2048.setOnClickListener(v -> {
            startActivity(new Intent(this, Game2048Activity.class));
        });

        // 3. Sudoku
        binding.btnPlaySudoku.setOnClickListener(v -> {
            startActivity(new Intent(this, SudokuActivity.class));
        });
        binding.cardGameSudoku.setOnClickListener(v -> {
            startActivity(new Intent(this, SudokuActivity.class));
        });

        // 4. Memory Match
        binding.btnPlayMemory.setOnClickListener(v -> {
            startActivity(new Intent(this, MemoryMatchActivity.class));
        });
        binding.cardGameMemory.setOnClickListener(v -> {
            startActivity(new Intent(this, MemoryMatchActivity.class));
        });

        // 5. Reaction Test
        binding.btnPlayReaction.setOnClickListener(v -> {
            startActivity(new Intent(this, ReactionTestActivity.class));
        });
        binding.cardGameReaction.setOnClickListener(v -> {
            startActivity(new Intent(this, ReactionTestActivity.class));
        });

        // 6. Number Puzzle
        binding.btnPlayNumberPuzzle.setOnClickListener(v -> {
            startActivity(new Intent(this, NumberPuzzleActivity.class));
        });
        binding.cardGameNumberPuzzle.setOnClickListener(v -> {
            startActivity(new Intent(this, NumberPuzzleActivity.class));
        });

        loadStatsUI();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadStatsUI();
    }

    private void loadStatsUI() {
        if (binding == null) return;
        int best2048 = GameStatsManager.getHighScore(this, "2048");
        binding.textScore2048.setText("Best Score: " + best2048);

        long bestReaction = GameStatsManager.getBestTimeMs(this, "reaction");
        if (bestReaction > 0) {
            binding.textScoreReaction.setText("Best Reaction: " + bestReaction + " ms");
        } else {
            binding.textScoreReaction.setText("Best Reaction: -- ms");
        }
    }
}
