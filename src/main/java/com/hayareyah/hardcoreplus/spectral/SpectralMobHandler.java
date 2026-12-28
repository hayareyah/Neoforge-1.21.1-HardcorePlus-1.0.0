package com.hayareyah.hardcoreplus.spectral;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

import net.neoforged.neoforge.event.entity.living.LivingChangeTargetEvent;

@EventBusSubscriber(modid = "hardcoreplus")
public class SpectralMobHandler {

    @SubscribeEvent
    public static void onTargetChange(LivingChangeTargetEvent event) {

        // Only handle mobs.
        if (!(event.getEntity() instanceof Mob)) {
            return;
        }

        LivingEntity newTarget = event.getNewAboutToBeSetTarget();

        if (newTarget == null) {
            return;
        }

        if (newTarget instanceof net.minecraft.world.entity.player.Player player
                && SpectralManager.isSpectral(player)) {

            // Prevent the mob from targeting the spectral player.
            event.setNewAboutToBeSetTarget(null);
        }
    }
}