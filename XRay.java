package com.example.cheatmenu;

import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;

import java.util.HashSet;
import java.util.Set;

public final class XRay {
    private XRay() {}

    public static volatile boolean active = false;
    private static volatile Set<Block> visible = Set.of();

    /** Вызывается из миксина (поток построения чанков). */
    public static boolean isVisible(Block block) {
        return visible.contains(block);
    }

    /** Пересобирает список видимых блоков по выбранным рудам. */
    public static void rebuildVisible() {
        Set<Block> set = new HashSet<>();
        for (Block block : BuiltInRegistries.BLOCK) {
            String path = BuiltInRegistries.BLOCK.getKey(block).getPath();
            for (Ore ore : Ore.values()) {
                if (ore.enabled && ore.matches(path)) {
                    set.add(block);
                    break;
                }
            }
        }
        visible = set;
    }

    /** Включить/выключить рентген и перестроить чанки. */
    public static void setActive(boolean on) {
        active = on;
        rebuildVisible();
        reloadChunks();
    }

    /** Вызывается после смены выбранных руд. */
    public static void refresh() {
        rebuildVisible();
        if (active) {
            reloadChunks();
        }
    }

    private static void reloadChunks() {
        Minecraft mc = Minecraft.getInstance();
        Object renderer = Reflect.getField(mc, "levelRenderer");
        if (renderer != null) {
            Reflect.call(renderer, "allChanged");
        }
        // Умное отсечение чанков прячет пещеры за камнем, для рентгена его выключаем.
        if (active) {
            Reflect.setBooleanField(mc, "smartCull", false);
        } else {
            Reflect.setBooleanField(mc, "smartCull", true);
        }
    }
}
