package com.vibeflow.ui.components;

import android.content.Context;
import android.util.AttributeSet;
import android.view.Gravity;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.vibeflow.R;

public class EmptyStateView extends LinearLayout {

    private ImageView iconView;
    private TextView titleView;
    private TextView descView;

    public EmptyStateView(Context context) {
        super(context);
        init();
    }

    public EmptyStateView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        setOrientation(VERTICAL);
        setGravity(Gravity.CENTER);
        setPadding(dpToPx(24), dpToPx(32), dpToPx(24), dpToPx(32));

        iconView = new ImageView(getContext());
        iconView.setImageResource(R.drawable.ic_todo_workspace);
        iconView.setColorFilter(0xFF7C3AED);
        LinearLayout.LayoutParams iconParams = new LinearLayout.LayoutParams(dpToPx(64), dpToPx(64));
        addView(iconView, iconParams);

        titleView = new TextView(getContext());
        titleView.setText("No Items Found");
        titleView.setTextSize(18);
        titleView.setTypeface(null, android.graphics.Typeface.BOLD);
        titleView.setTextColor(0xFFFFFFFF);
        titleView.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams titleParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        titleParams.topMargin = dpToPx(12);
        addView(titleView, titleParams);

        descView = new TextView(getContext());
        descView.setText("Items will appear here once created.");
        descView.setTextSize(13);
        descView.setTextColor(0xFFB8C1D6);
        descView.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams descParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        descParams.topMargin = dpToPx(4);
        addView(descView, descParams);
    }

    public void setEmptyState(int iconResId, String title, String desc) {
        iconView.setImageResource(iconResId);
        titleView.setText(title);
        descView.setText(desc);
    }

    private int dpToPx(int dp) {
        return (int) (dp * getContext().getResources().getDisplayMetrics().density);
    }
}
