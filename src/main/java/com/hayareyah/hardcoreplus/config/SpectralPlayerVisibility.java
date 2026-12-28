package com.hayareyah.hardcoreplus.config;

import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.common.TranslatableEnum;

public enum SpectralPlayerVisibility implements TranslatableEnum {
    EVERYONE,
    NOBODY,
    SPECTRAL_PLAYERS,
    TEAM_MEMBERS;

    @Override
    public Component getTranslatedName() {
        return Component.translatable(
                "hardcoreplus.configuration.spectral_player_visibility." + this.name().toLowerCase()
        );
    }
}