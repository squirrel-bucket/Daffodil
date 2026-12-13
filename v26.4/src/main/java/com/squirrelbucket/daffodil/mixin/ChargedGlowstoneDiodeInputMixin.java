package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.core.customBlocks.ChargedGlowstoneSignals;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DiodeBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(DiodeBlock.class)
public abstract class ChargedGlowstoneDiodeInputMixin {
    @Inject(method = "getInputSignal", at = @At("RETURN"), cancellable = true)
    private void daffodil$filterCrossNetworkDiodeInputs(Level level, BlockPos pos, BlockState state,
                                                        CallbackInfoReturnable<Integer> callbackInfo) {
        Direction facing = state.getValue(DiodeBlock.FACING);
        BlockState input = level.getBlockState(pos.relative(facing));
        if (ChargedGlowstoneSignals.shouldSuppress(input, state)) {
            callbackInfo.setReturnValue(0);
        }
    }
}