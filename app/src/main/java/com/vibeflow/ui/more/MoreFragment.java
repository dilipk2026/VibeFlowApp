package com.vibeflow.ui.more;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import com.vibeflow.R;
import com.vibeflow.databinding.FragmentMoreBinding;
import com.vibeflow.games.GamesActivity;
import com.vibeflow.ui.drawing.DrawingDialog;
import com.vibeflow.ui.habits.HabitsDialog;
import com.vibeflow.ui.journal.JournalDialog;
import com.vibeflow.ui.notes.StickyNotesDialog;
import com.vibeflow.ui.search.GlobalSearchDialog;
import com.vibeflow.ui.settings.BackupDialog;

public class MoreFragment extends Fragment {

    private FragmentMoreBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentMoreBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Productivity
        binding.cardMoreHabits.setOnClickListener(v -> {
            HabitsDialog dialog = new HabitsDialog();
            dialog.show(getChildFragmentManager(), "HabitsDialog");
        });

        binding.cardMoreNotes.setOnClickListener(v -> {
            StickyNotesDialog dialog = new StickyNotesDialog();
            dialog.show(getChildFragmentManager(), "StickyNotesDialog");
        });

        binding.cardMoreJournal.setOnClickListener(v -> {
            JournalDialog dialog = new JournalDialog();
            dialog.show(getChildFragmentManager(), "JournalDialog");
        });

        binding.cardMoreAlarms.setOnClickListener(v -> {
            NavHostFragment.findNavController(this).navigate(R.id.navigation_alarms);
        });

        // Creativity & Games
        binding.cardMoreDrawing.setOnClickListener(v -> {
            DrawingDialog dialog = new DrawingDialog();
            dialog.show(getChildFragmentManager(), "DrawingDialog");
        });

        binding.cardMoreGames.setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), GamesActivity.class));
        });

        binding.cardMoreSearch.setOnClickListener(v -> {
            GlobalSearchDialog dialog = new GlobalSearchDialog();
            dialog.show(getChildFragmentManager(), "GlobalSearchDialog");
        });

        // Application & System
        binding.cardMoreWidgets.setOnClickListener(v -> {
            WidgetGuideDialog dialog = new WidgetGuideDialog();
            dialog.show(getChildFragmentManager(), "WidgetGuideDialog");
        });

        binding.cardMoreBackup.setOnClickListener(v -> {
            BackupDialog dialog = new BackupDialog();
            dialog.show(getChildFragmentManager(), "BackupDialog");
        });

        binding.cardMoreSettings.setOnClickListener(v -> {
            NavHostFragment.findNavController(this).navigate(R.id.navigation_settings);
        });

        binding.cardMoreAbout.setOnClickListener(v -> {
            AboutDialog dialog = new AboutDialog();
            dialog.show(getChildFragmentManager(), "AboutDialog");
        });

        // Search Filter
        binding.editSearchMore.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String query = s != null ? s.toString().trim().toLowerCase() : "";
                filterCards(query);
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void filterCards(String query) {
        if (binding == null) return;
        boolean empty = query.isEmpty();

        binding.cardMoreHabits.setVisibility(empty || "daily habits".contains(query) ? View.VISIBLE : View.GONE);
        binding.cardMoreNotes.setVisibility(empty || "sticky notes".contains(query) ? View.VISIBLE : View.GONE);
        binding.cardMoreJournal.setVisibility(empty || "personal journal".contains(query) ? View.VISIBLE : View.GONE);
        binding.cardMoreAlarms.setVisibility(empty || "alarms & timers".contains(query) ? View.VISIBLE : View.GONE);
        binding.cardMoreDrawing.setVisibility(empty || "vibedraw pad".contains(query) ? View.VISIBLE : View.GONE);
        binding.cardMoreGames.setVisibility(empty || "offline mini-games".contains(query) ? View.VISIBLE : View.GONE);
        binding.cardMoreSearch.setVisibility(empty || "global search".contains(query) ? View.VISIBLE : View.GONE);
        binding.cardMoreWidgets.setVisibility(empty || "home screen widgets guide".contains(query) ? View.VISIBLE : View.GONE);
        binding.cardMoreBackup.setVisibility(empty || "full backup & restore".contains(query) ? View.VISIBLE : View.GONE);
        binding.cardMoreSettings.setVisibility(empty || "settings & theme engine".contains(query) ? View.VISIBLE : View.GONE);
        binding.cardMoreAbout.setVisibility(empty || "about vibeflow 2.0".contains(query) ? View.VISIBLE : View.GONE);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
