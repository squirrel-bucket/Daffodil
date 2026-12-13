package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.core.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RedstoneWireBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(RedstoneWireBlock.class)
public abstract class ChargedGlowstoneWireConnectionMixin {
    @Inject(method = "shouldRedstoneWireConnectTo", at = @At("HEAD"), cancellable = true)
    private void daffodil$allowCrossNetworkVisualConnections(BlockState state, BlockGetter level, BlockPos pos,
                                                              @Nullable Direction direction,
                                                              CallbackInfoReturnable<Boolean> callbackInfo) {
        if (direction == null) {
            return;
        }

        BlockState adjacentWire = level.getBlockState(pos.relative(direction.getOpposite()));
        if (adjacentWire.getBlock() instanceof RedstoneWireBlock
                && adjacentWire.is(ModBlocks.CHARGED_GLOWSTONE_WIRE.get())
                != (((Object) this) == ModBlocks.CHARGED_GLOWSTONE_WIRE.get())) {
            callbackInfo.setReturnValue(true);
        }
    }

    @Inject(method = "checkCornerChangeAt", at = @At("HEAD"))
    private void daffodil$refreshCrossNetworkStairConnections(Level level, BlockPos pos, CallbackInfo callbackInfo) {
        BlockState wireState = level.getBlockState(pos);
        Block currentWire = (Block) (Object) this;
        if (!(wireState.getBlock() instanceof RedstoneWireBlock) || wireState.getBlock() == currentWire) {
            return;
        }

        for (Direction direction : Direction.Plane.HORIZONTAL) {
            BlockPos neighborPos = pos.relative(direction);
            level.neighborShapeChanged(direction, pos, neighborPos, level.getBlockState(neighborPos),
                    Block.UPDATE_ALL, 512);
        }
    }

    @Inject(method = "updateIndirectNeighbourShapes", at = @At("TAIL"))
    private void daffodil$refreshOtherWireStairShape(BlockState state, LevelAccessor level, BlockPos pos,
                                                     int updateFlags, int updateLimit, CallbackInfo callbackInfo) {
        Block currentWire = (Block) (Object) this;
        for (Direction direction : Direction.Plane.HORIZONTAL) {
            if (!state.getValue(RedstoneWireBlock.PROPERTY_BY_DIRECTION.get(direction)).isConnected()) {
                continue;
            }

            BlockPos adjacentPos = pos.relative(direction);
            if (level.getBlockState(adjacentPos).is(currentWire)) {
                continue;
            }

            daffodil$refreshCrossNetworkWire(level, direction, adjacentPos.below(), updateFlags, updateLimit);
            daffodil$refreshCrossNetworkWire(level, direction, adjacentPos.above(), updateFlags, updateLimit);
        }
    }

    private void daffodil$refreshCrossNetworkWire(LevelAccessor level, Direction direction, BlockPos wirePos,
                                                  int updateFlags, int updateLimit) {
        BlockState wireState = level.getBlockState(wirePos);
        Block currentWire = (Block) (Object) this;
        if (wireState.getBlock() instanceof RedstoneWireBlock && !wireState.is(currentWire)) {
            BlockPos neighborPos = wirePos.relative(direction.getOpposite());
            level.neighborShapeChanged(direction.getOpposite(), wirePos, neighborPos,
                    level.getBlockState(neighborPos), updateFlags, updateLimit);
        }
    }
}