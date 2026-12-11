package com.vibeflow.ui.alarms.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.vibeflow.R;
import com.vibeflow.data.entity.AlarmEntity;
import com.vibeflow.ui.components.ModernSwitch;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class AlarmAdapter extends RecyclerView.Adapter<AlarmAdapter.AlarmViewHolder> {

    private List<AlarmEntity> alarms = new ArrayList<>();
    private final OnAlarmActionListener listener;

    public interface OnAlarmActionListener {
        void onToggleAlarm(AlarmEntity alarm, boolean isEnabled);
        void onDeleteAlarm(AlarmEntity alarm);
    }

    public AlarmAdapter(OnAlarmActionListener listener) {
        this.listener = listener;
    }

    public void setAlarms(List<AlarmEntity> alarms) {
        this.alarms = alarms != null ? alarms : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public AlarmViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_alarm, parent, false);
        return new AlarmViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AlarmViewHolder holder, int position) {
        AlarmEntity alarm = alarms.get(position);

        int hour = alarm.hour % 12;
        if (hour == 0) hour = 12;
        String amPm = alarm.hour >= 12 ? "PM" : "AM";
        String formattedTime = String.format(Locale.getDefault(), "%02d:%02d %s", hour, alarm.minute, amPm);

        holder.textTime.setText(formattedTime);
        holder.textTitle.setText(alarm.title != null && !alarm.title.isEmpty() ? alarm.title : "Alarm");
        holder.textRepeat.setText(alarm.repeatSchedule != null ? alarm.repeatSchedule : "One-time");

        holder.switchEnabled.setOnCheckedChangeListener(null);
        holder.switchEnabled.setChecked(alarm.isEnabled);
        holder.switchEnabled.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (listener != null) {
                listener.onToggleAlarm(alarm, isChecked);
            }
        });

        holder.btnDelete.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDeleteAlarm(alarm);
            }
        });
    }

    @Override
    public int getItemCount() {
        return alarms.size();
    }

    static class AlarmViewHolder extends RecyclerView.ViewHolder {
        TextView textTime, textTitle, textRepeat;
        ModernSwitch switchEnabled;
        ImageButton btnDelete;

        public AlarmViewHolder(@NonNull View itemView) {
            super(itemView);
            textTime = itemView.findViewById(R.id.text_alarm_time);
            textTitle = itemView.findViewById(R.id.text_alarm_title);
            textRepeat = itemView.findViewById(R.id.text_alarm_repeat);
            switchEnabled = itemView.findViewById(R.id.switch_alarm_enabled);
            btnDelete = itemView.findViewById(R.id.btn_alarm_delete);
        }
    }
}
