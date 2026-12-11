package com.vibeflow.ui.music;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.vibeflow.R;
import com.vibeflow.databinding.DialogAmbientSoundsBinding;
import com.vibeflow.player.AmbientSoundManager;

public class AmbientSoundDialog extends BottomSheetDialogFragment {

    private DialogAmbientSoundsBinding binding;
    private final AmbientSoundManager soundManager = AmbientSoundManager.getInstance();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = DialogAmbientSoundsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        updateUIState();

        binding.seekbarAmbientVol.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                soundManager.setVolume(progress / 100f);
            }
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        binding.btnToggleAmbient.setOnClickListener(v -> {
            if (soundManager.isPlaying()) {
                soundManager.stopSound();
                Toast.makeText(requireContext(), "Ambient sound stopped", Toast.LENGTH_SHORT).show();
            } else {
                AmbientSoundManager.SoundType type = AmbientSoundManager.SoundType.RAIN;
                int checkedId = binding.radioGroupAmbient.getCheckedRadioButtonId();

                if (checkedId == R.id.radio_alpha) {
                    type = AmbientSoundManager.SoundType.ALPHA_BINAURAL;
                } else if (checkedId == R.id.radio_coffee) {
                    type = AmbientSoundManager.SoundType.COFFEE_SHOP;
                } else if (checkedId == R.id.radio_forest) {
                    type = AmbientSoundManager.SoundType.FOREST_WAVES;
                }

                soundManager.startSound(type);
                Toast.makeText(requireContext(), "Focus soundscape active!", Toast.LENGTH_SHORT).show();
            }
            updateUIState();
        });
    }

    private void updateUIState() {
        if (binding == null) return;
        boolean playing = soundManager.isPlaying();
        binding.btnToggleAmbient.setText(playing ? "Stop Ambient Sound" : "Start Ambient Sound");
        binding.seekbarAmbientVol.setProgress((int) (soundManager.getVolume() * 100));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
