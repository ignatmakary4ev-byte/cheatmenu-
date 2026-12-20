package com.example.cheatmenu;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

public class CheatMenuClient implements ClientModInitializer {
    private static KeyMapping openMenuKey;

    @Override
    public void onInitializeClient() {
        KeyMapping.Category category =
                KeyMapping.Category.register(Identifier.fromNamespaceAndPath("cheatmenu", "main"));

        // Клавиша по умолчанию: B. Поменять можно в настройках управления.
        openMenuKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.cheatmenu.open",
                InputConstants.Type.KEYSYM,
                InputConstants.KEY_B,
                category));

        ClientTickEvents.END_CLIENT_TICK.register(CheatMenuClient::onTick);
    }

    private static void onTick(Minecraft client) {
        while (openMenuKey.consumeClick()) {
            if (client.gui.screen() == null && client.player != null) {
                client.gui.setScreen(new CheatScreen());
            }
        }
        if (client.player != null) {
            Features.apply(client, client.player);
        }
    }
}
