package com.vibeflow.ui.habits.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.vibeflow.R;
import com.vibeflow.data.entity.HabitEntity;
import java.util.ArrayList;
import java.util.List;

public class HabitAdapter extends RecyclerView.Adapter<HabitAdapter.HabitViewHolder> {

    private List<HabitEntity> habits = new ArrayList<>();
    private final OnHabitClickListener listener;

    public interface OnHabitClickListener {
        void onHabitCheckIn(HabitEntity habit);
    }

    public HabitAdapter(OnHabitClickListener listener) {
        this.listener = listener;
    }

    public void setHabits(List<HabitEntity> habits) {
        this.habits = habits != null ? habits : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public HabitViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_habit, parent, false);
        return new HabitViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HabitViewHolder holder, int position) {
        HabitEntity habit = habits.get(position);
        holder.title.setText(habit.title);
        holder.streak.setText("🔥 " + habit.streakDays + " Days Streak");

        if (habit.isCompletedToday) {
            holder.btnCheckIn.setText("Done ✓");
            holder.btnCheckIn.setEnabled(false);
        } else {
            holder.btnCheckIn.setText("Check In");
            holder.btnCheckIn.setEnabled(true);
        }

        holder.btnCheckIn.setOnClickListener(v -> {
            if (listener != null) {
                listener.onHabitCheckIn(habit);
            }
        });
    }

    @Override
    public int getItemCount() {
        return habits.size();
    }

    static class HabitViewHolder extends RecyclerView.ViewHolder {
        TextView title;
        TextView streak;
        Button btnCheckIn;

        public HabitViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.text_habit_title);
            streak = itemView.findViewById(R.id.text_habit_streak);
            btnCheckIn = itemView.findViewById(R.id.btn_complete_habit);
        }
    }
}