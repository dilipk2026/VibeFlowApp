package com.vibeflow.games.numberpuzzle;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.vibeflow.databinding.ActivityNumberPuzzleBinding;
import com.vibeflow.themes.ThemeManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class NumberPuzzleActivity extends AppCompatActivity {

    private ActivityNumberPuzzleBinding binding;
    private final int[][] tiles = new int[4][4];
    private final Button[][] tileButtons = new Button[4][4];
    private int moves = 0;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        ThemeManager.applyThemeToActivity(this);
        super.onCreate(savedInstanceState);
        binding = ActivityNumberPuzzleBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnPuzzleClose.setOnClickListener(v -> finish());
        binding.btnPuzzleRestart.setOnClickListener(v -> resetPuzzle());

        setupGrid();
        resetPuzzle();
    }

    private void setupGrid() {
        GridLayout board = binding.gridNumberPuzzle;
        board.removeAllViews();

        int size = (int) (64 * getResources().getDisplayMetrics().density);

        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                final int row = r;
                final int col = c;

                Button btn = new Button(this);
                GridLayout.LayoutParams params = new GridLayout.LayoutParams();
                params.width = size;
                params.height = size;
                params.setMargins(2, 2, 2, 2);
                btn.setLayoutParams(params);
                btn.setTextSize(18);
                btn.setOnClickListener(v -> handleTileClick(row, col));

                tileButtons[r][c] = btn;
                board.addView(btn);
            }
        }
    }

    private void resetPuzzle() {
        List<Integer> list = new ArrayList<>();
        for (int i = 1; i <= 15; i++) list.add(i);
        list.add(0); // empty tile

        do {
            Collections.shuffle(list);
        } while (!isSolvable(list));

        int idx = 0;
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                tiles[r][c] = list.get(idx++);
            }
        }

        moves = 0;
        updateUI();
    }

    private boolean isSolvable(List<Integer> list) {
        int inversions = 0;
        int emptyRowFromBottom = 0;

        for (int i = 0; i < list.size(); i++) {
            int tile = list.get(i);
            if (tile == 0) {
                emptyRowFromBottom = 4 - (i / 4);
                continue;
            }
            for (int j = i + 1; j < list.size(); j++) {
                int next = list.get(j);
                if (next != 0 && tile > next) {
                    inversions++;
                }
            }
        }

        if (emptyRowFromBottom % 2 == 0) {
            return inversions % 2 != 0;
        } else {
            return inversions % 2 == 0;
        }
    }

    private void handleTileClick(int r, int c) {
        if (tiles[r][c] == 0) return;

        int emptyR = -1, emptyC = -1;
        if (r > 0 && tiles[r - 1][c] == 0) { emptyR = r - 1; emptyC = c; }
        else if (r < 3 && tiles[r + 1][c] == 0) { emptyR = r + 1; emptyC = c; }
        else if (c > 0 && tiles[r][c - 1] == 0) { emptyR = r; emptyC = c - 1; }
        else if (c < 3 && tiles[r][c + 1] == 0) { emptyR = r; emptyC = c + 1; }

        if (emptyR != -1 && emptyC != -1) {
            tiles[emptyR][emptyC] = tiles[r][c];
            tiles[r][c] = 0;
            moves++;
            updateUI();

            if (checkWin()) {
                Toast.makeText(this, "Congratulations! 15-Puzzle Solved in " + moves + " moves!", Toast.LENGTH_LONG).show();
            }
        }
    }

    private boolean checkWin() {
        int expected = 1;
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (r == 3 && c == 3) {
                    return tiles[r][c] == 0;
                }
                if (tiles[r][c] != expected++) return false;
            }
        }
        return true;
    }

    private void updateUI() {
        binding.textPuzzleStatus.setText("Moves: " + moves + " | Slide tiles into numerical order");

        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                int val = tiles[r][c];
                Button btn = tileButtons[r][c];
                if (val == 0) {
                    btn.setText("");
                    btn.setBackgroundColor(Color.parseColor("#1A2233"));
                } else {
                    btn.setText(String.valueOf(val));
                    btn.setBackgroundColor(Color.parseColor("#7C3AED"));
                }
            }
        }
    }
}
