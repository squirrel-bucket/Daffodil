package com.squirrelbucket.daffodil.core.customBlocks;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import org.jspecify.annotations.Nullable;

public final class LavaCoralFluidLogging {
    private LavaCoralFluidLogging() {}

    public static BlockState defaultState(BlockState state) {
        return state.setValue(BlockStateProperties.WATERLOGGED, false).setValue(LavaLivingCoral.LAVA_LOGGED, false);
    }

    public static BlockState placementState(BlockState state, FluidState fluidState) {
        boolean waterlogged = fluidState.is(FluidTags.WATER) && fluidState.isFull();
        boolean lavaLogged = fluidState.is(FluidTags.LAVA);
        return state.setValue(BlockStateProperties.WATERLOGGED, waterlogged)
                .setValue(LavaLivingCoral.LAVA_LOGGED, lavaLogged);
    }

    public static BlockState lavaLoggedState(BlockState state) {
        if (!state.hasProperty(LavaLivingCoral.LAVA_LOGGED)) {
            return state;
        }
        return state.setValue(BlockStateProperties.WATERLOGGED, false)
                .setValue(LavaLivingCoral.LAVA_LOGGED, true);
    }

    public static boolean isLavaLogged(BlockState state) {
        return state.hasProperty(LavaLivingCoral.LAVA_LOGGED)
                && state.getValue(LavaLivingCoral.LAVA_LOGGED);
    }

    public static FluidState fluidState(BlockState state, FluidState fallback) {
        return isLavaLogged(state) ? Fluids.LAVA.getSource() : fallback;
    }

    public static void scheduleLavaTick(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos) {
        if (isLavaLogged(state)) {
            ticks.scheduleTick(pos, Fluids.LAVA, Fluids.LAVA.getTickDelay(level));
        }
    }

    public static boolean canPlaceLiquid(BlockState state, FluidState fluidState) {
        return !state.getValue(BlockStateProperties.WATERLOGGED)
                && !isLavaLogged(state)
                && (fluidState.is(FluidTags.WATER) || fluidState.is(FluidTags.LAVA));
    }

    public static boolean placeLiquid(LevelAccessor level, BlockPos pos, BlockState state, FluidState fluidState) {
        if (!canPlaceLiquid(state, fluidState)) {
            return false;
        }

        BlockState filledState = fluidState.is(FluidTags.LAVA)
                ? lavaLoggedState(state)
                : state.setValue(BlockStateProperties.WATERLOGGED, true);
        level.setBlock(pos, filledState, 3);
        level.scheduleTick(pos, fluidState.getType(), fluidState.getType().getTickDelay(level));
        return true;
    }

    public static ItemStack pickupBlock(@Nullable LivingEntity user, LevelAccessor level, BlockPos pos, BlockState state) {
        if (isLavaLogged(state)) {
            level.setBlock(pos, state.setValue(LavaLivingCoral.LAVA_LOGGED, false), 3);
            return new ItemStack(Items.LAVA_BUCKET);
        }
        if (state.getValue(BlockStateProperties.WATERLOGGED)) {
            level.setBlock(pos, state.setValue(BlockStateProperties.WATERLOGGED, false), 3);
            return new ItemStack(Items.WATER_BUCKET);
        }
        return ItemStack.EMPTY;
    }
}