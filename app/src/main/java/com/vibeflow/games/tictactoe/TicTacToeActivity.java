package com.vibeflow.games.tictactoe;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.vibeflow.databinding.ActivityTictactoeBinding;
import com.vibeflow.themes.ThemeManager;

public class TicTacToeActivity extends AppCompatActivity {

    private ActivityTictactoeBinding binding;
    private final String[][] board = new String[3][3];
    private boolean isPlayerXTurn = true;
    private boolean isVsAi = true;
    private boolean isGameOver = false;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        ThemeManager.applyThemeToActivity(this);
        super.onCreate(savedInstanceState);
        binding = ActivityTictactoeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnTttClose.setOnClickListener(v -> finish());
        binding.btnTttRestart.setOnClickListener(v -> resetBoard());

        binding.btnModePvp.setOnClickListener(v -> {
            isVsAi = false;
            resetBoard();
            Toast.makeText(this, "PvP Mode Enabled", Toast.LENGTH_SHORT).show();
        });

        binding.btnModeAi.setOnClickListener(v -> {
            isVsAi = true;
            resetBoard();
            Toast.makeText(this, "VS Minimax AI Enabled", Toast.LENGTH_SHORT).show();
        });

        setupBoardButtons();
        resetBoard();
    }

    private void setupBoardButtons() {
        Button[][] buttons = {
                {binding.btn00, binding.btn01, binding.btn02},
                {binding.btn10, binding.btn11, binding.btn12},
                {binding.btn20, binding.btn21, binding.btn22}
        };

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                final int row = r;
                final int col = c;
                buttons[row][col].setOnClickListener(v -> handleCellClick(row, col));
            }
        }
    }

    private void handleCellClick(int row, int col) {
        if (isGameOver || !board[row][col].isEmpty()) return;

        String symbol = isPlayerXTurn ? "X" : "O";
        board[row][col] = symbol;
        updateBoardUI();

        if (checkWin(symbol)) {
            isGameOver = true;
            binding.textTttStatus.setText("Player " + symbol + " Wins! 🎉");
            return;
        }

        if (isBoardFull()) {
            isGameOver = true;
            binding.textTttStatus.setText("It's a Draw! 🤝");
            return;
        }

        isPlayerXTurn = !isPlayerXTurn;
        binding.textTttStatus.setText("Player " + (isPlayerXTurn ? "X" : "O") + "'s Turn");

        if (isVsAi && !isPlayerXTurn && !isGameOver) {
            makeAiMove();
        }
    }

    private void makeAiMove() {
        int bestScore = Integer.MIN_VALUE;
        int bestRow = -1;
        int bestCol = -1;

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (board[r][c].isEmpty()) {
                    board[r][c] = "O";
                    int score = minimax(board, 0, false);
                    board[r][c] = "";
                    if (score > bestScore) {
                        bestScore = score;
                        bestRow = r;
                        bestCol = c;
                    }
                }
            }
        }

        if (bestRow != -1 && bestCol != -1) {
            handleCellClick(bestRow, bestCol);
        }
    }

    private int minimax(String[][] b, int depth, boolean isMax) {
        if (checkWin("O")) return 10 - depth;
        if (checkWin("X")) return depth - 10;
        if (isBoardFull()) return 0;

        if (isMax) {
            int best = Integer.MIN_VALUE;
            for (int r = 0; r < 3; r++) {
                for (int c = 0; c < 3; c++) {
                    if (b[r][c].isEmpty()) {
                        b[r][c] = "O";
                        best = Math.max(best, minimax(b, depth + 1, false));
                        b[r][c] = "";
                    }
                }
            }
            return best;
        } else {
            int best = Integer.MAX_VALUE;
            for (int r = 0; r < 3; r++) {
                for (int c = 0; c < 3; c++) {
                    if (b[r][c].isEmpty()) {
                        b[r][c] = "X";
                        best = Math.min(best, minimax(b, depth + 1, true));
                        b[r][c] = "";
                    }
                }
            }
            return best;
        }
    }

    private boolean checkWin(String s) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0].equals(s) && board[i][1].equals(s) && board[i][2].equals(s)) return true;
            if (board[0][i].equals(s) && board[1][i].equals(s) && board[2][i].equals(s)) return true;
        }
        if (board[0][0].equals(s) && board[1][1].equals(s) && board[2][2].equals(s)) return true;
        return board[0][2].equals(s) && board[1][1].equals(s) && board[2][0].equals(s);
    }

    private boolean isBoardFull() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (board[r][c].isEmpty()) return false;
            }
        }
        return true;
    }

    private void resetBoard() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                board[r][c] = "";
            }
        }
        isPlayerXTurn = true;
        isGameOver = false;
        binding.textTttStatus.setText("Player X's Turn");
        updateBoardUI();
    }

    private void updateBoardUI() {
        Button[][] buttons = {
                {binding.btn00, binding.btn01, binding.btn02},
                {binding.btn10, binding.btn11, binding.btn12},
                {binding.btn20, binding.btn21, binding.btn22}
        };

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                buttons[r][c].setText(board[r][c]);
            }
        }
    }
}
