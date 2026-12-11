package com.vibeflow.ui.components;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.card.MaterialCardView;

public class PremiumGameCard extends MaterialCardView {

    public PremiumGameCard(@NonNull Context context) {
        super(context);
        init();
    }

    public PremiumGameCard(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public PremiumGameCard(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        setRadius(dpToPx(20));
        setStrokeWidth((int) dpToPx(1.5f));
        setStrokeColor(0x4D00F0FF);
        setCardBackgroundColor(0x2A1F2A38);
        setCardElevation(dpToPx(6));
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        switch (event.getAction()) {
            case MotionEvent.ACTION_DOWN:
                animate().scaleX(0.96f).scaleY(0.96f).setDuration(80).start();
                break;
            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_CANCEL:
                animate().scaleX(1.0f).scaleY(1.0f).setDuration(120).start();
                break;
        }
        return super.onTouchEvent(event);
    }

    private float dpToPx(float dp) {
        return dp * getContext().getResources().getDisplayMetrics().density;
    }

    private int dpToPx(int dp) {
        return (int) (dp * getContext().getResources().getDisplayMetrics().density);
    }
}
