package com.vibeflow.ui.habits;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import java.util.Random;

public class HabitHeatmapView extends View {

    private final Paint cellPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final RectF cellRect = new RectF();
    private final int[] sampleActivityLevels = new int[30];

    public HabitHeatmapView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        cellPaint.setStyle(Paint.Style.FILL);
        Random random = new Random(42);
        for (int i = 0; i < sampleActivityLevels.length; i++) {
            sampleActivityLevels[i] = random.nextInt(4); // 0 = empty, 1 = low, 2 = med, 3 = peak
        }
        // Ensure recent days show high streak
        sampleActivityLevels[28] = 3;
        sampleActivityLevels[29] = 3;
    }

    public void setActivityData(int[] activity) {
        if (activity != null) {
            for (int i = 0; i < Math.min(sampleActivityLevels.length, activity.length); i++) {
                sampleActivityLevels[i] = activity[i];
            }
            invalidate();
        }
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        int cols = 6;
        int rows = 5;
        float padding = 8f;

        float cellWidth = (getWidth() - (cols + 1) * padding) / cols;
        float cellHeight = (getHeight() - (rows + 1) * padding) / rows;

        for (int i = 0; i < 30; i++) {
            int col = i % cols;
            int row = i / cols;

            float left = padding + col * (cellWidth + padding);
            float top = padding + row * (cellHeight + padding);
            float right = left + cellWidth;
            float bottom = top + cellHeight;

            cellRect.set(left, top, right, bottom);

            int level = sampleActivityLevels[i];
            switch (level) {
                case 3:
                    cellPaint.setColor(Color.parseColor("#34D399")); // Peak Emerald
                    break;
                case 2:
                    cellPaint.setColor(Color.parseColor("#8034D399")); // Med Emerald
                    break;
                case 1:
                    cellPaint.setColor(Color.parseColor("#4034D399")); // Low Emerald
                    break;
                case 0:
                default:
                    cellPaint.setColor(Color.parseColor("#20FFFFFF")); // Empty
                    break;
            }

            canvas.drawRoundRect(cellRect, 8f, 8f, cellPaint);
        }
    }
}
