package com.vibeflow.player;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import java.util.Random;

public class VisualizerView extends View {

    private Paint paint;
    private final float[] heights = new float[24];
    private final Random random = new Random();
    private boolean isPlaying = false;

    public VisualizerView(Context context) {
        super(context);
        init();
    }

    public VisualizerView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        paint.setStyle(Paint.Style.FILL);
        for (int i = 0; i < heights.length; i++) {
            heights[i] = 0.2f;
        }
    }

    public void setPlaying(boolean playing) {
        this.isPlaying = playing;
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) return;

        paint.setShader(new LinearGradient(
                0, height, 0, 0,
                0xFF00F0FF, 0xFF7C3AED,
                Shader.TileMode.CLAMP
        ));

        int numBars = heights.length;
        float gap = 8f;
        float barWidth = (width - (gap * (numBars + 1))) / numBars;

        for (int i = 0; i < numBars; i++) {
            if (isPlaying) {
                heights[i] += (random.nextFloat() - 0.5f) * 0.2f;
                if (heights[i] < 0.1f) heights[i] = 0.1f;
                if (heights[i] > 1.0f) heights[i] = 1.0f;
            } else {
                heights[i] = 0.15f;
            }

            float barHeight = height * heights[i];
            float left = gap + i * (barWidth + gap);
            float top = height - barHeight;
            float right = left + barWidth;
            float bottom = height;

            canvas.drawRoundRect(left, top, right, bottom, 6f, 6f, paint);
        }

        if (isPlaying) {
            postInvalidateDelayed(70);
        }
    }
}
