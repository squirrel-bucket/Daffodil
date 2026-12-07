package com.squirrelbucket.daffodil.core.customBlocks;

import com.squirrelbucket.daffodil.core.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BuddingAmethystBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;

public class PermafrostBuddingBlock extends BuddingAmethystBlock {
    private static final Direction[] DIRECTIONS = Direction.values();

    public PermafrostBuddingBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (random.nextInt(GROWTH_CHANCE) == 0) {
            tryGrowInDirection(level, pos, DIRECTIONS[random.nextInt(DIRECTIONS.length)]);
        }
    }

    void tryGrowInDirection(ServerLevel level, BlockPos pos, Direction direction) {
        BlockPos growPos = pos.relative(direction);
        BlockState relativeState = level.getBlockState(growPos);
        Block nextStage = null;

        if (BuddingAmethystBlock.canClusterGrowAtState(relativeState)) {
            nextStage = ModBlocks.SMALL_PERMAFROST_BUD.get();
        } else if (relativeState.is(ModBlocks.SMALL_PERMAFROST_BUD.get())
                && relativeState.getValue(AmethystClusterBlock.FACING) == direction) {
            nextStage = ModBlocks.MEDIUM_PERMAFROST_BUD.get();
        } else if (relativeState.is(ModBlocks.MEDIUM_PERMAFROST_BUD.get())
                && relativeState.getValue(AmethystClusterBlock.FACING) == direction) {
            nextStage = ModBlocks.LARGE_PERMAFROST_BUD.get();
        } else if (relativeState.is(ModBlocks.LARGE_PERMAFROST_BUD.get())
                && relativeState.getValue(AmethystClusterBlock.FACING) == direction) {
            nextStage = ModBlocks.PERMAFROST_CLUSTER.get();
        }

        if (nextStage != null) {
            BlockState targetState = nextStage.defaultBlockState()
                    .setValue(AmethystClusterBlock.FACING, direction)
                    .setValue(AmethystClusterBlock.WATERLOGGED, relativeState.getFluidState().is(Fluids.WATER));
            level.setBlockAndUpdate(growPos, targetState);
        }
    }
}