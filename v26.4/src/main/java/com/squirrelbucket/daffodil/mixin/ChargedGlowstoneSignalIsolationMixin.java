package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.core.customBlocks.ChargedGlowstoneSignals;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockBehaviour.BlockStateBase.class)
public abstract class ChargedGlowstoneSignalIsolationMixin {
    @Inject(method = "getSignal", at = @At("RETURN"), cancellable = true)
    private void daffodil$filterCrossNetworkWeakSignals(BlockGetter level, BlockPos pos, Direction direction,
                                                         CallbackInfoReturnable<Integer> callbackInfo) {
        BlockState source = level.getBlockState(pos);
        BlockState receiver = level.getBlockState(pos.relative(direction.getOpposite()));
        if (ChargedGlowstoneSignals.shouldSuppress(source, receiver, direction)) {
            callbackInfo.setReturnValue(0);
        }
    }

    @Inject(method = "getDirectSignal", at = @At("RETURN"), cancellable = true)
    private void daffodil$filterCrossNetworkDirectSignals(BlockGetter level, BlockPos pos, Direction direction,
                                                           CallbackInfoReturnable<Integer> callbackInfo) {
        BlockState source = level.getBlockState(pos);
        BlockState receiver = level.getBlockState(pos.relative(direction.getOpposite()));
        if (ChargedGlowstoneSignals.shouldSuppress(source, receiver, direction)) {
            callbackInfo.setReturnValue(0);
        }
    }
}