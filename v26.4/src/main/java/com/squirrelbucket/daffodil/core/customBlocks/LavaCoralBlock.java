package com.squirrelbucket.daffodil.core.customBlocks;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CoralBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class LavaCoralBlock extends CoralBlock implements LavaLivingCoral {
    public LavaCoralBlock(Block deadBlock, BlockBehaviour.Properties properties) {
        super(deadBlock, properties);
    }

    @Override
    protected boolean scanForWater(BlockGetter level, BlockPos blockPos) {
        return LavaCoralSupport.hasAdjacentLava(level, blockPos);
    }
}