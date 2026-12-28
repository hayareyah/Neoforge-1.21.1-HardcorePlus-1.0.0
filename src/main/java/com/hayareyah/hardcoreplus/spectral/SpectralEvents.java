package com.hayareyah.hardcoreplus.spectral;

import com.hayareyah.hardcoreplus.config.HardcorePlusConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber(modid = "hardcoreplus")
public class SpectralEvents {


    @SubscribeEvent
    public static void onDeath(LivingDeathEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }

        if (!player.serverLevel().getLevelData().isHardcore()) {
            return;
        }

        // Already spectral: prevent death
        if (SpectralManager.isSpectral(player)) {
            event.setCanceled(true);
            player.setHealth(HardcorePlusConfig.TOTEM_HEALTH_RESTORE.get().floatValue());
            return;
        }

        event.setCanceled(true);
        player.setHealth(HardcorePlusConfig.TOTEM_HEALTH_RESTORE.get().floatValue());

        // Drop inventory
        player.getInventory().dropAll();

        // Drop XP
        int xp = player.totalExperience;
        if (xp > 0) {
            net.minecraft.world.entity.ExperienceOrb.award(
                    player.serverLevel(),
                    player.position(),
                    xp
            );
        }

        // Clear XP
        player.totalExperience = 0;
        player.experienceLevel = 0;
        player.experienceProgress = 0;

        // Teleport to overworld world spawn
        ServerLevel overworld = player.getServer().overworld();
        BlockPos spawn = overworld.getSharedSpawnPos();

        player.teleportTo(
                overworld,
                spawn.getX() + 0.5,
                spawn.getY(),
                spawn.getZ() + 0.5,
                player.getYRot(),
                player.getXRot()
        );

        // Apply blindness for 4 seconds (80 ticks)
        player.addEffect(new MobEffectInstance(
                MobEffects.BLINDNESS,
                80,
                0
        ));

        // Enable spectral mode
        SpectralManager.enable(player);
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {

        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }

        if (!SpectralManager.isSpectral(player)) {
            return;
        }

        // Restore invisibility
        if (!player.hasEffect(MobEffects.INVISIBILITY) || !player.hasEffect(MobEffects.SATURATION)) {
            SpectralManager.applySpectralEffects(player);
        }
    }
}