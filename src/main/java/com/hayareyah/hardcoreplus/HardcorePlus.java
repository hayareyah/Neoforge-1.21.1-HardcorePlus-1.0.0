package com.hayareyah.hardcoreplus;

import com.hayareyah.hardcoreplus.attachment.ModAttachments;
import com.hayareyah.hardcoreplus.config.HardcorePlusConfig;
import com.hayareyah.hardcoreplus.item.ModItems;
import com.hayareyah.hardcoreplus.network.ModNetworking;
import com.hayareyah.hardcoreplus.particle.ModParticles;
import com.hayareyah.hardcoreplus.sound.ModSounds;

import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

@Mod(HardcorePlus.MOD_ID)
public class HardcorePlus {

    public static final String MOD_ID = "hardcoreplus";

    public HardcorePlus(IEventBus modEventBus, ModContainer modContainer) {
        ModAttachments.ATTACHMENTS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModSounds.SOUND_EVENTS.register(modEventBus);
        ModParticles.PARTICLES.register(modEventBus);

        modEventBus.addListener(this::addCreative);
        modEventBus.addListener(ModNetworking::register);
        modContainer.registerConfig(
                ModConfig.Type.SERVER,
                HardcorePlusConfig.SPEC
        );
    }

    public void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            event.insertAfter(
                    new ItemStack(Items.TOTEM_OF_UNDYING),
                    new ItemStack(ModItems.TOTEM_OF_REVIVING.get()),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );
        }
    }
}