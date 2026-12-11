package com.vibeflow.player;

import android.media.audiofx.Equalizer;

public class AudioEffectsManager {
    private Equalizer equalizer;

    public void initEqualizer(int audioSessionId) {
        if (equalizer != null) {
            try {
                equalizer.release();
            } catch (Throwable ignored) {}
        }
        try {
            equalizer = new Equalizer(0, audioSessionId);
            equalizer.setEnabled(true);
        } catch (Throwable e) {
            // Equalizer not supported on this device
            equalizer = null;
        }
    }

    public void setBandLevel(short band, short level) {
        if (equalizer != null) {
            try {
                equalizer.setBandLevel(band, level);
            } catch (Throwable ignored) {}
        }
    }

    public void release() {
        if (equalizer != null) {
            try {
                equalizer.release();
            } catch (Throwable ignored) {}
            equalizer = null;
        }
    }
}