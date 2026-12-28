
package com.hayareyah.hardcoreplus.network;

import com.hayareyah.hardcoreplus.item.ModItems;
import net.minecraft.client.Minecraft;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record TotemRevivePayload() implements CustomPacketPayload {

    public static final TotemRevivePayload INSTANCE =
            new TotemRevivePayload();

    public static final Type<TotemRevivePayload> TYPE =
            new Type<>(
                    ResourceLocation.fromNamespaceAndPath(
                            "hardcoreplus",
                            "totem_of_reviving"
                    )
            );

    public static final StreamCodec<RegistryFriendlyByteBuf, TotemRevivePayload>
            STREAM_CODEC = StreamCodec.unit(INSTANCE);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(
            TotemRevivePayload payload,
            IPayloadContext context
    ) {
        context.enqueueWork(() -> {
            Minecraft.getInstance().gameRenderer.displayItemActivation(
                    new ItemStack(ModItems.TOTEM_OF_REVIVING.get())
            );
        });
    }
}