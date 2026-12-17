package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.core.customBlocks.LavaCoralSupport;
import com.squirrelbucket.daffodil.core.customBlocks.LavaCoralFluidLogging;
import com.squirrelbucket.daffodil.core.customBlocks.LavaLivingCoral;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.BaseCoralPlantTypeBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BaseCoralPlantTypeBlock.class)
public abstract class LavaCoralSupportMixin {
    @Inject(method = "scanForWater", at = @At("RETURN"), cancellable = true)
    private static void daffodil$requireLavaForCustomCoral(BlockState state, BlockGetter level, BlockPos pos,
                                                           CallbackInfoReturnable<Boolean> callbackInfo) {
        if (state.getBlock() instanceof LavaLivingCoral) {
            callbackInfo.setReturnValue(LavaCoralFluidLogging.isLavaLogged(state)
                    || LavaCoralSupport.hasAdjacentLava(level, pos));
        }
    }
}