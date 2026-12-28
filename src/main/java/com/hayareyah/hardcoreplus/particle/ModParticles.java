package com.hayareyah.hardcoreplus.particle;

import com.hayareyah.hardcoreplus.HardcorePlus;

import net.minecraft.core.particles.SimpleParticleType;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModParticles {

    public static final DeferredRegister<net.minecraft.core.particles.ParticleType<?>> PARTICLES =
            DeferredRegister.create(
                    net.minecraft.core.registries.BuiltInRegistries.PARTICLE_TYPE,
                    HardcorePlus.MOD_ID
            );

    public static final Supplier<SimpleParticleType> REVIVING_TOTEM =
            PARTICLES.register(
                    "reviving_totem",
                    () -> new SimpleParticleType(false)
            );
}