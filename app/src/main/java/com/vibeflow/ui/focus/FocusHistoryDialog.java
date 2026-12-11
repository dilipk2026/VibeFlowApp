package com.vibeflow.ui.focus;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.vibeflow.data.database.AppDatabase;
import com.vibeflow.data.entity.FocusSessionEntity;
import com.vibeflow.databinding.DialogFocusHistoryBinding;
import com.vibeflow.ui.components.GlassBottomSheet;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.Executors;

public class FocusHistoryDialog extends GlassBottomSheet {

    private DialogFocusHistoryBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = DialogFocusHistoryBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.btnCloseFocusHistory.setOnClickListener(v -> dismiss());

        Executors.newSingleThreadExecutor().execute(() -> {
            Calendar cal = Calendar.getInstance();
            cal.set(Calendar.HOUR_OF_DAY, 0);
            cal.set(Calendar.MINUTE, 0);
            cal.set(Calendar.SECOND, 0);
            long startOfDay = cal.getTimeInMillis();

            AppDatabase db = AppDatabase.getDatabase(requireContext());
            List<FocusSessionEntity> todaySessions = db.focusSessionDao().getTodaySessionsSync(startOfDay);

            int totalMinutes = 0;
            int count = todaySessions.size();
            for (FocusSessionEntity s : todaySessions) {
                totalMinutes += s.durationMinutes;
            }

            final int mins = totalMinutes;
            final int c = count;

            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    if (binding == null) return;
                    binding.textHistoryTotalMinutes.setText("Today's Focus: " + mins + " Minutes");
                    binding.textHistoryCompletedCount.setText("Completed Sessions: " + c);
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
