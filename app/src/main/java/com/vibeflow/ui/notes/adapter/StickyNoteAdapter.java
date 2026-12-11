package com.vibeflow.ui.notes.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.vibeflow.R;
import com.vibeflow.data.entity.StickyNoteEntity;
import java.util.ArrayList;
import java.util.List;

public class StickyNoteAdapter extends RecyclerView.Adapter<StickyNoteAdapter.NoteViewHolder> {

    private List<StickyNoteEntity> notes = new ArrayList<>();
    private final OnNoteClickListener listener;

    public interface OnNoteClickListener {
        void onDeleteClick(StickyNoteEntity note);
    }

    public StickyNoteAdapter(OnNoteClickListener listener) {
        this.listener = listener;
    }

    public void setNotes(List<StickyNoteEntity> notes) {
        this.notes = notes != null ? notes : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public NoteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_sticky_note, parent, false);
        return new NoteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NoteViewHolder holder, int position) {
        StickyNoteEntity note = notes.get(position);
        holder.content.setText(note.content);

        try {
            holder.card.setCardBackgroundColor(Color.parseColor(note.colorHex));
        } catch (Exception e) {
            holder.card.setCardBackgroundColor(Color.parseColor("#FFF59D"));
        }

        holder.btnDelete.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDeleteClick(note);
            }
        });
    }

    @Override
    public int getItemCount() {
        return notes.size();
    }

    static class NoteViewHolder extends RecyclerView.ViewHolder {
        MaterialCardView card;
        TextView content;
        ImageButton btnDelete;

        public NoteViewHolder(@NonNull View itemView) {
            super(itemView);
            card = itemView.findViewById(R.id.card_sticky_note);
            content = itemView.findViewById(R.id.text_note_content);
            btnDelete = itemView.findViewById(R.id.btn_delete_note);
        }
    }
}