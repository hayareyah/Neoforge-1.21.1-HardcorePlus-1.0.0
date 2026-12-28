package com.hayareyah.hardcoreplus.item;

import com.hayareyah.hardcoreplus.HardcorePlus;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;

public class ModItems {

    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(HardcorePlus.MOD_ID);

    public static final DeferredItem<Item> TOTEM_OF_REVIVING =
            ITEMS.register("totem_of_reviving",
                    () -> new TotemOfRevivingItem(
                            new Item.Properties()
                                    .stacksTo(1)
                                    .rarity(Rarity.UNCOMMON)
                    ));
}