package com.pointzero.unbreakableanvil.block;

import com.pointzero.unbreakableanvil.UnbreakableAnvil;
import com.pointzero.unbreakableanvil.block.custom.NetheriteAnvilBlock;
import com.pointzero.unbreakableanvil.item.ModItemGroups;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class ModBlocks {
    public static final Block NETHERITE_ANVIL = register(
            new NetheriteAnvilBlock(BlockBehaviour.Properties.of()
                    .sound(SoundType.ANVIL)
                    .requiresCorrectToolForDrops()
                    .destroyTime(12)
                    .explosionResistance(2000)),
            "netherite_anvil",
            true

    );

    public static final Block CHIPPED_NETHERITE_ANVIL = register(
            new NetheriteAnvilBlock(BlockBehaviour.Properties.of()
                    .sound(SoundType.ANVIL)
                    .requiresCorrectToolForDrops()
                    .destroyTime(11)
                    .explosionResistance(1800)),
            "chipped_netherite_anvil",
            true

    );

    public static final Block DAMAGED_NETHERITE_ANVIL = register(
            new NetheriteAnvilBlock(BlockBehaviour.Properties.of()
                    .sound(SoundType.ANVIL)
                    .requiresCorrectToolForDrops()
                    .destroyTime(10)
                    .explosionResistance(1600)),
            "damaged_netherite_anvil",
            true

    );

    // Block Register
    public static Block register(Block block, String name, boolean shouldRegisterItem) {
        // Register the block and its item.
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(UnbreakableAnvil.MOD_ID, name);

        // Sometimes, you may not want to register an item for the block.
        // Eg: if it's a technical block like `minecraft:air` or `minecraft:end_gateway`
        if (shouldRegisterItem) {
            BlockItem blockItem = new BlockItem(block, new Item.Properties());
            Registry.register(BuiltInRegistries.ITEM, id, blockItem);
        }

        return Registry.register(BuiltInRegistries.BLOCK, id, block);
    }

    public static void initialize() {
    }
}
