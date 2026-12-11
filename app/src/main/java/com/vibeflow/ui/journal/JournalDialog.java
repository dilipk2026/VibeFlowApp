package com.vibeflow.ui.journal;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.vibeflow.data.database.AppDatabase;
import com.vibeflow.data.entity.JournalEntity;
import com.vibeflow.databinding.DialogJournalBinding;
import com.vibeflow.ui.journal.adapter.JournalAdapter;
import java.util.concurrent.Executors;

public class JournalDialog extends BottomSheetDialogFragment {

    private DialogJournalBinding binding;
    private JournalAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = DialogJournalBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        adapter = new JournalAdapter();
        binding.recyclerJournal.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerJournal.setAdapter(adapter);

        AppDatabase.getDatabase(requireContext()).journalDao().getAllEntries().observe(getViewLifecycleOwner(), entries -> {
            adapter.setEntries(entries);
        });

        binding.btnSaveJournal.setOnClickListener(v -> {
            String title = binding.editJournalTitle.getText() != null ? binding.editJournalTitle.getText().toString().trim() : "";
            String content = binding.editJournalContent.getText() != null ? binding.editJournalContent.getText().toString().trim() : "";

            if (title.isEmpty()) {
                binding.editJournalTitle.setError("Title required");
                return;
            }

            JournalEntity entry = new JournalEntity(title, content, "Productive", System.currentTimeMillis());
            Executors.newSingleThreadExecutor().execute(() -> {
                AppDatabase.getDatabase(requireContext()).journalDao().insert(entry);
            });

            binding.editJournalTitle.setText("");
            binding.editJournalContent.setText("");
            Toast.makeText(requireContext(), "Journal Entry Saved!", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}