package com.vibeflow.ui.notes;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.vibeflow.data.database.AppDatabase;
import com.vibeflow.data.entity.StickyNoteEntity;
import com.vibeflow.databinding.DialogStickyNotesBinding;
import com.vibeflow.ui.notes.adapter.StickyNoteAdapter;
import java.util.concurrent.Executors;

public class StickyNotesDialog extends BottomSheetDialogFragment {

    private DialogStickyNotesBinding binding;
    private StickyNoteAdapter adapter;
    private String selectedColorHex = "#FFF59D"; // Default Yellow

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = DialogStickyNotesBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        adapter = new StickyNoteAdapter(note -> {
            Executors.newSingleThreadExecutor().execute(() -> {
                AppDatabase.getDatabase(requireContext()).stickyNoteDao().delete(note);
            });
        });

        binding.recyclerStickyNotes.setLayoutManager(new GridLayoutManager(requireContext(), 2));
        binding.recyclerStickyNotes.setAdapter(adapter);

        AppDatabase.getDatabase(requireContext()).stickyNoteDao().getAllNotes().observe(getViewLifecycleOwner(), notes -> {
            adapter.setNotes(notes);
        });

        binding.colorYellow.setOnClickListener(v -> selectedColorHex = "#FFF59D");
        binding.colorCyan.setOnClickListener(v -> selectedColorHex = "#80DEEA");
        binding.colorPink.setOnClickListener(v -> selectedColorHex = "#F48FB1");
        binding.colorViolet.setOnClickListener(v -> selectedColorHex = "#C5CAE9");
        binding.colorGreen.setOnClickListener(v -> selectedColorHex = "#C8E6C9");

        binding.btnSaveNote.setOnClickListener(v -> {
            String content = binding.editNoteContent.getText() != null ? binding.editNoteContent.getText().toString().trim() : "";
            if (content.isEmpty()) {
                binding.editNoteContent.setError("Note text required");
                return;
            }

            StickyNoteEntity note = new StickyNoteEntity(content, selectedColorHex, System.currentTimeMillis());
            Executors.newSingleThreadExecutor().execute(() -> {
                AppDatabase.getDatabase(requireContext()).stickyNoteDao().insert(note);
            });

            binding.editNoteContent.setText("");
            Toast.makeText(requireContext(), "Sticky Note Pinned!", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}