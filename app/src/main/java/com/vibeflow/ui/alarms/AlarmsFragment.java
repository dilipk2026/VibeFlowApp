package com.vibeflow.ui.alarms;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.vibeflow.R;
import com.vibeflow.data.database.AppDatabase;
import com.vibeflow.data.entity.AlarmEntity;
import com.vibeflow.databinding.FragmentAlarmsBinding;
import com.vibeflow.ui.alarms.adapter.AlarmAdapter;
import java.util.List;
import java.util.concurrent.Executors;

public class AlarmsFragment extends Fragment {

    private FragmentAlarmsBinding binding;
    private AlarmAdapter alarmAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentAlarmsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        alarmAdapter = new AlarmAdapter(new AlarmAdapter.OnAlarmActionListener() {
            @Override
            public void onToggleAlarm(AlarmEntity alarm, boolean isEnabled) {
                Executors.newSingleThreadExecutor().execute(() -> {
                    alarm.isEnabled = isEnabled;
                    AppDatabase.getDatabase(requireContext()).alarmDao().update(alarm);
                });
            }

            @Override
            public void onDeleteAlarm(AlarmEntity alarm) {
                Executors.newSingleThreadExecutor().execute(() -> {
                    AppDatabase.getDatabase(requireContext()).alarmDao().delete(alarm);
                    requireActivity().runOnUiThread(() -> {
                        Toast.makeText(requireContext(), "Alarm Deleted", Toast.LENGTH_SHORT).show();
                        loadAlarms();
                    });
                });
            }
        });

        binding.recyclerAlarms.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerAlarms.setAdapter(alarmAdapter);

        binding.btnAddAlarm.setOnClickListener(v -> {
            AddAlarmBottomSheet sheet = AddAlarmBottomSheet.newInstance(this::loadAlarms);
            sheet.show(getChildFragmentManager(), "AddAlarmSheet");
        });

        loadAlarms();
    }

    private void loadAlarms() {
        if (getContext() == null || binding == null) return;

        Executors.newSingleThreadExecutor().execute(() -> {
            AppDatabase db = AppDatabase.getDatabase(requireContext());
            List<AlarmEntity> list = db.alarmDao().getAllAlarmsSync();

            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    if (binding == null) return;
                    if (list.isEmpty()) {
                        binding.recyclerAlarms.setVisibility(View.GONE);
                        binding.emptyAlarmsView.setVisibility(View.VISIBLE);
                        binding.emptyAlarmsView.setEmptyState(
                                R.drawable.ic_alarm_bell,
                                "No Alarms Set",
                                "Create a recurring alarm or reminder to stay in your flow."
                        );
                    } else {
                        binding.recyclerAlarms.setVisibility(View.VISIBLE);
                        binding.emptyAlarmsView.setVisibility(View.GONE);
                        alarmAdapter.setAlarms(list);
                    }
                });
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
