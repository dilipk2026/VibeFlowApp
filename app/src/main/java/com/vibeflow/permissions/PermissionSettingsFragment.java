package com.vibeflow.permissions;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.vibeflow.R;
import java.util.List;

public class PermissionSettingsFragment extends Fragment {

    private PermissionItemAdapter adapter;
    private PermissionModel pendingRequestModel;

    private final ActivityResultLauncher<String> singlePermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
                if (pendingRequestModel != null) {
                    PermissionRepository.markAsRequested(requireContext(), pendingRequestModel.getId());
                    refreshPermissions();
                    if (isGranted) {
                        Toast.makeText(requireContext(), pendingRequestModel.getName() + " Allowed", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(requireContext(), pendingRequestModel.getName() + " Denied", Toast.LENGTH_SHORT).show();
                    }
                    pendingRequestModel = null;
                }
            });

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_permission_settings, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        RecyclerView recyclerView = view.findViewById(R.id.recycler_permissions);
        Button btnRecheck = view.findViewById(R.id.btn_recheck);
        Button btnOpenSettings = view.findViewById(R.id.btn_open_system_settings);

        adapter = new PermissionItemAdapter(new PermissionItemAdapter.OnPermissionActionListener() {
            @Override
            public void onAllow(PermissionModel model) {
                pendingRequestModel = model;
                if ("SCHEDULE_EXACT_ALARM".equals(model.getId())) {
                    PermissionManager.openExactAlarmSettings(requireContext());
                } else if ("SAF_STORAGE".equals(model.getId())) {
                    PermissionManager.openAppSettings(requireContext());
                } else if (model.getPermissionString() != null) {
                    singlePermissionLauncher.launch(model.getPermissionString());
                }
            }

            @Override
            public void onDeny(PermissionModel model) {
                PermissionRepository.markAsRequested(requireContext(), model.getId());
                refreshPermissions();
            }

            @Override
            public void onOpenSettings(PermissionModel model) {
                PermissionManager.openAppSettings(requireContext());
            }
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setAdapter(adapter);

        btnRecheck.setOnClickListener(v -> refreshPermissions());
        btnOpenSettings.setOnClickListener(v -> PermissionManager.openAppSettings(requireContext()));

        refreshPermissions();
    }

    @Override
    public void onResume() {
        super.onResume();
        refreshPermissions();
    }

    private void refreshPermissions() {
        if (getContext() == null || adapter == null) return;
        List<PermissionModel> list = PermissionRepository.getAppPermissions(requireContext());
        adapter.setPermissions(list);
    }
}
