package com.vibeflow.permissions;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.vibeflow.R;
import java.util.ArrayList;
import java.util.List;

public class PermissionItemAdapter extends RecyclerView.Adapter<PermissionItemAdapter.PermissionViewHolder> {

    private List<PermissionModel> permissions = new ArrayList<>();
    private final OnPermissionActionListener actionListener;

    public interface OnPermissionActionListener {
        void onAllow(PermissionModel model);
        void onDeny(PermissionModel model);
        void onOpenSettings(PermissionModel model);
    }

    public PermissionItemAdapter(OnPermissionActionListener actionListener) {
        this.actionListener = actionListener;
    }

    public void setPermissions(List<PermissionModel> permissions) {
        this.permissions = permissions != null ? permissions : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public PermissionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_permission_card, parent, false);
        return new PermissionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PermissionViewHolder holder, int position) {
        PermissionModel model = permissions.get(position);

        holder.title.setText(model.getName());
        holder.desc.setText(model.getDescription());
        holder.icon.setImageResource(model.getIconResId());

        if (model.isOptional()) {
            holder.optionalTag.setText("Optional Permission");
        } else {
            holder.optionalTag.setText("Recommended Permission");
        }

        PermissionStatus status = model.getStatus();

        if (status == PermissionStatus.GRANTED) {
            holder.badge.setText("Granted");
            holder.badge.setBackgroundColor(Color.parseColor("#22C55E"));
            holder.btnAllow.setVisibility(View.GONE);
            holder.btnDeny.setVisibility(View.GONE);
            holder.btnSettings.setVisibility(View.GONE);
            holder.consequence.setVisibility(View.GONE);
        } else if (status == PermissionStatus.PERMANENTLY_DENIED) {
            holder.badge.setText("Settings Needed");
            holder.badge.setBackgroundColor(Color.parseColor("#EAB308"));
            holder.btnAllow.setVisibility(View.GONE);
            holder.btnDeny.setVisibility(View.VISIBLE);
            holder.btnSettings.setVisibility(View.VISIBLE);
            holder.consequence.setText("Effect if denied: " + model.getConsequence());
            holder.consequence.setVisibility(View.VISIBLE);
        } else {
            holder.badge.setText("Not Granted");
            holder.badge.setBackgroundColor(Color.parseColor("#F97316"));
            holder.btnAllow.setVisibility(View.VISIBLE);
            holder.btnDeny.setVisibility(View.VISIBLE);
            holder.btnSettings.setVisibility(View.GONE);
            holder.consequence.setText("Effect if denied: " + model.getConsequence());
            holder.consequence.setVisibility(View.VISIBLE);
        }

        holder.btnAllow.setOnClickListener(v -> {
            if (actionListener != null) actionListener.onAllow(model);
        });

        holder.btnDeny.setOnClickListener(v -> {
            if (actionListener != null) actionListener.onDeny(model);
        });

        holder.btnSettings.setOnClickListener(v -> {
            if (actionListener != null) actionListener.onOpenSettings(model);
        });
    }

    @Override
    public int getItemCount() {
        return permissions.size();
    }

    static class PermissionViewHolder extends RecyclerView.ViewHolder {
        ImageView icon;
        TextView title, optionalTag, badge, desc, consequence;
        Button btnAllow, btnDeny, btnSettings;

        public PermissionViewHolder(@NonNull View itemView) {
            super(itemView);
            icon = itemView.findViewById(R.id.img_perm_icon);
            title = itemView.findViewById(R.id.text_perm_title);
            optionalTag = itemView.findViewById(R.id.text_perm_optional_tag);
            badge = itemView.findViewById(R.id.text_perm_status_badge);
            desc = itemView.findViewById(R.id.text_perm_desc);
            consequence = itemView.findViewById(R.id.text_perm_consequence);
            btnAllow = itemView.findViewById(R.id.btn_allow);
            btnDeny = itemView.findViewById(R.id.btn_deny);
            btnSettings = itemView.findViewById(R.id.btn_settings);
        }
    }
}
