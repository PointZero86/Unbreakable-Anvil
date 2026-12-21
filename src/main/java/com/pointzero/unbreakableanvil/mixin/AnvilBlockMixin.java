package com.pointzero.unbreakableanvil.mixin;


import com.pointzero.unbreakableanvil.block.ModBlocks;
import net.minecraft.world.level.block.AnvilBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AnvilBlock.class)
public class AnvilBlockMixin {

    @Inject(method = "damage", at = @At("HEAD"), cancellable = true)
    private static void preventAnvilDamage(BlockState blockState, CallbackInfoReturnable<BlockState> cir)
    {
        if (blockState.is(ModBlocks.NETHERITE_ANVIL)
                || blockState.is(ModBlocks.CHIPPED_NETHERITE_ANVIL)
                || blockState.is(ModBlocks.DAMAGED_NETHERITE_ANVIL)) {
            cir.setReturnValue(blockState);
        }
    }
}
