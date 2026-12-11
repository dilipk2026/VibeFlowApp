package com.vibeflow.themes;

import com.vibeflow.R;
import java.util.ArrayList;
import java.util.List;

public class ThemeRepository {

    public static List<ThemeConfig> getAllThemes() {
        List<ThemeConfig> list = new ArrayList<>();

        // 1. Midnight Glass
        list.add(new ThemeConfig(
                "midnight_purple", "Midnight Glass", "Deep space purple and translucent glass", "Dark",
                R.style.Theme_VibeFlow_MidnightPurple, "#A78BFA", "#EC4899", "#1A162B", true
        ));

        // 2. Aurora Mint
        list.add(new ThemeConfig(
                "aurora", "Aurora Mint", "Glowing emerald green and neon cyan", "Dark",
                R.style.Theme_VibeFlow_Aurora, "#34D399", "#00F0FF", "#0A2826", true
        ));

        // 3. Ocean Breeze
        list.add(new ThemeConfig(
                "ocean_blue", "Ocean Breeze", "Refreshing deep sea blue and turquoise", "Dark",
                R.style.Theme_VibeFlow_OceanBlue, "#38BDF8", "#00E5FF", "#0F243A", true
        ));

        // 4. Sunset Glow
        list.add(new ThemeConfig(
                "sunset_glow", "Sunset Glow", "Warm orange, amber, and golden sunset", "Dark",
                R.style.Theme_VibeFlow_SunsetGlow, "#FB923C", "#FACC15", "#2A180E", true
        ));

        // 5. Cyberpunk
        list.add(new ThemeConfig(
                "cyber_neon", "Cyberpunk", "Electric neon cyan and hot pink accents", "Dark",
                R.style.Theme_VibeFlow_CyberNeon, "#00F0FF", "#FF007F", "#0D1D33", true
        ));

        // 6. Emerald Forest
        list.add(new ThemeConfig(
                "emerald_forest", "Emerald Forest", "Rich forest green and mint leaves", "Dark",
                R.style.Theme_VibeFlow_EmeraldForest, "#34D399", "#6EE7B7", "#0A291E", true
        ));

        // 7. Rose Gold
        list.add(new ThemeConfig(
                "rose_gold", "Rose Gold", "Elegant metallic rose and pink glow", "Dark",
                R.style.Theme_VibeFlow_RoseGold, "#FB7185", "#FDA4AF", "#2B131C", true
        ));

        // 8. Minimal Light
        list.add(new ThemeConfig(
                "classic_light", "Minimal Light", "Clean white surface with crisp purple accents", "Light",
                R.style.Theme_VibeFlow_ClassicLight, "#6750A4", "#625B71", "#FFFFFF", false
        ));

        // 9. Pure AMOLED
        list.add(new ThemeConfig(
                "amoled", "Pure AMOLED", "True black OLED background for maximum power savings", "AMOLED",
                R.style.Theme_VibeFlow_Amoled, "#00F0FF", "#EC4899", "#121212", true
        ));

        // 10. Lavender Dream
        list.add(new ThemeConfig(
                "lavender", "Lavender Dream", "Dreamy soft lavender and violet glass", "Dark",
                R.style.Theme_VibeFlow_Lavender, "#C084FC", "#E879F9", "#1F1133", true
        ));

        // 11. Solar Gold
        list.add(new ThemeConfig(
                "solar", "Solar Gold", "Radiant gold and warm amber energy", "Dark",
                R.style.Theme_VibeFlow_Solar, "#FACC15", "#F59E0B", "#2D2005", true
        ));

        // 12. Graphite Slate
        list.add(new ThemeConfig(
                "graphite", "Graphite Slate", "Sophisticated charcoal slate and silver", "Dark",
                R.style.Theme_VibeFlow_Graphite, "#CBD5E1", "#38BDF8", "#1E293B", true
        ));

        return list;
    }

    public static List<ThemeConfig> getThemesByCategory(String category) {
        if (category == null || "All".equalsIgnoreCase(category)) {
            return getAllThemes();
        }
        List<ThemeConfig> filtered = new ArrayList<>();
        for (ThemeConfig config : getAllThemes()) {
            if (config.getCategory().equalsIgnoreCase(category)) {
                filtered.add(config);
            }
        }
        return filtered;
    }

    public static ThemeConfig getThemeById(String id) {
        if (id != null) {
            for (ThemeConfig config : getAllThemes()) {
                if (config.getId().equalsIgnoreCase(id)) {
                    return config;
                }
            }
        }
        return getAllThemes().get(0); // Default Midnight Glass
    }
}
