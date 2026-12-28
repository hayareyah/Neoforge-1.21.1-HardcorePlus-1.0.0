
package com.hayareyah.hardcoreplus.client.spectral;

import net.minecraft.client.Minecraft;
import net.minecraft.world.effect.MobEffects;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.api.distmarker.Dist;

import net.neoforged.neoforge.client.event.RenderGuiLayerEvent;

@EventBusSubscriber(
        modid = "hardcoreplus",
        value = Dist.CLIENT
)
public class SpectralHudHandler {

    @SubscribeEvent
    public static void onRenderGuiLayer(RenderGuiLayerEvent.Pre event) {

        Minecraft minecraft = Minecraft.getInstance();

        if (minecraft.player == null) {
            return;
        }

        // Invisibility is synchronized by Minecraft to clients.
        // Use it here because persistent NBT is not automatically
        // synchronized to other clients.
        if (!minecraft.player.hasEffect(MobEffects.INVISIBILITY)) {
            return;
        }

        // Keep the hotbar.
        if (event.getName().getPath().equals("hotbar")) {
            return;
        }

        // Hide every other HUD layer, including:
        // Health, armor, hunger, experience, crosshair,
        // potion effects, air bubbles and other HUD indicators.
        event.setCanceled(true);
    }
}
