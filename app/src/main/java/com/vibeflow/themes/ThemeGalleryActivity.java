package com.vibeflow.themes;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.vibeflow.R;
import com.vibeflow.ui.components.GlassDialog;
import java.util.ArrayList;
import java.util.List;

public class ThemeGalleryActivity extends AppCompatActivity {

    private ThemeGalleryAdapter adapter;
    private String currentCategory = "All";
    private String currentQuery = "";

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        ThemeManager.applyThemeToActivity(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_theme_gallery);

        RecyclerView recyclerView = findViewById(R.id.recycler_themes);
        EditText editSearch = findViewById(R.id.edit_search_themes);
        ChipGroup chipGroupCategory = findViewById(R.id.chip_group_theme_category);
        SwitchMaterial switchScheduled = findViewById(R.id.switch_scheduled_theme);

        if (switchScheduled != null) {
            switchScheduled.setChecked(ThemeManager.isScheduledThemeEnabled(this));
            switchScheduled.setOnCheckedChangeListener((buttonView, isChecked) -> {
                ThemeManager.setScheduledThemeEnabled(this, isChecked);
                String msg = isChecked ? "Scheduled Auto Day/Night Theme Enabled" : "Scheduled Theme Disabled";
                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
                recreate();
            });
        }

        adapter = new ThemeGalleryAdapter(new ThemeGalleryAdapter.OnThemeActionListener() {
            @Override
            public void onApplyTheme(ThemeConfig config) {
                applyTheme(config);
            }

            @Override
            public void onPreviewTheme(ThemeConfig config) {
                showThemePreviewModal(config);
            }
        });

        if (recyclerView != null) {
            recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
            recyclerView.setAdapter(adapter);
        }

        if (chipGroupCategory != null) {
            chipGroupCategory.setOnCheckedChangeListener((group, checkedId) -> {
                if (checkedId == R.id.chip_cat_dark) {
                    currentCategory = "Dark";
                } else if (checkedId == R.id.chip_cat_light) {
                    currentCategory = "Light";
                } else if (checkedId == R.id.chip_cat_amoled) {
                    currentCategory = "AMOLED";
                } else {
                    currentCategory = "All";
                }
                filterAndDisplayThemes();
            });
        }

        if (editSearch != null) {
            editSearch.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    currentQuery = s != null ? s.toString().trim() : "";
                    filterAndDisplayThemes();
                }

                @Override
                public void afterTextChanged(Editable s) {}
            });
        }

        filterAndDisplayThemes();
    }

    private void filterAndDisplayThemes() {
        List<ThemeConfig> baseList = ThemeRepository.getThemesByCategory(currentCategory);
        List<ThemeConfig> filtered = new ArrayList<>();

        if (currentQuery.isEmpty()) {
            filtered.addAll(baseList);
        } else {
            String q = currentQuery.toLowerCase();
            for (ThemeConfig config : baseList) {
                if (config.getDisplayName().toLowerCase().contains(q) ||
                    config.getDescription().toLowerCase().contains(q)) {
                    filtered.add(config);
                }
            }
        }

        ThemeConfig activeConfig = ThemeManager.getGlobalThemeConfig(this);
        if (adapter != null) {
            adapter.setThemes(filtered, activeConfig.getId());
        }
    }

    private void applyTheme(ThemeConfig config) {
        ThemeManager.setGlobalThemeKey(this, config.getId());
        Toast.makeText(this, "Applied " + config.getDisplayName() + "!", Toast.LENGTH_SHORT).show();
        recreate();
    }

    private void showThemePreviewModal(ThemeConfig config) {
        GlassDialog.createGlassDialog(
                this,
                "Preview: " + config.getDisplayName(),
                "Description: " + config.getDescription() + "\nCategory: " + config.getCategory() + "\nPrimary: " + config.getPrimaryColorHex(),
                "Apply Theme",
                () -> applyTheme(config)
        ).show();
    }
}
