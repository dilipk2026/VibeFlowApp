package com.vibeflow.games;

import android.content.Context;
import android.content.SharedPreferences;

public class GameStatsManager {

    private static final String PREFS_NAME = "vibeflow_game_stats";

    public static int getHighScore(Context context, String gameKey) {
        if (context == null) return 0;
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        return prefs.getInt("high_score_" + gameKey, 0);
    }

    public static void saveHighScore(Context context, String gameKey, int score) {
        if (context == null) return;
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        int current = prefs.getInt("high_score_" + gameKey, 0);
        if (score > current) {
            prefs.edit().putInt("high_score_" + gameKey, score).apply();
        }
    }

    public static long getBestTimeMs(Context context, String gameKey) {
        if (context == null) return 0;
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        return prefs.getLong("best_time_" + gameKey, 0);
    }

    public static void saveBestTimeMs(Context context, String gameKey, long timeMs) {
        if (context == null || timeMs <= 0) return;
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        long current = prefs.getLong("best_time_" + gameKey, 0);
        if (current == 0 || timeMs < current) {
            prefs.edit().putLong("best_time_" + gameKey, timeMs).apply();
        }
    }

    public static void incrementGamesPlayed(Context context, String gameKey) {
        if (context == null) return;
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        int current = prefs.getInt("played_" + gameKey, 0);
        prefs.edit().putInt("played_" + gameKey, current + 1).apply();
    }

    public static int getGamesPlayed(Context context, String gameKey) {
        if (context == null) return 0;
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        return prefs.getInt("played_" + gameKey, 0);
    }
}
