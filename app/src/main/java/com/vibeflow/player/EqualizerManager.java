package com.vibeflow.player;

import android.media.audiofx.BassBoost;
import android.media.audiofx.Equalizer;

public class EqualizerManager {

    private static Equalizer equalizer;
    private static BassBoost bassBoost;

    public static void initEqualizer(int audioSessionId) {
        if (audioSessionId <= 0) return;
        try {
            if (equalizer == null) {
                equalizer = new Equalizer(0, audioSessionId);
                equalizer.setEnabled(true);
            }
            if (bassBoost == null) {
                bassBoost = new BassBoost(0, audioSessionId);
                bassBoost.setEnabled(true);
            }
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

    public static void applyPreset(short presetIndex) {
        try {
            if (equalizer != null && presetIndex >= 0 && presetIndex < equalizer.getNumberOfPresets()) {
                equalizer.usePreset(presetIndex);
            }
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

    public static void setBassBoost(short strength) {
        try {
            if (bassBoost != null && bassBoost.getStrengthSupported()) {
                bassBoost.setStrength(strength);
            }
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

    public static void release() {
        try {
            if (equalizer != null) {
                equalizer.release();
                equalizer = null;
            }
            if (bassBoost != null) {
                bassBoost.release();
                bassBoost = null;
            }
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }
}
