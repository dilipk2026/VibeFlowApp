package com.vibeflow.ui.drawing;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.vibeflow.databinding.DialogDrawingBinding;

public class DrawingDialog extends BottomSheetDialogFragment {

    private DialogDrawingBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = DialogDrawingBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.btnPenCyan.setOnClickListener(v -> binding.drawingView.setColor(Color.parseColor("#00F0FF")));
        binding.btnPenViolet.setOnClickListener(v -> binding.drawingView.setColor(Color.parseColor("#7C3AED")));
        binding.btnPenPink.setOnClickListener(v -> binding.drawingView.setColor(Color.parseColor("#EC4899")));
        binding.btnPenGreen.setOnClickListener(v -> binding.drawingView.setColor(Color.parseColor("#4CAF50")));
        binding.btnPenWhite.setOnClickListener(v -> binding.drawingView.setColor(Color.parseColor("#FFFFFF")));

        binding.btnClearCanvas.setOnClickListener(v -> binding.drawingView.clear());
        binding.btnCloseCanvas.setOnClickListener(v -> dismiss());
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}