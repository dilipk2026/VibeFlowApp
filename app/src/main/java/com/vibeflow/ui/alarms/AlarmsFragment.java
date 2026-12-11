package com.vibeflow.ui.alarms;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.vibeflow.databinding.FragmentAlarmsBinding;
import com.vibeflow.notifications.TaskAlarmReceiver;
import java.util.Calendar;
import java.util.Locale;

public class AlarmsFragment extends Fragment {

    private FragmentAlarmsBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentAlarmsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.btnQuick15m.setOnClickListener(v -> setQuickAlarm(15, "+15 Min"));
        binding.btnQuick30m.setOnClickListener(v -> setQuickAlarm(30, "+30 Min"));
        binding.btnQuick1h.setOnClickListener(v -> setQuickAlarm(60, "+1 Hour"));

        binding.btnAddAlarm.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            new TimePickerDialog(requireContext(), (view1, hourOfDay, minute) -> {
                c.set(Calendar.HOUR_OF_DAY, hourOfDay);
                c.set(Calendar.MINUTE, minute);
                c.set(Calendar.SECOND, 0);

                scheduleAlarm(c.getTimeInMillis());
                String timeStr = String.format(Locale.getDefault(), "%02d:%02d", hourOfDay, minute);
                Toast.makeText(requireContext(), "Alarm set for " + timeStr, Toast.LENGTH_SHORT).show();
            }, c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE), false).show();
        });
    }

    private void setQuickAlarm(int minutesToAdd, String label) {
        long triggerAt = System.currentTimeMillis() + (minutesToAdd * 60 * 1000L);
        scheduleAlarm(triggerAt);
        Toast.makeText(requireContext(), "Quick Alarm (" + label + ") set!", Toast.LENGTH_SHORT).show();
    }

    private void scheduleAlarm(long triggerAtMillis) {
        AlarmManager alarmManager = (AlarmManager) requireContext().getSystemService(Context.ALARM_SERVICE);
        if (alarmManager != null) {
            Intent intent = new Intent(requireContext(), TaskAlarmReceiver.class);
            intent.putExtra(TaskAlarmReceiver.EXTRA_TASK_TITLE, "VibeFlow Quick Alarm");
            intent.putExtra(TaskAlarmReceiver.EXTRA_TASK_DESC, "Time for your session!");
            PendingIntent pendingIntent = PendingIntent.getBroadcast(
                    requireContext(),
                    (int) System.currentTimeMillis(),
                    intent,
                    PendingIntent.FLAG_IMMUTABLE
            );
            try {
                alarmManager.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerAtMillis, pendingIntent);
            } catch (SecurityException e) {
                alarmManager.set(AlarmManager.RTC_WAKEUP, triggerAtMillis, pendingIntent);
            }
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}