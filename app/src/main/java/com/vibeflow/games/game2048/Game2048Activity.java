package com.vibeflow.games.game2048;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.GridLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.vibeflow.databinding.ActivityGame2048Binding;
import com.vibeflow.games.GameStatsManager;
import com.vibeflow.themes.ThemeManager;
import java.util.Random;

public class Game2048Activity extends AppCompatActivity {

    private ActivityGame2048Binding binding;
    private final int[][] grid = new int[4][4];
    private final TextView[][] tileViews = new TextView[4][4];
    private int score = 0;
    private final Random random = new Random();

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        ThemeManager.applyThemeToActivity(this);
        super.onCreate(savedInstanceState);
        binding = ActivityGame2048Binding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btn2048Close.setOnClickListener(v -> finish());

        setupGridUI();
        startNewGame();

        binding.btn2048Up.setOnClickListener(v -> moveUp());
        binding.btn2048Down.setOnClickListener(v -> moveDown());
        binding.btn2048Left.setOnClickListener(v -> moveLeft());
        binding.btn2048Right.setOnClickListener(v -> moveRight());
    }

    private void setupGridUI() {
        GridLayout board = binding.grid2048Board;
        board.removeAllViews();

        int size = (int) (64 * getResources().getDisplayMetrics().density);
        int margin = (int) (4 * getResources().getDisplayMetrics().density);

        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                TextView tv = new TextView(this);
                GridLayout.LayoutParams params = new GridLayout.LayoutParams();
                params.width = size;
                params.height = size;
                params.setMargins(margin, margin, margin, margin);
                tv.setLayoutParams(params);
                tv.setGravity(Gravity.CENTER);
                tv.setTextSize(18);
                tv.setTypeface(null, android.graphics.Typeface.BOLD);
                tv.setBackgroundColor(Color.parseColor("#35415A"));
                tv.setTextColor(Color.WHITE);

                tileViews[r][c] = tv;
                board.addView(tv);
            }
        }
    }

    private void startNewGame() {
        score = 0;
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                grid[r][c] = 0;
            }
        }
        spawnRandomTile();
        spawnRandomTile();
        updateUI();
    }

    private void spawnRandomTile() {
        int emptyCount = 0;
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (grid[r][c] == 0) emptyCount++;
            }
        }
        if (emptyCount == 0) return;

        int targetIndex = random.nextInt(emptyCount);
        int index = 0;
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (grid[r][c] == 0) {
                    if (index == targetIndex) {
                        grid[r][c] = random.nextFloat() < 0.9f ? 2 : 4;
                        return;
                    }
                    index++;
                }
            }
        }
    }

    private void moveLeft() {
        boolean moved = false;
        for (int r = 0; r < 4; r++) {
            int[] row = grid[r];
            int[] newRow = new int[4];
            int pos = 0;
            for (int c = 0; c < 4; c++) {
                if (row[c] != 0) {
                    if (pos > 0 && newRow[pos - 1] == row[c]) {
                        newRow[pos - 1] *= 2;
                        score += newRow[pos - 1];
                        moved = true;
                    } else {
                        newRow[pos] = row[c];
                        if (pos != c) moved = true;
                        pos++;
                    }
                }
            }
            grid[r] = newRow;
        }
        if (moved) {
            spawnRandomTile();
            updateUI();
        }
    }

    private void moveRight() {
        // Reverse rows, move left, reverse back
        reverseRows();
        moveLeft();
        reverseRows();
        updateUI();
    }

    private void moveUp() {
        transposeGrid();
        moveLeft();
        transposeGrid();
        updateUI();
    }

    private void moveDown() {
        transposeGrid();
        moveRight();
        transposeGrid();
        updateUI();
    }

    private void reverseRows() {
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 2; c++) {
                int temp = grid[r][c];
                grid[r][c] = grid[r][3 - c];
                grid[r][3 - c] = temp;
            }
        }
    }

    private void transposeGrid() {
        for (int r = 0; r < 4; r++) {
            for (int c = r + 1; c < 4; c++) {
                int temp = grid[r][c];
                grid[r][c] = grid[c][r];
                grid[c][r] = temp;
            }
        }
    }

    private void updateUI() {
        binding.text2048Score.setText(String.valueOf(score));
        GameStatsManager.saveHighScore(this, "2048", score);
        int best = GameStatsManager.getHighScore(this, "2048");
        binding.text2048Best.setText(String.valueOf(best));

        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                int val = grid[r][c];
                TextView tv = tileViews[r][c];
                if (val == 0) {
                    tv.setText("");
                    tv.setBackgroundColor(Color.parseColor("#35415A"));
                } else {
                    tv.setText(String.valueOf(val));
                    tv.setBackgroundColor(getTileColor(val));
                }
            }
        }
    }

    private int getTileColor(int val) {
        switch (val) {
            case 2: return Color.parseColor("#7C3AED");
            case 4: return Color.parseColor("#5B21B6");
            case 8: return Color.parseColor("#00F0FF");
            case 16: return Color.parseColor("#00B8D4");
            case 32: return Color.parseColor("#FF007F");
            case 64: return Color.parseColor("#EC4899");
            case 128: return Color.parseColor("#34D399");
            case 256: return Color.parseColor("#FACC15");
            case 512: return Color.parseColor("#FB923C");
            case 1024: return Color.parseColor("#FB7185");
            case 2048: return Color.parseColor("#22C55E");
            default: return Color.parseColor("#38BDF8");
        }
    }
}
