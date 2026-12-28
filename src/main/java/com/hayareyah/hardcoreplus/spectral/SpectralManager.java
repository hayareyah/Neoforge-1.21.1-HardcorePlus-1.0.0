
package com.hayareyah.hardcoreplus.spectral;

import com.hayareyah.hardcoreplus.attachment.ModAttachments;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

public final class SpectralManager {

    private SpectralManager() {
    }

    public static boolean isSpectral(Player player) {
        return player.getData(ModAttachments.SPECTRAL.get());
    }

    public static void enable(ServerPlayer player) {

        player.setData(ModAttachments.SPECTRAL.get(), true);

        player.addEffect(new MobEffectInstance(
                MobEffects.INVISIBILITY,
                Integer.MAX_VALUE,
                0,
                true,
                false,
                false
        ));

        player.addEffect(new MobEffectInstance(
                MobEffects.SATURATION,
                Integer.MAX_VALUE,
                255,
                true,
                false,
                false
        ));

        applySpectralEffects(player);

        player.serverLevel().getEntitiesOfClass(
                net.minecraft.world.entity.Mob.class,
                player.getBoundingBox().inflate(128)
        ).forEach(mob -> {
            if (mob.getTarget() == player) {
                mob.setTarget(null);
            }
        });
    }

    public static void disable(ServerPlayer player) {

        player.setData(ModAttachments.SPECTRAL.get(), false);

        player.removeEffect(MobEffects.INVISIBILITY);
        player.removeEffect(MobEffects.SATURATION);
    }

    public static void applySpectralEffects(ServerPlayer player) {

        player.addEffect(new MobEffectInstance(
                MobEffects.INVISIBILITY,
                Integer.MAX_VALUE,
                0,
                true,
                false,
                false
        ));

        player.addEffect(new MobEffectInstance(
                MobEffects.SATURATION,
                Integer.MAX_VALUE,
                255,
                true,
                false,
                false
        ));
    }
}