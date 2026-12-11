package com.vibeflow.permissions;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.vibeflow.MainActivity;
import com.vibeflow.R;
import com.vibeflow.themes.ThemeManager;
import java.util.ArrayList;
import java.util.List;

public class PermissionOnboardingActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private PermissionItemAdapter adapter;
    private List<PermissionModel> permissionList = new ArrayList<>();
    private PermissionModel pendingRequestModel;

    private final ActivityResultLauncher<String> singlePermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
                if (pendingRequestModel != null) {
                    PermissionRepository.markAsRequested(this, pendingRequestModel.getId());
                    refreshPermissions();
                    if (isGranted) {
                        Toast.makeText(this, pendingRequestModel.getName() + " Allowed", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(this, pendingRequestModel.getName() + " Denied", Toast.LENGTH_SHORT).show();
                    }
                    pendingRequestModel = null;
                }
            });

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        ThemeManager.applyThemeToActivity(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_permission_onboarding);

        recyclerView = findViewById(R.id.recycler_permissions);
        Button btnGrantAll = findViewById(R.id.btn_grant_all);
        Button btnContinue = findViewById(R.id.btn_continue);

        adapter = new PermissionItemAdapter(new PermissionItemAdapter.OnPermissionActionListener() {
            @Override
            public void onAllow(PermissionModel model) {
                requestSinglePermission(model);
            }

            @Override
            public void onDeny(PermissionModel model) {
                PermissionRepository.markAsRequested(PermissionOnboardingActivity.this, model.getId());
                refreshPermissions();
            }

            @Override
            public void onOpenSettings(PermissionModel model) {
                PermissionManager.openAppSettings(PermissionOnboardingActivity.this);
            }
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        btnGrantAll.setOnClickListener(v -> requestNextUngrantedPermission());

        btnContinue.setOnClickListener(v -> finishOnboardingAndProceed());

        refreshPermissions();
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshPermissions();
    }

    private void refreshPermissions() {
        permissionList = PermissionRepository.getAppPermissions(this);
        adapter.setPermissions(permissionList);
    }

    private void requestSinglePermission(PermissionModel model) {
        pendingRequestModel = model;
        if ("SCHEDULE_EXACT_ALARM".equals(model.getId())) {
            PermissionManager.openExactAlarmSettings(this);
        } else if ("SAF_STORAGE".equals(model.getId())) {
            PermissionManager.openAppSettings(this);
        } else if (model.getPermissionString() != null) {
            singlePermissionLauncher.launch(model.getPermissionString());
        }
    }

    private void requestNextUngrantedPermission() {
        for (PermissionModel model : permissionList) {
            if (model.getStatus() != PermissionStatus.GRANTED) {
                requestSinglePermission(model);
                return;
            }
        }
        Toast.makeText(this, "All permissions granted!", Toast.LENGTH_SHORT).show();
    }

    private void finishOnboardingAndProceed() {
        PermissionRepository.setCompletedOnboarding(this, true);
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
        finish();
    }
}
