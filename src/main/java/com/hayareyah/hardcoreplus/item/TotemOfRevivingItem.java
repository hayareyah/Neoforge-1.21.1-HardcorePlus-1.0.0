
package com.hayareyah.hardcoreplus.item;

import com.hayareyah.hardcoreplus.misc.TotemHandler;
import com.hayareyah.hardcoreplus.network.TotemRevivePayload;
import com.hayareyah.hardcoreplus.particle.ModParticles;
import com.hayareyah.hardcoreplus.spectral.SpectralManager;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import net.neoforged.neoforge.network.PacketDistributor;

import static com.hayareyah.hardcoreplus.spectral.SpectralManager.isSpectral;

public class TotemOfRevivingItem extends Item {

    public TotemOfRevivingItem(Properties properties) {
        super(properties);
    }

    @Override
    public void inventoryTick(
            ItemStack stack,
            Level level,
            Entity entity,
            int slotId,
            boolean isSelected
    ) {
        super.inventoryTick(stack, level, entity, slotId, isSelected);

        // Server side only
        if (level.isClientSide()) {
            return;
        }

        if (!(entity instanceof ServerPlayer player)) {
            return;
        }

        if (!isSpectral(player)) {
            return;
        }

        // Check whether the totem fails
        boolean failed = TotemHandler.shouldTotemFail(player);

        // Always consume one Totem of Reviving
        stack.shrink(1);

        // Stop if the totem fails
        if (failed) {
            return;
        }

        // Trigger the custom vanilla Totem activation animation
        PacketDistributor.sendToPlayer(
                player,
                TotemRevivePayload.INSTANCE
        );

        // Spawn Totem of Undying particles
        if (level instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(
                    ModParticles.REVIVING_TOTEM.get(),
                    player.getX(),
                    player.getY() + player.getBbHeight() / 2.0,
                    player.getZ(),
                    100,
                    0.0,
                    0.0,
                    0.0,
                    0.5
            );
        }

        // Play vanilla Totem of Undying sound
        level.playSound(
                null,
                player.getX(),
                player.getY(),
                player.getZ(),
                SoundEvents.TOTEM_USE,
                SoundSource.PLAYERS,
                1.0F,
                1.0F
        );

        // Disable spectral mode
        SpectralManager.disable(player);
    }
}