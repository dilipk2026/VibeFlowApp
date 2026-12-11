package com.vibeflow.ui.settings;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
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
import androidx.fragment.app.Fragment;
import com.vibeflow.R;
import com.vibeflow.data.BackupManager;
import com.vibeflow.data.database.AppDatabase;
import com.vibeflow.data.entity.TaskEntity;
import com.vibeflow.databinding.FragmentSettingsBinding;
import com.vibeflow.permissions.PermissionRepository;
import com.vibeflow.permissions.PermissionSettingsActivity;
import com.vibeflow.themes.ThemeGalleryActivity;
import com.vibeflow.themes.ThemeManager;
import com.vibeflow.ui.components.GlassDialog;
import com.vibeflow.ui.onboarding.OnboardingActivity;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.concurrent.Executors;

public class SettingsFragment extends Fragment {

    private FragmentSettingsBinding binding;
    public static final String PREFS_NAME = "vibeflow_settings";
    public static final String KEY_MUSIC_THEME_RES = "music_theme_res_id";
    public static final String KEY_MUSIC_THEME_RADIO = "music_theme_radio_id";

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
        binding = FragmentSettingsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        SharedPreferences prefs = requireActivity().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        int savedRadioId = prefs.getInt(KEY_MUSIC_THEME_RADIO, R.id.theme_midnight_purple);
        binding.radioGroupGlobalTheme.check(savedRadioId);

        binding.btnOpenThemeGallery.setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), ThemeGalleryActivity.class);
            startActivity(intent);
        });

        binding.btnReopenOnboarding.setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), OnboardingActivity.class);
            startActivity(intent);
        });

        binding.btnResetOnboarding.setOnClickListener(v -> {
            GlassDialog.createGlassDialog(
                    requireContext(),
                    "Reset Onboarding Setup?",
                    "This will reset your onboarding completion flag and launch the first-time setup guide.",
                    "Reset & Launch",
                    () -> {
                        PermissionRepository.setCompletedOnboarding(requireContext(), false);
                        Intent intent = new Intent(requireContext(), OnboardingActivity.class);
                        startActivity(intent);
                    }
            ).show();
        });

        binding.radioGroupGlobalTheme.setOnCheckedChangeListener((group, checkedId) -> {
            int themeResId = getThemeResId(checkedId);
            prefs.edit()
                    .putInt(KEY_MUSIC_THEME_RADIO, checkedId)
                    .putInt(KEY_MUSIC_THEME_RES, themeResId)
                    .apply();

            ThemeManager.setGlobalThemeResId(requireContext(), themeResId);
            Toast.makeText(requireContext(), "Theme Applied!", Toast.LENGTH_SHORT).show();
            requireActivity().recreate();
        });

        binding.btnManagePermissions.setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), PermissionSettingsActivity.class);
            startActivity(intent);
        });

        binding.btnExportJson.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_CREATE_DOCUMENT);
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            intent.setType("application/json");
            intent.putExtra(Intent.EXTRA_TITLE, "vibeflow_backup.json");
            exportLauncher.launch(intent);
        });

        binding.btnImportJson.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            intent.setType("application/json");
            importLauncher.launch(intent);
        });
    }

    private void saveBackupToUri(Uri uri) {
        Executors.newSingleThreadExecutor().execute(() -> {
            try {
                AppDatabase db = AppDatabase.getDatabase(requireContext());
                List<TaskEntity> tasks = db.taskDao().getAllTasksSync();
                String jsonStr = BackupManager.exportTasksToJson(tasks);

                OutputStream os = requireActivity().getContentResolver().openOutputStream(uri);
                if (os != null) {
                    os.write(jsonStr.getBytes());
                    os.close();
                }
                requireActivity().runOnUiThread(() ->
                        Toast.makeText(requireContext(), "Backup Exported Successfully!", Toast.LENGTH_SHORT).show());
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
                    List<TaskEntity> tasks = BackupManager.parseJsonToTasks(jsonStr);

                    AppDatabase db = AppDatabase.getDatabase(requireContext());
                    for (TaskEntity task : tasks) {
                        db.taskDao().insert(task);
                    }
                    requireActivity().runOnUiThread(() ->
                            Toast.makeText(requireContext(), "Imported " + tasks.size() + " tasks!", Toast.LENGTH_SHORT).show());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    private int getThemeResId(int radioId) {
        if (radioId == R.id.theme_midnight_purple) return R.style.Theme_VibeFlow_MidnightPurple;
        if (radioId == R.id.theme_ocean_blue) return R.style.Theme_VibeFlow_OceanBlue;
        if (radioId == R.id.theme_sunset_glow) return R.style.Theme_VibeFlow_SunsetGlow;
        if (radioId == R.id.theme_emerald_forest) return R.style.Theme_VibeFlow_EmeraldForest;
        if (radioId == R.id.theme_rose_gold) return R.style.Theme_VibeFlow_RoseGold;
        if (radioId == R.id.theme_cyber_neon) return R.style.Theme_VibeFlow_CyberNeon;
        if (radioId == R.id.theme_arctic_glass) return R.style.Theme_VibeFlow_ArcticGlass;
        if (radioId == R.id.theme_amoled) return R.style.Theme_VibeFlow_Amoled;
        if (radioId == R.id.theme_classic_light) return R.style.Theme_VibeFlow_ClassicLight;
        if (radioId == R.id.theme_classic_dark) return R.style.Theme_VibeFlow_ClassicDark;
        return R.style.Theme_VibeFlow_MidnightPurple;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
