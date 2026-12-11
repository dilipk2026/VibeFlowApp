package com.vibeflow.ui.components;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;
import com.vibeflow.R;

public class GradientButton extends AppCompatButton {

    public GradientButton(@NonNull Context context) {
        super(context);
        init();
    }

    public GradientButton(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public GradientButton(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        setBackgroundResource(R.drawable.gradient_button_background);
        setTextColor(0xFFFFFFFF);
        setTextSize(14);
        setPadding(dpToPx(16), dpToPx(10), dpToPx(16), dpToPx(10));
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        switch (event.getAction()) {
            case MotionEvent.ACTION_DOWN:
                animate().scaleX(0.95f).scaleY(0.95f).setDuration(80).start();
                break;
            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_CANCEL:
                animate().scaleX(1.0f).scaleY(1.0f).setDuration(120).start();
                break;
        }
        return super.onTouchEvent(event);
    }

    private int dpToPx(int dp) {
        return (int) (dp * getContext().getResources().getDisplayMetrics().density);
    }
}
