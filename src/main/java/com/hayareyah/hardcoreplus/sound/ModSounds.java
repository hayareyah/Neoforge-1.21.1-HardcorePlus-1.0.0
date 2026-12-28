
package com.hayareyah.hardcoreplus.sound;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ModSounds {

    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(Registries.SOUND_EVENT, "hardcoreplus");

    public static final DeferredHolder<SoundEvent, SoundEvent> USE_TOTEM_FAIL =
            SOUND_EVENTS.register("use_totem_fail", () ->
                    SoundEvent.createVariableRangeEvent(
                            ResourceLocation.fromNamespaceAndPath("hardcoreplus", "use_totem_fail")
                    )
            );
}