package com.vibeflow.ui.components;

import android.content.Context;
import android.util.AttributeSet;
import com.google.android.material.textfield.TextInputLayout;
import com.vibeflow.R;

public class GlassInputField extends TextInputLayout {

    public GlassInputField(Context context) {
        super(context);
        init();
    }

    public GlassInputField(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public GlassInputField(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        setBoxBackgroundMode(BOX_BACKGROUND_OUTLINE);
        setBoxCornerRadii(dpToPx(12), dpToPx(12), dpToPx(12), dpToPx(12));
        setBoxStrokeColor(0x607C3AED);
    }

    private float dpToPx(float dp) {
        return dp * getContext().getResources().getDisplayMetrics().density;
    }
}
