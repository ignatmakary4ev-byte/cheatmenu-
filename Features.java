package com.example.cheatmenu;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public final class Features {
    private Features() {}

    /** Вызывается каждый тик, пока игрок в мире. */
    public static void apply(Minecraft client, LocalPlayer player) {
        for (Feature f : Feature.values()) {
            switch (f) {
                case FLY -> applyFly(player, f);
                case SPEED -> applyEffect(player, f, MobEffects.SPEED, 3);
                case JUMP -> applyEffect(player, f, MobEffects.JUMP_BOOST, 3);
                case NIGHT_VISION -> applyEffect(player, f, MobEffects.NIGHT_VISION, 0);
                case HITBOXES -> applyHitboxes(client, player, f);
                case XRAY -> applyXray(f);
            }
        }
    }

    private static void applyFly(LocalPlayer player, Feature f) {
        if (f.enabled) {
            player.getAbilities().mayfly = true;
            f.applied = true;
        } else if (f.applied) {
            if (!player.isCreative() && !player.isSpectator()) {
                player.getAbilities().mayfly = false;
                player.getAbilities().flying = false;
            }
            f.applied = false;
        }
    }

    private static void applyEffect(LocalPlayer player, Feature f, Holder<MobEffect> effect, int amplifier) {
        if (f.enabled) {
            player.addEffect(new MobEffectInstance(effect, 400, amplifier, false, false));
            f.applied = true;
        } else if (f.applied) {
            player.removeEffect(effect);
            f.applied = false;
        }
    }

    /**
     * Хитбоксы: 1) пробуем включить ванильные хитбоксы (как F3+B), 2) подсвечиваем
     * контуром всех существ, контур виден сквозь стены.
     */
    private static void applyHitboxes(Minecraft client, LocalPlayer player, Feature f) {
        if (f.enabled && !f.applied) {
            Object dispatcher = Reflect.call(client, "getEntityRenderDispatcher");
            if (dispatcher != null) {
                Reflect.callBoolean(dispatcher, "setRenderHitBoxes", true);
            }
        } else if (!f.enabled && f.applied) {
            Object dispatcher = Reflect.call(client, "getEntityRenderDispatcher");
            if (dispatcher != null) {
                Reflect.callBoolean(dispatcher, "setRenderHitBoxes", false);
            }
        }

        if (client.level != null && (f.enabled || f.applied)) {
            for (Entity e : client.level.entitiesForRendering()) {
                if (e instanceof LivingEntity && e != player) {
                    e.setGlowingTag(f.enabled);
                }
            }
        }
        f.applied = f.enabled;
    }

    private static void applyXray(Feature f) {
        if (f.enabled != f.applied) {
            XRay.setActive(f.enabled);
            f.applied = f.enabled;
        }
    }
}
