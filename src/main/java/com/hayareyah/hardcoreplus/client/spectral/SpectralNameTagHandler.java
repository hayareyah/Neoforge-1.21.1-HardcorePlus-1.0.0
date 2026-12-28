package com.hayareyah.hardcoreplus.client.spectral;

import net.minecraft.world.entity.player.Player;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

import net.neoforged.neoforge.client.event.RenderNameTagEvent;
import net.neoforged.neoforge.common.util.TriState;

import com.hayareyah.hardcoreplus.spectral.SpectralManager;

@EventBusSubscriber(
        modid = "hardcoreplus",
        value = net.neoforged.api.distmarker.Dist.CLIENT
)
public class SpectralNameTagHandler {

    @SubscribeEvent
    public static void onRenderName(RenderNameTagEvent event) {

        if (event.getEntity() instanceof Player player
                && SpectralManager.isSpectral(player)) {

            event.setCanRender(TriState.FALSE);
        }
    }
}