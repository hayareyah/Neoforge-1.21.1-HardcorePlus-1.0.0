package com.hayareyah.hardcoreplus.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public class HardcorePlusConfig {
    private static final ModConfigSpec.Builder BUILDER =
            new ModConfigSpec.Builder();

    public static final ModConfigSpec.DoubleValue TOTEM_FAIL_CHANCE;
    public static final ModConfigSpec.DoubleValue TOTEM_HEALTH_RESTORE;

    public static final ModConfigSpec.BooleanValue SPECTRAL_PLAYERS_CAN_ATTACK;
    public static final ModConfigSpec.BooleanValue SPECTRAL_PLAYERS_CAN_BE_HURT;
    public static final ModConfigSpec.BooleanValue SPECTRAL_PLAYERS_CAN_INTERACT_WITH_BLOCKS;
    public static final ModConfigSpec.BooleanValue SPECTRAL_PLAYERS_CAN_INTERACT_WITH_ITEMS;
    public static final ModConfigSpec.BooleanValue SPECTRAL_PLAYERS_CAN_INTERACT_WITH_ENTITIES;

    public static final ModConfigSpec.EnumValue<SpectralPlayerVisibility> SPECTRAL_PLAYER_VISIBILITY;

    static {

        BUILDER.push("totems");

        TOTEM_FAIL_CHANCE = BUILDER
                .comment("Chance that a Totem of Undying fails to activate.")
                .translation("hardcoreplus.configuration.totem_fail_chance")
                .defineInRange("totemFailChance", 0.25D, 0.0D, 1.0D);

        TOTEM_HEALTH_RESTORE = BUILDER
                .comment("Amount of health restored when a Totem of Undying activates.")
                .translation("hardcoreplus.configuration.totem_health_restore")
                .defineInRange("totemHealthRestore", 1.0, 1.0, 48.0);
        BUILDER.pop();

        BUILDER.push("spectral_state");

        SPECTRAL_PLAYER_VISIBILITY = BUILDER
                .comment("Controls which players can see spectral players.")
                .translation("hardcoreplus.configuration.spectral_player_visibility")
                .defineEnum("spectralPlayerVisibility", SpectralPlayerVisibility.EVERYONE);

        SPECTRAL_PLAYERS_CAN_ATTACK = BUILDER
                .comment("Allows spectral players to attack other entities.")
                .translation("hardcoreplus.configuration.spectral_players_can_attack")
                .define("spectralPlayersCanAttack", false);

        SPECTRAL_PLAYERS_CAN_BE_HURT = BUILDER
                .comment("Allows spectral players to receive damage.")
                .translation("hardcoreplus.configuration.spectral_players_can_be_hurt")
                .define("spectralPlayersCanBeHurt", false);

        SPECTRAL_PLAYERS_CAN_INTERACT_WITH_BLOCKS = BUILDER
                .comment("Allows spectral players to interact with blocks.")
                .translation("hardcoreplus.configuration.spectral_players_can_interact_with_blocks")
                .define("spectralPlayersCanInteractWithBlocks", false);

        SPECTRAL_PLAYERS_CAN_INTERACT_WITH_ITEMS = BUILDER
                .comment("Allows spectral players to interact with items.")
                .translation("hardcoreplus.configuration.spectral_players_can_interact_with_items")
                .define("spectralPlayersCanInteractWithItems", false);

        SPECTRAL_PLAYERS_CAN_INTERACT_WITH_ENTITIES = BUILDER
                .comment("Allows spectral players to interact with entities.")
                .translation("hardcoreplus.configuration.spectral_players_can_interact_with_entities")
                .define("spectralPlayersCanInteractWithEntities", false);
        BUILDER.pop();
    }
    public static final ModConfigSpec SPEC = BUILDER.build();
}