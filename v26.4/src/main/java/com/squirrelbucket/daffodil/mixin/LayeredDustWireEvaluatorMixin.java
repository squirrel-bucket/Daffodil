package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.core.ModBlocks;
import com.squirrelbucket.daffodil.core.customBlocks.LayeredDustWireBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RedstoneWireBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.redstone.RedstoneWireEvaluator;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(RedstoneWireEvaluator.class)
public abstract class LayeredDustWireEvaluatorMixin {
    @Shadow @Final protected RedstoneWireBlock wireBlock;

    @Inject(method = "getIncomingWireSignal", at = @At("RETURN"), cancellable = true)
    private void daffodil$includeLayeredWirePower(Level level, BlockPos pos,
                                                  CallbackInfoReturnable<Integer> callbackInfo) {
        boolean charged = this.wireBlock == ModBlocks.CHARGED_GLOWSTONE_WIRE.get();
        if (!charged && this.wireBlock != Blocks.REDSTONE_WIRE) {
            return;
        }

        int incomingPower = callbackInfo.getReturnValueI();
        for (Direction direction : Direction.Plane.HORIZONTAL) {
            BlockPos neighborPos = pos.relative(direction);
            BlockState neighborState = level.getBlockState(neighborPos);
            if (neighborState.is(ModBlocks.LAYERED_DUST_WIRE.get())
                    && LayeredDustWireBlock.connectsChannel(neighborState, direction, charged)) {
                incomingPower = Math.max(incomingPower,
                        Math.max(0, LayeredDustWireBlock.channelPower(neighborState, charged) - 1));
            }
        }

        callbackInfo.setReturnValue(incomingPower);
    }
}