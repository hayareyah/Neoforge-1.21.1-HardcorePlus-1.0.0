package com.hayareyah.hardcoreplus.mixin.client;

import com.hayareyah.hardcoreplus.config.HardcorePlusConfig;
import com.hayareyah.hardcoreplus.config.SpectralPlayerVisibility;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import static com.hayareyah.hardcoreplus.spectral.SpectralManager.isSpectral;

@Mixin(Entity.class)
public abstract class EntityMixin {

    @Inject(
            method = "isInvisibleTo",
            at = @At("HEAD"),
            cancellable = true
    )
    private void hardcoreplus$showInvisiblePlayers(
            Player viewer,
            CallbackInfoReturnable<Boolean> cir
    ) {
        Entity entity = (Entity) (Object) this;

        if (!(entity instanceof Player player)
                || viewer == null
                || !player.isInvisible()
                || !isSpectral(player)) {
            return;
        }
        if (player == viewer) {
            cir.setReturnValue(false);
            return;
        }
        SpectralPlayerVisibility visibility =
                HardcorePlusConfig.SPECTRAL_PLAYER_VISIBILITY.get();

        switch (visibility) {
            case EVERYONE ->
                    cir.setReturnValue(false);

            case NOBODY ->
                    cir.setReturnValue(true);

            case SPECTRAL_PLAYERS ->
                    cir.setReturnValue(!isSpectral(viewer));

            case TEAM_MEMBERS ->
                    cir.setReturnValue(!player.isAlliedTo(viewer));
        }
    }
}