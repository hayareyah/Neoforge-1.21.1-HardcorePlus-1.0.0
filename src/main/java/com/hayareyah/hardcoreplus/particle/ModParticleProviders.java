package com.hayareyah.hardcoreplus.particle;

import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

import com.hayareyah.hardcoreplus.HardcorePlus;

@EventBusSubscriber(
        modid = HardcorePlus.MOD_ID,
        bus = EventBusSubscriber.Bus.MOD
)
public class ModParticleProviders {

    @SubscribeEvent
    public static void registerParticles(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(
                ModParticles.REVIVING_TOTEM.get(),
                RevivingTotemParticle.Provider::new
        );
    }
}