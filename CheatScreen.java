package com.example.cheatmenu;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class CheatScreen extends Screen {
    public CheatScreen() {
        super(Component.literal("Чит-меню"));
    }

    @Override
    protected void init() {
        int w = 200;
        int h = 20;
        int x = this.width / 2 - w / 2;
        int y = Math.max(30, this.height / 6);

        addRenderableWidget(new StringWidget(x, y - 16, w, 9, this.title, this.font));

        for (Feature f : Feature.values()) {
            Button button = Button.builder(label(f), btn -> {
                f.enabled = !f.enabled;
                btn.setMessage(label(f));
            }).bounds(x, y, w, h).build();
            addRenderableWidget(button);
            y += 24;
        }

        addRenderableWidget(Button.builder(Component.literal("Руды для рентгена..."),
                        btn -> this.minecraft.gui.setScreen(new OreScreen(this)))
                .bounds(x, y, w, h).build());
        y += 24;

        addRenderableWidget(Button.builder(Component.literal("Закрыть"), btn -> this.onClose())
                .bounds(x, y + 6, w, h).build());
    }

    private static Component label(Feature f) {
        return Component.literal(f.title + ": " + (f.enabled ? "ВКЛ" : "ВЫКЛ"));
    }
}
