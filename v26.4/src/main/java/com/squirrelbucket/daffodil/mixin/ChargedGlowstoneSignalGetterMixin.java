package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.core.customBlocks.ChargedGlowstoneSignals;
import com.squirrelbucket.daffodil.core.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.SignalGetter;
import net.minecraft.world.level.block.RedstoneWireBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SignalGetter.class)
public interface ChargedGlowstoneSignalGetterMixin {
    @Inject(method = "getSignal", at = @At("RETURN"), cancellable = true)
    default void daffodil$filterConductedCrossNetworkSignals(BlockPos sourcePos, Direction direction,
                                                              CallbackInfoReturnable<Integer> callbackInfo) {
        SignalGetter level = (SignalGetter) this;
        BlockPos receiverPos = sourcePos.relative(direction.getOpposite());
        BlockState source = level.getBlockState(sourcePos);
        BlockState receiver = level.getBlockState(receiverPos);
        if (ChargedGlowstoneSignals.shouldSuppress(source, receiver, direction)) {
            callbackInfo.setReturnValue(0);
            return;
        }

        if (!source.shouldCheckWeakPower(level, sourcePos, direction)) {
            return;
        }

        int allowedSignal = source.getSignal(level, sourcePos, direction);
        for (Direction sourceDirection : Direction.values()) {
            BlockPos directSourcePos = sourcePos.relative(sourceDirection);
            BlockState directSource = level.getBlockState(directSourcePos);
            if (!ChargedGlowstoneSignals.shouldSuppress(directSource, receiver, sourceDirection)) {
                allowedSignal = Math.max(allowedSignal, level.getDirectSignal(directSourcePos, sourceDirection));
            }
        }

        callbackInfo.setReturnValue(allowedSignal);
    }

    @Inject(method = "getControlInputSignal", at = @At("RETURN"), cancellable = true)
    default void daffodil$filterCrossNetworkControlInputs(BlockPos sourcePos, Direction direction,
                                                           boolean onlyDiodes,
                                                           CallbackInfoReturnable<Integer> callbackInfo) {
        SignalGetter level = (SignalGetter) this;
        BlockState source = level.getBlockState(sourcePos);
        BlockState receiver = level.getBlockState(sourcePos.relative(direction.getOpposite()));
        if (ChargedGlowstoneSignals.shouldSuppress(source, receiver, direction)) {
            callbackInfo.setReturnValue(0);
        } else if (source.is(ModBlocks.CHARGED_GLOWSTONE_WIRE.get())) {
            callbackInfo.setReturnValue(onlyDiodes ? 0 : source.getValue(RedstoneWireBlock.POWER));
        }
    }
}