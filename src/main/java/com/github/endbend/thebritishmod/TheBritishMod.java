package com.github.endbend.thebritishmod;

import com.github.endbend.thebritishmod.block.ModBlocks;
import com.github.endbend.thebritishmod.item.ModItems;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TheBritishMod implements ModInitializer {
    public static final String MOD_ID = "thebritishmod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModItems.registerModItems();
        ModBlocks.registerModBlocks();
    }
}
