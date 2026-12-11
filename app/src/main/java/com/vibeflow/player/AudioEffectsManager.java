package com.vibeflow.player;

import android.media.audiofx.Equalizer;

public class AudioEffectsManager {
    private Equalizer equalizer;

    public void initEqualizer(int audioSessionId) {
        if (equalizer != null) {
            equalizer.release();
        }
        try {
            equalizer = new Equalizer(0, audioSessionId);
            equalizer.setEnabled(true);
        } catch (Exception e) {
            // Equalizer not supported on this device
            equalizer = null;
        }
    }

    public void setBandLevel(short band, short level) {
        if (equalizer != null) {
            equalizer.setBandLevel(band, level);
        }
    }

    public void release() {
        if (equalizer != null) {
            equalizer.release();
            equalizer = null;
        }
    }
}