package com.vibeflow.ui.components;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.Nullable;

public class AnimatedProgressRing extends View {

    private final Paint bgPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint progressPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final RectF oval = new RectF();
    private float progress = 0f; // 0..100

    public AnimatedProgressRing(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        bgPaint.setStyle(Paint.Style.STROKE);
        bgPaint.setStrokeWidth(dpToPx(8));
        bgPaint.setColor(0x30FFFFFF);

        progressPaint.setStyle(Paint.Style.STROKE);
        progressPaint.setStrokeWidth(dpToPx(8));
        progressPaint.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        float stroke = dpToPx(8);
        oval.set(stroke / 2, stroke / 2, w - stroke / 2, h - stroke / 2);

        LinearGradient shader = new LinearGradient(
                0, 0, w, h,
                new int[]{0xFF00F0FF, 0xFF7C3AED, 0xFFFF2E93},
                null,
                Shader.TileMode.CLAMP
        );
        progressPaint.setShader(shader);
    }

    public void setProgressAnimated(float newProgress) {
        ValueAnimator anim = ValueAnimator.ofFloat(progress, newProgress);
        anim.setDuration(800);
        anim.setInterpolator(new DecelerateInterpolator());
        anim.addUpdateListener(animation -> {
            progress = (float) animation.getAnimatedValue();
            invalidate();
        });
        anim.start();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawArc(oval, 0, 360, false, bgPaint);
        float sweep = (progress / 100f) * 360f;
        canvas.drawArc(oval, -90, sweep, false, progressPaint);
    }

    private float dpToPx(float dp) {
        return dp * getContext().getResources().getDisplayMetrics().density;
    }
}
