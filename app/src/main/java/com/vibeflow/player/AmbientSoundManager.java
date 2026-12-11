package com.vibeflow.player;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import java.util.Random;

public class AmbientSoundManager {

    private static AmbientSoundManager instance;
    private AudioTrack audioTrack;
    private Thread audioThread;
    private boolean isPlaying = false;
    private SoundType currentType = SoundType.RAIN;
    private float volume = 0.5f;

    public enum SoundType {
        RAIN,
        COFFEE_SHOP,
        FOREST_WAVES,
        ALPHA_BINAURAL
    }

    public static synchronized AmbientSoundManager getInstance() {
        if (instance == null) {
            instance = new AmbientSoundManager();
        }
        return instance;
    }

    private AmbientSoundManager() {}

    public synchronized void startSound(SoundType type) {
        stopSound();
        currentType = type;
        isPlaying = true;

        int sampleRate = 22050;
        int minBufferSize = AudioTrack.getMinBufferSize(
                sampleRate,
                AudioFormat.CHANNEL_OUT_MONO,
                AudioFormat.ENCODING_PCM_16BIT
        );

        AudioAttributes audioAttributes = new AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_MEDIA)
                .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                .build();

        AudioFormat audioFormat = new AudioFormat.Builder()
                .setSampleRate(sampleRate)
                .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                .build();

        audioTrack = new AudioTrack(
                audioAttributes,
                audioFormat,
                minBufferSize,
                AudioTrack.MODE_STREAM,
                AudioTrack.WRITE_BLOCKING
        );

        if (audioTrack.getState() == AudioTrack.STATE_INITIALIZED) {
            setVolume(volume);
            audioTrack.play();

            audioThread = new Thread(() -> {
                short[] buffer = new short[minBufferSize];
                Random random = new Random();
                double phase = 0.0;

                while (isPlaying) {
                    for (int i = 0; i < buffer.length; i++) {
                        short sample = 0;

                        if (currentType == SoundType.RAIN) {
                            // Synthesize Soft Pink/White Rain Noise
                            double noise = (random.nextDouble() * 2.0 - 1.0);
                            sample = (short) (noise * 8000 * volume);
                        } else if (currentType == SoundType.ALPHA_BINAURAL) {
                            // Synthesize 10Hz Binaural Alpha Concentration Wave (220Hz carrier)
                            phase += 2.0 * Math.PI * 220.0 / sampleRate;
                            if (phase > 2.0 * Math.PI) phase -= 2.0 * Math.PI;
                            double val = Math.sin(phase) * Math.sin(phase * 0.05);
                            sample = (short) (val * 12000 * volume);
                        } else if (currentType == SoundType.COFFEE_SHOP) {
                            // Synthesize Warm Low-Frequency Ambient Murmur
                            phase += 2.0 * Math.PI * 110.0 / sampleRate;
                            if (phase > 2.0 * Math.PI) phase -= 2.0 * Math.PI;
                            double noise = (random.nextDouble() * 1.5 - 0.75);
                            sample = (short) ((Math.sin(phase) * 6000 + noise * 4000) * volume);
                        } else {
                            // Forest Waves Modulation
                            phase += 2.0 * Math.PI * 0.5 / sampleRate;
                            if (phase > 2.0 * Math.PI) phase -= 2.0 * Math.PI;
                            double waveMod = (Math.sin(phase) + 1.0) * 0.5;
                            double noise = (random.nextDouble() * 2.0 - 1.0);
                            sample = (short) (noise * 9000 * waveMod * volume);
                        }

                        buffer[i] = sample;
                    }

                    if (audioTrack != null && audioTrack.getPlayState() == AudioTrack.PLAYSTATE_PLAYING) {
                        audioTrack.write(buffer, 0, buffer.length);
                    }
                }
            });

            audioThread.start();
        }
    }

    public synchronized void stopSound() {
        isPlaying = false;
        if (audioThread != null) {
            audioThread.interrupt();
            audioThread = null;
        }
        if (audioTrack != null) {
            try {
                audioTrack.stop();
                audioTrack.release();
            } catch (Exception e) {
                e.printStackTrace();
            }
            audioTrack = null;
        }
    }

    public void setVolume(float vol) {
        this.volume = Math.max(0.0f, Math.min(1.0f, vol));
        if (audioTrack != null) {
            audioTrack.setVolume(this.volume);
        }
    }

    public boolean isPlaying() { return isPlaying; }
    public SoundType getCurrentType() { return currentType; }
    public float getVolume() { return volume; }
}
