package com.vibeflow.ui.components;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import com.vibeflow.R;

public class GlassToolbar extends Toolbar {

    public GlassToolbar(@NonNull Context context) {
        super(context);
        init();
    }

    public GlassToolbar(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public GlassToolbar(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        setBackgroundResource(R.drawable.glass_card_background);
        setTitleTextColor(0xFFFFFFFF);
        setSubtitleTextColor(0xFFB8C1D6);
    }
}
