package com.vibeflow.games.sudoku;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.vibeflow.databinding.ActivitySudokuBinding;
import com.vibeflow.themes.ThemeManager;

public class SudokuActivity extends AppCompatActivity {

    private ActivitySudokuBinding binding;
    private final TextView[][] cells = new TextView[9][9];
    private final int[][] puzzle = {
            {5, 3, 0, 0, 7, 0, 0, 0, 0},
            {6, 0, 0, 1, 9, 5, 0, 0, 0},
            {0, 9, 8, 0, 0, 0, 0, 6, 0},
            {8, 0, 0, 0, 6, 0, 0, 0, 3},
            {4, 0, 0, 8, 0, 3, 0, 0, 1},
            {7, 0, 0, 0, 2, 0, 0, 0, 6},
            {0, 6, 0, 0, 0, 0, 2, 8, 0},
            {0, 0, 0, 4, 1, 9, 0, 0, 5},
            {0, 0, 0, 0, 8, 0, 0, 7, 9}
    };
    private final int[][] solution = {
            {5, 3, 4, 6, 7, 8, 9, 1, 2},
            {6, 7, 2, 1, 9, 5, 3, 4, 8},
            {1, 9, 8, 3, 4, 2, 5, 6, 7},
            {8, 5, 9, 7, 6, 1, 4, 2, 3},
            {4, 2, 6, 8, 5, 3, 7, 9, 1},
            {7, 1, 3, 9, 2, 4, 8, 5, 6},
            {9, 6, 1, 5, 3, 7, 2, 8, 4},
            {2, 8, 7, 4, 1, 9, 6, 3, 5},
            {3, 4, 5, 2, 8, 6, 1, 7, 9}
    };

    private int selectedRow = -1;
    private int selectedCol = -1;
    private int mistakes = 0;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        ThemeManager.applyThemeToActivity(this);
        super.onCreate(savedInstanceState);
        binding = ActivitySudokuBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnSudokuClose.setOnClickListener(v -> finish());

        setupGrid();
        setupNumberPad();
    }

    private void setupGrid() {
        GridLayout board = binding.gridSudokuBoard;
        board.removeAllViews();

        int size = (int) (32 * getResources().getDisplayMetrics().density);

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                final int row = r;
                final int col = c;

                TextView tv = new TextView(this);
                GridLayout.LayoutParams params = new GridLayout.LayoutParams();
                params.width = size;
                params.height = size;
                params.setMargins(1, 1, 1, 1);
                tv.setLayoutParams(params);
                tv.setGravity(Gravity.CENTER);
                tv.setTextSize(14);
                tv.setTypeface(null, android.graphics.Typeface.BOLD);

                if (puzzle[row][col] != 0) {
                    tv.setText(String.valueOf(puzzle[row][col]));
                    tv.setTextColor(Color.parseColor("#F5F7FF"));
                    tv.setBackgroundColor(Color.parseColor("#1A2233"));
                } else {
                    tv.setText("");
                    tv.setTextColor(Color.parseColor("#00F0FF"));
                    tv.setBackgroundColor(Color.parseColor("#0B0D14"));
                    tv.setOnClickListener(v -> selectCell(row, col));
                }

                cells[row][col] = tv;
                board.addView(tv);
            }
        }
    }

    private void selectCell(int r, int c) {
        if (selectedRow >= 0 && selectedCol >= 0 && puzzle[selectedRow][selectedCol] == 0) {
            cells[selectedRow][selectedCol].setBackgroundColor(Color.parseColor("#0B0D14"));
        }
        selectedRow = r;
        selectedCol = c;
        cells[r][c].setBackgroundColor(Color.parseColor("#35415A"));
    }

    private void setupNumberPad() {
        Button[] numButtons = {
                binding.btnNum1, binding.btnNum2, binding.btnNum3,
                binding.btnNum4, binding.btnNum5, binding.btnNum6,
                binding.btnNum7, binding.btnNum8, binding.btnNum9
        };

        for (int i = 0; i < 9; i++) {
            final int num = i + 1;
            numButtons[i].setOnClickListener(v -> enterNumber(num));
        }
    }

    private void enterNumber(int num) {
        if (selectedRow < 0 || selectedCol < 0 || puzzle[selectedRow][selectedCol] != 0) return;

        if (solution[selectedRow][selectedCol] == num) {
            cells[selectedRow][selectedCol].setText(String.valueOf(num));
            cells[selectedRow][selectedCol].setTextColor(Color.parseColor("#22C55E"));
            checkCompletion();
        } else {
            mistakes++;
            binding.textSudokuMistakes.setText("Mistakes: " + mistakes + "/3");
            Toast.makeText(this, "Incorrect number!", Toast.LENGTH_SHORT).show();
            if (mistakes >= 3) {
                Toast.makeText(this, "Game Over! 3 Mistakes Reached.", Toast.LENGTH_LONG).show();
            }
        }
    }

    private void checkCompletion() {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                String text = cells[r][c].getText().toString();
                if (text.isEmpty() || Integer.parseInt(text) != solution[r][c]) {
                    return;
                }
            }
        }
        Toast.makeText(this, "Congratulations! Sudoku Solved! 🎉", Toast.LENGTH_LONG).show();
    }
}
