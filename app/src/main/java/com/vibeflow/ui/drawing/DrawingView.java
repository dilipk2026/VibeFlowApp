package com.vibeflow.ui.drawing;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

public class DrawingView extends View {

    private Path currentPath;
    private Paint currentPaint;
    private int currentColor = Color.parseColor("#00F0FF");
    private float strokeWidth = 8f;

    private final List<Path> paths = new ArrayList<>();
    private final List<Paint> paints = new ArrayList<>();

    public DrawingView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        currentPath = new Path();
        currentPaint = createPaint(currentColor, strokeWidth);
    }

    private Paint createPaint(int color, float width) {
        Paint p = new Paint();
        p.setAntiAlias(true);
        p.setColor(color);
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeJoin(Paint.Join.ROUND);
        p.setStrokeCap(Paint.Cap.ROUND);
        p.setStrokeWidth(width);
        return p;
    }

    public void setColor(int color) {
        this.currentColor = color;
        currentPaint = createPaint(currentColor, strokeWidth);
    }

    public void setStrokeWidth(float width) {
        this.strokeWidth = width;
        currentPaint = createPaint(currentColor, strokeWidth);
    }

    public void clear() {
        paths.clear();
        paints.clear();
        currentPath.reset();
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawColor(Color.parseColor("#090D16"));

        for (int i = 0; i < paths.size(); i++) {
            canvas.drawPath(paths.get(i), paints.get(i));
        }
        canvas.drawPath(currentPath, currentPaint);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        float x = event.getX();
        float y = event.getY();

        switch (event.getAction()) {
            case MotionEvent.ACTION_DOWN:
                currentPath.moveTo(x, y);
                invalidate();
                return true;
            case MotionEvent.ACTION_MOVE:
                currentPath.lineTo(x, y);
                invalidate();
                return true;
            case MotionEvent.ACTION_UP:
                paths.add(new Path(currentPath));
                paints.add(createPaint(currentColor, strokeWidth));
                currentPath.reset();
                invalidate();
                return true;
        }
        return super.onTouchEvent(event);
    }
}