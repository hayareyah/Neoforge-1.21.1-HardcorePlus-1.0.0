
package com.hayareyah.hardcoreplus.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.EffectRenderingInventoryScreen;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static com.hayareyah.hardcoreplus.spectral.SpectralManager.isSpectral;

@Mixin(EffectRenderingInventoryScreen.class)
public abstract class InventoryEffectMixin {

    @Inject(
            method = "renderEffects",
            at = @At("HEAD"),
            cancellable = true
    )
    private void hardcoreplus$hideInventoryEffects(
            GuiGraphics graphics,
            int mouseX,
            int mouseY,
            CallbackInfo ci
    ) {
        Minecraft minecraft = Minecraft.getInstance();

        if (minecraft.player != null
                && isSpectral(minecraft.player)) {
            ci.cancel();
        }
    }
}