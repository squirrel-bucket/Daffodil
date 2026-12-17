package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.core.customBlocks.BlackenedConduitLogic;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.ConduitBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.List;

@Mixin(ConduitBlockEntity.class)
public abstract class BlackenedConduitFrameMixin {
    @Redirect(
            method = "updateShape",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/Level;isWaterAt(Lnet/minecraft/core/BlockPos;)Z"
            )
    )
    private static boolean daffodil$requireLavaForBlackenedConduit(Level checkLevel, BlockPos checkPos,
                                                                   Level level, BlockPos conduitPos,
                                                                   List<BlockPos> effectBlocks) {
        if (BlackenedConduitLogic.isBlackenedConduit(level.getBlockState(conduitPos))) {
            return BlackenedConduitLogic.isLavaActivationPosition(checkLevel.getFluidState(checkPos));
        }
        return checkLevel.isWaterAt(checkPos);
    }

    @Redirect(
            method = "updateShape",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/block/state/BlockState;is(Lnet/minecraft/tags/TagKey;)Z"
            )
    )
    private static boolean daffodil$useBlackstoneFrame(BlockState frameState, TagKey<Block> vanillaTag,
                                                        Level level, BlockPos conduitPos, List<BlockPos> effectBlocks) {
        BlockState conduitState = level.getBlockState(conduitPos);
        return BlackenedConduitLogic.isBlackenedConduit(conduitState)
                ? BlackenedConduitLogic.isBlackstoneFrame(frameState)
                : frameState.is(vanillaTag);
    }
}