package com.vibeflow.ui.alarms;

import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.vibeflow.data.database.AppDatabase;
import com.vibeflow.data.entity.AlarmEntity;
import com.vibeflow.databinding.BottomSheetAddAlarmBinding;
import com.vibeflow.ui.components.GlassBottomSheet;
import java.util.concurrent.Executors;

public class AddAlarmBottomSheet extends GlassBottomSheet {

    private BottomSheetAddAlarmBinding binding;
    private Runnable onAlarmSaved;

    public static AddAlarmBottomSheet newInstance(Runnable onAlarmSaved) {
        AddAlarmBottomSheet sheet = new AddAlarmBottomSheet();
        sheet.onAlarmSaved = onAlarmSaved;
        return sheet;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = BottomSheetAddAlarmBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        ArrayAdapter<String> repeatAdapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{"One-time", "Daily", "Weekdays", "Weekends"}
        );
        binding.spinnerAlarmRepeat.setAdapter(repeatAdapter);

        binding.btnSaveAlarm.setOnClickListener(v -> {
            int hour, minute;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                hour = binding.timePickerAlarm.getHour();
                minute = binding.timePickerAlarm.getMinute();
            } else {
                hour = binding.timePickerAlarm.getCurrentHour();
                minute = binding.timePickerAlarm.getCurrentMinute();
            }

            String label = binding.editAlarmLabel.getText() != null ? binding.editAlarmLabel.getText().toString().trim() : "";
            if (label.isEmpty()) label = "Focus Alarm";

            String repeat = (String) binding.spinnerAlarmRepeat.getSelectedItem();

            AlarmEntity alarm = new AlarmEntity(label, hour, minute, true, repeat, System.currentTimeMillis());

            Executors.newSingleThreadExecutor().execute(() -> {
                AppDatabase db = AppDatabase.getDatabase(requireContext());
                db.alarmDao().insert(alarm);

                if (getActivity() != null) {
                    getActivity().runOnUiThread(() -> {
                        Toast.makeText(requireContext(), "Alarm Saved!", Toast.LENGTH_SHORT).show();
                        if (onAlarmSaved != null) onAlarmSaved.run();
                        dismiss();
                    });
                }
            });
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
