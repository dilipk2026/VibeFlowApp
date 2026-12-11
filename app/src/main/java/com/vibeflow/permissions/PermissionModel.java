package com.vibeflow.permissions;

public class PermissionModel {
    private final String id;
    private final String name;
    private final String description;
    private final String consequence;
    private final String permissionString;
    private final int iconResId;
    private final boolean isOptional;
    private final int minSdk;
    private final int maxSdk;
    private PermissionStatus status;

    public PermissionModel(String id, String name, String description, String consequence,
                           String permissionString, int iconResId, boolean isOptional,
                           int minSdk, int maxSdk, PermissionStatus status) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.consequence = consequence;
        this.permissionString = permissionString;
        this.iconResId = iconResId;
        this.isOptional = isOptional;
        this.minSdk = minSdk;
        this.maxSdk = maxSdk;
        this.status = status;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getConsequence() { return consequence; }
    public String getPermissionString() { return permissionString; }
    public int getIconResId() { return iconResId; }
    public boolean isOptional() { return isOptional; }
    public int getMinSdk() { return minSdk; }
    public int getMaxSdk() { return maxSdk; }
    public PermissionStatus getStatus() { return status; }
    public void setStatus(PermissionStatus status) { this.status = status; }
}
