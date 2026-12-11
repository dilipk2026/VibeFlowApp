package com.vibeflow.ui.onboarding;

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
import com.vibeflow.permissions.PermissionItemAdapter;
import com.vibeflow.permissions.PermissionManager;
import com.vibeflow.permissions.PermissionModel;
import com.vibeflow.permissions.PermissionRepository;
import java.util.List;

public class PermissionGuideFragment extends Fragment {

    private PermissionItemAdapter adapter;
    private PermissionModel pendingRequestModel;

    private final ActivityResultLauncher<String> singlePermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
                if (pendingRequestModel != null) {
                    PermissionRepository.markAsRequested(requireContext(), pendingRequestModel.getId());
                    refreshPermissions();
                    if (isGranted) {
                        Toast.makeText(requireContext(), pendingRequestModel.getName() + " Allowed", Toast.LENGTH_SHORT).show();
                    }
                    pendingRequestModel = null;
                }
            });

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_permission_guide, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        RecyclerView recyclerView = view.findViewById(R.id.recycler_permission_guide);
        Button btnSkipAll = view.findViewById(R.id.btn_skip_all_permissions);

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

        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
            recyclerView.setAdapter(adapter);
        }

        if (btnSkipAll != null) {
            btnSkipAll.setOnClickListener(v -> {
                for (PermissionModel model : PermissionRepository.getAppPermissions(requireContext())) {
                    PermissionRepository.markAsRequested(requireContext(), model.getId());
                }
                refreshPermissions();
                Toast.makeText(requireContext(), "Optional permissions skipped.", Toast.LENGTH_SHORT).show();
            });
        }

        refreshPermissions();
    }

    private void refreshPermissions() {
        if (getContext() == null || adapter == null) return;
        List<PermissionModel> list = PermissionRepository.getAppPermissions(requireContext());
        adapter.setPermissions(list);
    }
}
