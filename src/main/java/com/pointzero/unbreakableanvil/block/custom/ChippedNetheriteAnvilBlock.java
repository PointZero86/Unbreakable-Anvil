package com.pointzero.unbreakableanvil.block.custom;

import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.level.block.AnvilBlock;

public class ChippedNetheriteAnvilBlock extends AnvilBlock {
    public ChippedNetheriteAnvilBlock(Properties settings) {
        super(settings);
    }

    @Override
    protected void falling(FallingBlockEntity fallingBlockEntity) {
        fallingBlockEntity.setHurtsEntities(3.0F, 70);
    }

}