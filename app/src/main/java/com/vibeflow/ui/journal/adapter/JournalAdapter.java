package com.vibeflow.ui.journal.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.vibeflow.R;
import com.vibeflow.data.entity.JournalEntity;
import java.util.ArrayList;
import java.util.List;

public class JournalAdapter extends RecyclerView.Adapter<JournalAdapter.JournalViewHolder> {

    private List<JournalEntity> entries = new ArrayList<>();

    public void setEntries(List<JournalEntity> entries) {
        this.entries = entries != null ? entries : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public JournalViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_journal, parent, false);
        return new JournalViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull JournalViewHolder holder, int position) {
        JournalEntity entry = entries.get(position);
        holder.title.setText(entry.title);
        holder.content.setText(entry.content);
        holder.mood.setText(entry.moodTag != null ? entry.moodTag : "Focused");
    }

    @Override
    public int getItemCount() {
        return entries.size();
    }

    static class JournalViewHolder extends RecyclerView.ViewHolder {
        TextView title;
        TextView content;
        TextView mood;

        public JournalViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.text_journal_title);
            content = itemView.findViewById(R.id.text_journal_content);
            mood = itemView.findViewById(R.id.text_mood_tag);
        }
    }
}