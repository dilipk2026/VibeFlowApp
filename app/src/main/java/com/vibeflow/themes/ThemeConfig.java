package com.vibeflow.themes;

public class ThemeConfig {
    private final String id;
    private final String displayName;
    private final String description;
    private final String category; // "Dark", "Light", "AMOLED"
    private final int styleResId;
    private final String primaryColorHex;
    private final String secondaryColorHex;
    private final String surfaceColorHex;
    private final boolean isDark;

    public ThemeConfig(String id, String displayName, String description, String category,
                       int styleResId, String primaryColorHex, String secondaryColorHex,
                       String surfaceColorHex, boolean isDark) {
        this.id = id;
        this.displayName = displayName;
        this.description = description;
        this.category = category;
        this.styleResId = styleResId;
        this.primaryColorHex = primaryColorHex;
        this.secondaryColorHex = secondaryColorHex;
        this.surfaceColorHex = surfaceColorHex;
        this.isDark = isDark;
    }

    public String getId() { return id; }
    public String getDisplayName() { return displayName; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public int getStyleResId() { return styleResId; }
    public String getPrimaryColorHex() { return primaryColorHex; }
    public String getSecondaryColorHex() { return secondaryColorHex; }
    public String getSurfaceColorHex() { return surfaceColorHex; }
    public boolean isDark() { return isDark; }
}
