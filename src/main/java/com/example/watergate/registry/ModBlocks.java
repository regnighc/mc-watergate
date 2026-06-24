package com.example.watergate.registry;

import com.example.watergate.block.WatergateBlock;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockSoundGroup;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlocks {

    public static final Block WATERGATE_BLOCK = register(
        "watergate_block",
        new WatergateBlock(
            AbstractBlock.Settings.create()
                .nonOpaque()          // allow transparent rendering
                .noCollision()        // entities pass through
                .strength(0.3f)
                .sounds(BlockSoundGroup.GLASS)
        )
    );

    private static Block register(String name, Block block) {
        Identifier id = Identifier.of("watergate", name);
        Registry.register(Registries.BLOCK, id, block);
        Registry.register(Registries.ITEM, id, new BlockItem(block, new Item.Settings()));
        return block;
    }

    public static void initialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS)
            .register(entries -> entries.add(WATERGATE_BLOCK));
    }
}
