package com.vibeflow.player;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PlaylistManager {

    private static final String PREFS_NAME = "vibeflow_playlists_prefs";
    private static final String KEY_PLAYLIST_NAMES = "key_playlist_names";

    public static List<String> getPlaylists(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        Set<String> set = prefs.getStringSet(KEY_PLAYLIST_NAMES, new HashSet<>());
        return new ArrayList<>(set);
    }

    public static void createPlaylist(Context context, String name) {
        if (context == null || name == null || name.trim().isEmpty()) return;
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        Set<String> set = new HashSet<>(prefs.getStringSet(KEY_PLAYLIST_NAMES, new HashSet<>()));
        set.add(name.trim());
        prefs.edit().putStringSet(KEY_PLAYLIST_NAMES, set).apply();
    }

    public static void deletePlaylist(Context context, String name) {
        if (context == null || name == null) return;
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        Set<String> set = new HashSet<>(prefs.getStringSet(KEY_PLAYLIST_NAMES, new HashSet<>()));
        set.remove(name);
        prefs.edit().putStringSet(KEY_PLAYLIST_NAMES, set).remove("playlist_" + name).apply();
    }

    public static List<String> getSongsInPlaylist(Context context, String playlistName) {
        List<String> list = new ArrayList<>();
        if (context == null || playlistName == null) return list;
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        String json = prefs.getString("playlist_" + playlistName, "[]");
        try {
            JSONArray array = new JSONArray(json);
            for (int i = 0; i < array.length(); i++) {
                list.add(array.getString(i));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void addSongToPlaylist(Context context, String playlistName, String songPath) {
        if (context == null || playlistName == null || songPath == null) return;
        List<String> songs = getSongsInPlaylist(context, playlistName);
        if (!songs.contains(songPath)) {
            songs.add(songPath);
            savePlaylistSongs(context, playlistName, songs);
        }
    }

    private static void savePlaylistSongs(Context context, String playlistName, List<String> songs) {
        JSONArray array = new JSONArray();
        for (String song : songs) {
            array.put(song);
        }
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .edit()
                .putString("playlist_" + playlistName, array.toString())
                .apply();
    }
}
