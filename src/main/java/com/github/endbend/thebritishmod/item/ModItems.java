package com.github.endbend.thebritishmod.item;

import com.github.endbend.thebritishmod.TheBritishMod;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final Item ONE_POUND_COIN = registerItem("one_pound_coin", new Item(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(TheBritishMod.MOD_ID, "one_pound_coin")))));


    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(TheBritishMod.MOD_ID, name), item);
    }

    public static void registerModItems() {
        TheBritishMod.LOGGER.info("Registering Mod Items for " + TheBritishMod.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(ONE_POUND_COIN);
        });
    }
}
