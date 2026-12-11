package com.vibeflow.ui.components;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import com.vibeflow.R;

public class GlassDialog {

    public static AlertDialog createGlassDialog(@NonNull Context context, String title, String message,
                                                 String positiveText, Runnable onPositive) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context, R.style.Theme_VibeFlow_Dialog);
        builder.setTitle(title);
        builder.setMessage(message);

        if (positiveText != null && onPositive != null) {
            builder.setPositiveButton(positiveText, (dialog, which) -> onPositive.run());
        }
        builder.setNegativeButton("Cancel", null);

        AlertDialog dialog = builder.create();
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawableResource(R.drawable.glass_card_background);
        }
        return dialog;
    }
}
