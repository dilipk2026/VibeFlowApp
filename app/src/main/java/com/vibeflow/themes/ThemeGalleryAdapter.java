package com.vibeflow.themes;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.vibeflow.R;
import java.util.ArrayList;
import java.util.List;

public class ThemeGalleryAdapter extends RecyclerView.Adapter<ThemeGalleryAdapter.ThemeViewHolder> {

    private List<ThemeConfig> themes = new ArrayList<>();
    private String activeThemeId = "midnight_purple";
    private final OnThemeActionListener listener;

    public interface OnThemeActionListener {
        void onApplyTheme(ThemeConfig config);
        void onPreviewTheme(ThemeConfig config);
    }

    public ThemeGalleryAdapter(OnThemeActionListener listener) {
        this.listener = listener;
    }

    public void setThemes(List<ThemeConfig> themes, String activeThemeId) {
        this.themes = themes != null ? themes : new ArrayList<>();
        this.activeThemeId = activeThemeId != null ? activeThemeId : "midnight_purple";
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ThemeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_theme_card, parent, false);
        return new ThemeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ThemeViewHolder holder, int position) {
        ThemeConfig config = themes.get(position);

        holder.title.setText(config.getDisplayName());
        holder.desc.setText(config.getDescription());
        holder.category.setText(config.getCategory());

        try {
            holder.swatchPrimary.setBackgroundColor(Color.parseColor(config.getPrimaryColorHex()));
            holder.swatchSecondary.setBackgroundColor(Color.parseColor(config.getSecondaryColorHex()));
            holder.swatchSurface.setBackgroundColor(Color.parseColor(config.getSurfaceColorHex()));
        } catch (Exception e) {
            // Fallback
        }

        boolean isActive = config.getId().equalsIgnoreCase(activeThemeId);
        if (isActive) {
            holder.badgeActive.setVisibility(View.VISIBLE);
            holder.btnApply.setText("Active");
            holder.btnApply.setEnabled(false);
            holder.card.setStrokeColor(Color.parseColor("#22C55E"));
        } else {
            holder.badgeActive.setVisibility(View.GONE);
            holder.btnApply.setText("Apply Theme");
            holder.btnApply.setEnabled(true);
            try {
                holder.card.setStrokeColor(Color.parseColor("#35415A"));
            } catch (Exception e) {
                // Fallback
            }
        }

        holder.btnApply.setOnClickListener(v -> {
            if (listener != null) listener.onApplyTheme(config);
        });

        holder.card.setOnClickListener(v -> {
            if (listener != null) listener.onPreviewTheme(config);
        });
    }

    @Override
    public int getItemCount() {
        return themes.size();
    }

    static class ThemeViewHolder extends RecyclerView.ViewHolder {
        MaterialCardView card;
        TextView title, desc, category, badgeActive;
        View swatchPrimary, swatchSecondary, swatchSurface;
        Button btnApply;

        public ThemeViewHolder(@NonNull View itemView) {
            super(itemView);
            card = itemView.findViewById(R.id.card_theme);
            title = itemView.findViewById(R.id.text_theme_title);
            desc = itemView.findViewById(R.id.text_theme_desc);
            category = itemView.findViewById(R.id.text_theme_category);
            badgeActive = itemView.findViewById(R.id.badge_active_theme);
            swatchPrimary = itemView.findViewById(R.id.swatch_primary);
            swatchSecondary = itemView.findViewById(R.id.swatch_secondary);
            swatchSurface = itemView.findViewById(R.id.swatch_surface);
            btnApply = itemView.findViewById(R.id.btn_apply_theme);
        }
    }
}
