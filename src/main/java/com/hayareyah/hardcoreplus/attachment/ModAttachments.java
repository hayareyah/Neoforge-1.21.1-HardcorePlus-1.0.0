package com.hayareyah.hardcoreplus.attachment;

import com.hayareyah.hardcoreplus.HardcorePlus;

import com.mojang.serialization.Codec;

import net.minecraft.network.codec.ByteBufCodecs;

import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public class ModAttachments {

    public static final DeferredRegister<AttachmentType<?>> ATTACHMENTS =
            DeferredRegister.create(
                    NeoForgeRegistries.ATTACHMENT_TYPES,
                    HardcorePlus.MOD_ID
            );

    public static final Supplier<AttachmentType<Boolean>> SPECTRAL =
            ATTACHMENTS.register(
                    "spectral",
                    () -> AttachmentType.builder(() -> false)
                            .serialize(Codec.BOOL)
                            .sync(ByteBufCodecs.BOOL)
                            .copyOnDeath()
                            .build()
            );
}