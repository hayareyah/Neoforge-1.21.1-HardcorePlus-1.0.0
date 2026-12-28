package com.hayareyah.hardcoreplus.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.TotemParticle;

public class RevivingTotemParticle extends TotemParticle {

    protected RevivingTotemParticle(
            ClientLevel level,
            double x, double y, double z,
            double xd, double yd, double zd,
            SpriteSet sprites
    ) {
        super(level, x, y, z, xd, yd, zd, sprites);

        // Custom particle colors
        if (this.random.nextBoolean()) {
            this.setColor(0.906F, 0.486F, 0.337F);
        } else {
            this.setColor(0.290F, 0.929F, 0.851F);
        }
    }

    public static class Provider implements net.minecraft.client.particle.ParticleProvider<
            net.minecraft.core.particles.SimpleParticleType> {

        private final SpriteSet sprites;

        public Provider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Override
        public net.minecraft.client.particle.Particle createParticle(
                net.minecraft.core.particles.SimpleParticleType type,
                ClientLevel level,
                double x, double y, double z,
                double xd, double yd, double zd
        ) {
            return new RevivingTotemParticle(
                    level, x, y, z,
                    xd, yd, zd,
                    sprites
            );
        }
    }
}