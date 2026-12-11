package com.vibeflow.ui.music.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.vibeflow.R;
import com.vibeflow.data.media.Song;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class SongAdapter extends RecyclerView.Adapter<SongAdapter.SongViewHolder> {

    private List<Song> songs = new ArrayList<>();
    private final OnSongClickListener listener;

    public interface OnSongClickListener {
        void onSongClick(Song song, int position);
    }

    public SongAdapter(OnSongClickListener listener) {
        this.listener = listener;
    }

    public void setSongs(List<Song> songs) {
        this.songs = songs != null ? songs : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public SongViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_song, parent, false);
        return new SongViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SongViewHolder holder, int position) {
        Song song = songs.get(position);
        holder.title.setText(song.getTitle());
        holder.artist.setText(song.getArtist());

        long minutes = (song.getDuration() / 1000) / 60;
        long seconds = (song.getDuration() / 1000) % 60;
        holder.duration.setText(String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds));

        if (song.getAlbumArtUri() != null) {
            Glide.with(holder.itemView.getContext())
                    .load(song.getAlbumArtUri())
                    .placeholder(R.drawable.cover_default_1)
                    .error(R.drawable.cover_default_1)
                    .into(holder.cover);
        } else {
            holder.cover.setImageResource(R.drawable.cover_default_1);
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onSongClick(song, position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return songs.size();
    }

    static class SongViewHolder extends RecyclerView.ViewHolder {
        ImageView cover;
        TextView title;
        TextView artist;
        TextView duration;

        public SongViewHolder(@NonNull View itemView) {
            super(itemView);
            cover = itemView.findViewById(R.id.img_song_cover);
            title = itemView.findViewById(R.id.text_song_title);
            artist = itemView.findViewById(R.id.text_song_artist);
            duration = itemView.findViewById(R.id.text_song_duration);
        }
    }
}