package com.vibeflow.ui.home;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.vibeflow.databinding.DialogDashboardCustomizerBinding;
import com.vibeflow.ui.components.GlassBottomSheet;

public class DashboardCustomizerDialog extends GlassBottomSheet {

    private DialogDashboardCustomizerBinding binding;
    private static final String PREFS_DASH = "vibeflow_dashboard_prefs";

    public interface OnCustomizerListener {
        void onDashboardCustomized();
    }

    private OnCustomizerListener listener;

    public void setListener(OnCustomizerListener listener) {
        this.listener = listener;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = DialogDashboardCustomizerBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        SharedPreferences prefs = requireContext().getSharedPreferences(PREFS_DASH, Context.MODE_PRIVATE);
        binding.switchShowKpi.setChecked(prefs.getBoolean("show_kpi", true));
        binding.switchShowShortcuts.setChecked(prefs.getBoolean("show_shortcuts", true));
        binding.switchShowHeatmap.setChecked(prefs.getBoolean("show_heatmap", true));

        binding.btnSaveDashboardCustom.setOnClickListener(v -> {
            prefs.edit()
                    .putBoolean("show_kpi", binding.switchShowKpi.isChecked())
                    .putBoolean("show_shortcuts", binding.switchShowShortcuts.isChecked())
                    .putBoolean("show_heatmap", binding.switchShowHeatmap.isChecked())
                    .apply();

            if (listener != null) {
                listener.onDashboardCustomized();
            }
            dismiss();
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
