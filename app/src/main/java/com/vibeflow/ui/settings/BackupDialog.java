package com.vibeflow.ui.settings;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.vibeflow.data.BackupManager;
import com.vibeflow.data.database.AppDatabase;
import com.vibeflow.data.entity.AlarmEntity;
import com.vibeflow.data.entity.FocusSessionEntity;
import com.vibeflow.data.entity.HabitEntity;
import com.vibeflow.data.entity.JournalEntity;
import com.vibeflow.data.entity.StickyNoteEntity;
import com.vibeflow.data.entity.TaskEntity;
import com.vibeflow.databinding.DialogBackupBinding;
import com.vibeflow.ui.components.GlassBottomSheet;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.concurrent.Executors;

public class BackupDialog extends GlassBottomSheet {

    private DialogBackupBinding binding;

    private final ActivityResultLauncher<Intent> exportLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                    Uri uri = result.getData().getData();
                    if (uri != null) {
                        saveBackupToUri(uri);
                    }
                }
            });

    private final ActivityResultLauncher<Intent> importLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                    Uri uri = result.getData().getData();
                    if (uri != null) {
                        restoreBackupFromUri(uri);
                    }
                }
            });

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = DialogBackupBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.btnExportFullBackup.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_CREATE_DOCUMENT);
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            intent.setType("application/json");
            intent.putExtra(Intent.EXTRA_TITLE, "vibeflow_full_backup.json");
            exportLauncher.launch(intent);
        });

        binding.btnImportFullBackup.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            intent.setType("application/json");
            importLauncher.launch(intent);
        });

        binding.btnCloseBackup.setOnClickListener(v -> dismiss());
    }

    private void saveBackupToUri(Uri uri) {
        Executors.newSingleThreadExecutor().execute(() -> {
            try {
                AppDatabase db = AppDatabase.getDatabase(requireContext());
                List<TaskEntity> tasks = db.taskDao().getAllTasksSync();
                List<StickyNoteEntity> notes = db.stickyNoteDao().getAllNotesSync();
                List<HabitEntity> habits = db.habitDao().getAllHabitsSync();
                List<JournalEntity> journals = db.journalDao().getAllEntriesSync();
                List<FocusSessionEntity> sessions = db.focusSessionDao().getAllSessionsSync();
                List<AlarmEntity> alarms = db.alarmDao().getAllAlarmsSync();

                String jsonStr = BackupManager.exportFullBackupToJson(tasks, notes, habits, journals, sessions, alarms);

                OutputStream os = requireActivity().getContentResolver().openOutputStream(uri);
                if (os != null) {
                    os.write(jsonStr.getBytes());
                    os.close();
                }
                if (getActivity() != null) {
                    getActivity().runOnUiThread(() ->
                            Toast.makeText(requireContext(), "Full Backup Exported Successfully!", Toast.LENGTH_SHORT).show());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    private void restoreBackupFromUri(Uri uri) {
        Executors.newSingleThreadExecutor().execute(() -> {
            try {
                InputStream is = requireActivity().getContentResolver().openInputStream(uri);
                if (is != null) {
                    byte[] bytes = new byte[is.available()];
                    is.read(bytes);
                    is.close();
                    String jsonStr = new String(bytes);
                    BackupManager.FullBackupData data = BackupManager.parseFullBackupJson(jsonStr);

                    AppDatabase db = AppDatabase.getDatabase(requireContext());
                    for (TaskEntity task : data.tasks) db.taskDao().insert(task);
                    for (StickyNoteEntity note : data.notes) db.stickyNoteDao().insert(note);
                    for (HabitEntity habit : data.habits) db.habitDao().insert(habit);
                    for (JournalEntity journal : data.journals) db.journalDao().insert(journal);
                    for (FocusSessionEntity session : data.sessions) db.focusSessionDao().insert(session);
                    for (AlarmEntity alarm : data.alarms) db.alarmDao().insert(alarm);

                    if (getActivity() != null) {
                        getActivity().runOnUiThread(() ->
                                Toast.makeText(requireContext(), "Full Backup Restored Successfully!", Toast.LENGTH_SHORT).show());
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
