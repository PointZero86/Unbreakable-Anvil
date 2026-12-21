package com.pointzero.unbreakableanvil.item;

import com.pointzero.unbreakableanvil.UnbreakableAnvil;
import com.pointzero.unbreakableanvil.block.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModItemGroups {
    public static final ResourceKey<CreativeModeTab> UNBREAKABLE_ANVIL_KEY =
            ResourceKey.create(BuiltInRegistries.CREATIVE_MODE_TAB.key(),
                    ResourceLocation.fromNamespaceAndPath(UnbreakableAnvil.MOD_ID, "creative_tab"));

    public static final CreativeModeTab UNBREAKABLE_ANVIL_GROUP = FabricItemGroup.builder()
            .icon(() -> new ItemStack(ModBlocks.NETHERITE_ANVIL.asItem()))
            .title(Component.translatable("itemGroup.unbreakable-anvil"))
            // Anvils
            .displayItems((params, output) -> {
                output.accept(ModBlocks.NETHERITE_ANVIL);
                output.accept(ModBlocks.CHIPPED_NETHERITE_ANVIL);
                output.accept(ModBlocks.DAMAGED_NETHERITE_ANVIL);
            })
            .build();

    public static void initialize() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, UNBREAKABLE_ANVIL_KEY, UNBREAKABLE_ANVIL_GROUP);
    }
}
