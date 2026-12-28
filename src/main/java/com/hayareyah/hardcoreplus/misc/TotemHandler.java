package com.hayareyah.hardcoreplus.misc;

import com.hayareyah.hardcoreplus.sound.ModSounds;
import com.hayareyah.hardcoreplus.config.HardcorePlusConfig;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingUseTotemEvent;

@EventBusSubscriber(modid = "hardcoreplus")
public class TotemHandler {

    private static final RandomSource RANDOM = RandomSource.create();
    public static boolean shouldTotemFail(LivingEntity entity) {

        if (RANDOM.nextFloat() < HardcorePlusConfig.TOTEM_FAIL_CHANCE.get()) {

            entity.level().playSound(
                    null,
                    entity.getX(),
                    entity.getY(),
                    entity.getZ(),
                    ModSounds.USE_TOTEM_FAIL.get(),
                    SoundSource.PLAYERS,
                    1.0F,
                    1.0F
            );

            return true;
        }

        return false;
    }

    @SubscribeEvent
    public static void onTotemUse(LivingUseTotemEvent event) {

        if (shouldTotemFail(event.getEntity())) {

            LivingEntity entity = event.getEntity();

            // Cancel the normal Totem of Undying activation
            event.setCanceled(true);

            // Consume the totem manually
            if (entity instanceof Player player) {
                player.getInventory().removeItem(
                        player.getInventory().findSlotMatchingItem(
                                Items.TOTEM_OF_UNDYING.getDefaultInstance()
                        ),
                        1
                );
            }
        }
    }
}