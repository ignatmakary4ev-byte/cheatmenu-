package com.example.cheatmenu;

public enum Ore {
    COAL("Уголь", "coal", false),
    IRON("Железо", "iron", false),
    COPPER("Медь", "copper", false),
    GOLD("Золото", "gold", false),
    REDSTONE("Редстоун", "redstone", false),
    LAPIS("Лазурит", "lapis", false),
    DIAMOND("Алмазы", "diamond", true),
    EMERALD("Изумруды", "emerald", false),
    QUARTZ("Кварц", "nether_quartz", false),
    DEBRIS("Незер. обломки", "ancient_debris", true);

    public final String title;
    public final String key;
    public boolean enabled;

    Ore(String title, String key, boolean enabledByDefault) {
        this.title = title;
        this.key = key;
        this.enabled = enabledByDefault;
    }

    /** Подходит ли блок с таким id (например "deepslate_diamond_ore") под эту руду. */
    public boolean matches(String path) {
        if (this == DEBRIS) {
            return path.equals(key);
        }
        return path.equals(key + "_ore") || path.endsWith("_" + key + "_ore");
    }
}
