package com.hayareyah.hardcoreplus.spectral;

import com.hayareyah.hardcoreplus.config.HardcorePlusConfig;
import net.minecraft.server.level.ServerPlayer;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.player.AttackEntityEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.entity.item.ItemTossEvent;

@EventBusSubscriber(modid = "hardcoreplus")
public class SpectralInteractionHandler {

    // Prevent damage.
    @SubscribeEvent
    public static void onDamage(LivingIncomingDamageEvent event) {
        if (event.getEntity() instanceof ServerPlayer player
                && SpectralManager.isSpectral(player)
                && !HardcorePlusConfig.SPECTRAL_PLAYERS_CAN_BE_HURT.get()) {
            event.setCanceled(true);
        }
    }

    // Prevent attacking entities.
    @SubscribeEvent
    public static void onAttack(AttackEntityEvent event) {
        if (SpectralManager.isSpectral(event.getEntity())
                && !HardcorePlusConfig.SPECTRAL_PLAYERS_CAN_ATTACK.get()) {
            event.setCanceled(true);
        }
    }

    // Prevent breaking blocks.
    @SubscribeEvent
    public static void onLeftClickBlock(PlayerInteractEvent.LeftClickBlock event) {
        if (SpectralManager.isSpectral(event.getEntity())
                && !HardcorePlusConfig.SPECTRAL_PLAYERS_CAN_INTERACT_WITH_BLOCKS.get()) {
            event.setCanceled(true);
        }
    }

    // Prevent interacting with blocks.
    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        if (SpectralManager.isSpectral(event.getEntity())
                && !HardcorePlusConfig.SPECTRAL_PLAYERS_CAN_INTERACT_WITH_BLOCKS.get()) {
            event.setCanceled(true);
        }
    }

    // Prevent interacting with entities.
    @SubscribeEvent
    public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        if (SpectralManager.isSpectral(event.getEntity())
                && !HardcorePlusConfig.SPECTRAL_PLAYERS_CAN_INTERACT_WITH_ENTITIES.get()) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onEntityInteractSpecific(
            PlayerInteractEvent.EntityInteractSpecific event) {
        if (SpectralManager.isSpectral(event.getEntity())
                && !HardcorePlusConfig.SPECTRAL_PLAYERS_CAN_INTERACT_WITH_ENTITIES.get()) {
            event.setCanceled(true);
        }
    }

    // Prevent using items.
    @SubscribeEvent
    public static void onRightClickItem(PlayerInteractEvent.RightClickItem event) {
        if (SpectralManager.isSpectral(event.getEntity())
                && !HardcorePlusConfig.SPECTRAL_PLAYERS_CAN_INTERACT_WITH_ITEMS.get()) {
            {
                event.setCanceled(true);
            }
        }
    }
}