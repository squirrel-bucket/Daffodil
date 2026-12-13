package com.squirrelbucket.daffodil.core.customBlocks;

import net.minecraft.core.Direction;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.StandingAndWallBlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import org.jspecify.annotations.Nullable;

public class ChargedGlowstoneTorchItem extends StandingAndWallBlockItem {
    public ChargedGlowstoneTorchItem(Block torch, Block wallTorch, Item.Properties properties) {
        super(torch, wallTorch, Direction.UP, properties);
    }

    @Override
    protected @Nullable BlockState getPlacementState(BlockPlaceContext context) {
        if (context.getClickedFace() == Direction.UP) {
            BlockState standingState = getBlock().getStateForPlacement(context);
            if (standingState != null
                    && canPlace(context.getLevel(), standingState, context.getClickedPos())
                    && context.getLevel().isUnobstructed(standingState, context.getClickedPos(), CollisionContext.empty())) {
                return standingState;
            }
        }

        return super.getPlacementState(context);
    }
}