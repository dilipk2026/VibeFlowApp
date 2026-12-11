package com.vibeflow.widget;

import android.app.Activity;
import android.appwidget.AppWidgetManager;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Spinner;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.vibeflow.R;
import com.vibeflow.data.database.AppDatabase;
import com.vibeflow.data.entity.StickyNoteEntity;
import com.vibeflow.themes.ThemeManager;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;

public class WidgetConfigActivity extends AppCompatActivity {

    private int appWidgetId = AppWidgetManager.INVALID_APPWIDGET_ID;
    private RadioGroup radioGroupTheme;
    private Spinner spinnerNotes;
    private final List<StickyNoteEntity> noteList = new ArrayList<>();

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        ThemeManager.applyThemeToActivity(this);
        super.onCreate(savedInstanceState);
        setResult(RESULT_CANCELED);

        Intent intent = getIntent();
        Bundle extras = intent.getExtras();
        if (extras != null) {
            appWidgetId = extras.getInt(AppWidgetManager.EXTRA_APPWIDGET_ID, AppWidgetManager.INVALID_APPWIDGET_ID);
        }

        if (appWidgetId == AppWidgetManager.INVALID_APPWIDGET_ID) {
            finish();
            return;
        }

        setContentView(R.layout.activity_widget_config);

        radioGroupTheme = findViewById(R.id.radio_group_widget_theme);
        spinnerNotes = findViewById(R.id.spinner_notes);
        Button btnSave = findViewById(R.id.btn_save_widget_config);

        loadStickyNotes();

        btnSave.setOnClickListener(v -> saveConfigAndFinish());
    }

    private void loadStickyNotes() {
        Executors.newSingleThreadExecutor().execute(() -> {
            AppDatabase db = AppDatabase.getDatabase(this);
            List<StickyNoteEntity> notes = db.stickyNoteDao().getAllNotesSync();
            if (notes != null && !notes.isEmpty()) {
                noteList.clear();
                noteList.addAll(notes);

                List<String> titles = new ArrayList<>();
                for (StickyNoteEntity note : notes) {
                    titles.add(note.content);
                }

                runOnUiThread(() -> {
                    ArrayAdapter<String> adapter = new ArrayAdapter<>(
                            this,
                            android.R.layout.simple_spinner_dropdown_item,
                            titles
                    );
                    spinnerNotes.setAdapter(adapter);
                });
            }
        });
    }

    private void saveConfigAndFinish() {
        String themeKey = "midnight_purple";
        int checkedId = radioGroupTheme.getCheckedRadioButtonId();

        if (checkedId == R.id.widget_theme_blue) themeKey = "ocean_blue";
        else if (checkedId == R.id.widget_theme_sunset) themeKey = "sunset_glow";
        else if (checkedId == R.id.widget_theme_emerald) themeKey = "emerald_forest";
        else if (checkedId == R.id.widget_theme_rose) themeKey = "rose_gold";
        else if (checkedId == R.id.widget_theme_cyber) themeKey = "cyber_neon";
        else if (checkedId == R.id.widget_theme_glass) themeKey = "arctic_glass";
        else if (checkedId == R.id.widget_theme_amoled) themeKey = "amoled";

        long selectedNoteId = -1;
        if (!noteList.isEmpty() && spinnerNotes.getSelectedItemPosition() >= 0) {
            selectedNoteId = noteList.get(spinnerNotes.getSelectedItemPosition()).id;
        }

        WidgetUtils.saveWidgetConfig(this, appWidgetId, themeKey, selectedNoteId);
        WidgetUtils.notifyAllWidgetsChanged(this);

        Intent resultValue = new Intent();
        resultValue.putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, appWidgetId);
        setResult(RESULT_OK, resultValue);
        finish();
    }
}
