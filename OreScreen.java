package com.example.cheatmenu;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class OreScreen extends Screen {
    private final Screen parent;

    public OreScreen(Screen parent) {
        super(Component.literal("Какие руды показывать"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int w = 150;
        int h = 20;
        int gap = 6;
        int left = this.width / 2 - w - gap / 2;
        int right = this.width / 2 + gap / 2;
        int top = Math.max(30, this.height / 6);

        addRenderableWidget(new StringWidget(left, top - 16, w * 2 + gap, 9, this.title, this.font));

        Ore[] ores = Ore.values();
        for (int i = 0; i < ores.length; i++) {
            Ore ore = ores[i];
            int x = (i % 2 == 0) ? left : right;
            int y = top + (i / 2) * 24;
            Button button = Button.builder(label(ore), btn -> {
                ore.enabled = !ore.enabled;
                btn.setMessage(label(ore));
                XRay.refresh();
            }).bounds(x, y, w, h).build();
            addRenderableWidget(button);
        }

        int backY = top + ((ores.length + 1) / 2) * 24 + 6;
        addRenderableWidget(Button.builder(Component.literal("Назад"), btn -> this.onClose())
                .bounds(this.width / 2 - 100, backY, 200, h).build());
    }

    @Override
    public void onClose() {
        this.minecraft.gui.setScreen(parent);
    }

    private static Component label(Ore ore) {
        return Component.literal(ore.title + ": " + (ore.enabled ? "ВКЛ" : "ВЫКЛ"));
    }
}
