package com.vibeflow.data.media;

import android.net.Uri;

public class Song {
    private final long id;
    private final String title;
    private final String artist;
    private final String album;
    private final long duration;
    private final Uri uri;
    private final Uri albumArtUri;

    public Song(long id, String title, String artist, String album, long duration, Uri uri, Uri albumArtUri) {
        this.id = id;
        this.title = title != null ? title : "Unknown Track";
        this.artist = artist != null ? artist : "Unknown Artist";
        this.album = album != null ? album : "Unknown Album";
        this.duration = duration;
        this.uri = uri;
        this.albumArtUri = albumArtUri;
    }

    public long getId() { return id; }
    public String getTitle() { return title; }
    public String getArtist() { return artist; }
    public String getAlbum() { return album; }
    public long getDuration() { return duration; }
    public Uri getUri() { return uri; }
    public Uri getAlbumArtUri() { return albumArtUri; }
}