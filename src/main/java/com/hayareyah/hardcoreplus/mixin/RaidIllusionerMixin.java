
package com.hayareyah.hardcoreplus.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.monster.Illusioner;
import net.minecraft.world.entity.raid.Raid;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Raid.class)
public abstract class RaidIllusionerMixin {

    @Shadow
    private ServerLevel level;

    @Shadow
    public abstract int getGroupsSpawned();

    @Unique
    private boolean yourmod$spawnedIllusionerWave5;

    @Unique
    private boolean yourmod$spawnedIllusionerWave6;

    @Unique
    private boolean yourmod$spawnedIllusionerWave7;

    @Inject(
            method = "spawnGroup",
            at = @At("HEAD")
    )
    private void yourmod$spawnIllusioners(
            BlockPos pos,
            CallbackInfo ci
    ) {
        Raid raid = (Raid) (Object) this;

        // spawnGroup is called before the wave counter increments
        int wave = raid.getGroupsSpawned() + 1;

        int illusionerCount = switch (wave) {
            case 5, 6 -> 1;
            case 7 -> 2;
            default -> 0;
        };

        if (illusionerCount == 0) {
            return;
        }

        // Prevent duplicate spawning for the same wave
        if (wave == 5 && yourmod$spawnedIllusionerWave5) return;
        if (wave == 6 && yourmod$spawnedIllusionerWave6) return;
        if (wave == 7 && yourmod$spawnedIllusionerWave7) return;

        if (wave == 5) yourmod$spawnedIllusionerWave5 = true;
        if (wave == 6) yourmod$spawnedIllusionerWave6 = true;
        if (wave == 7) yourmod$spawnedIllusionerWave7 = true;

        DifficultyInstance difficulty =
                level.getCurrentDifficultyAt(pos);

        for (int i = 0; i < illusionerCount; i++) {

            Illusioner illusioner =
                    EntityType.ILLUSIONER.create(level);

            if (illusioner == null) continue;

            illusioner.moveTo(
                    pos.getX() + 0.5 + i,
                    pos.getY(),
                    pos.getZ() + 0.5,
                    level.random.nextFloat() * 360.0F,
                    0.0F
            );

            illusioner.finalizeSpawn(
                    level,
                    difficulty,
                    MobSpawnType.EVENT,
                    null
            );

            // Register as a real raid member.
            raid.joinRaid(
                    wave,
                    illusioner,
                    pos,
                    false
            );
        }
    }
}