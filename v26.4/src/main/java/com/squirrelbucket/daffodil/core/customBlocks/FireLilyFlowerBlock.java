package com.squirrelbucket.daffodil.core.customBlocks;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import org.jspecify.annotations.Nullable;

public class FireLilyFlowerBlock extends SelfDroppingFlowerBlock implements SimpleWaterloggedBlock {
    public static final BooleanProperty LAVA_LOGGED = BooleanProperty.create("lava_logged");
    private static final int DECAY_MIN_DELAY = 60;
    private static final int DECAY_DELAY_VARIANCE = 40;

    private final @Nullable Block deadVariant;

    public FireLilyFlowerBlock(Holder<MobEffect> effect, float duration, @Nullable Block deadVariant,
                               BlockBehaviour.Properties properties) {
        super(effect, duration, properties);
        this.deadVariant = deadVariant;
        this.registerDefaultState(this.defaultBlockState().setValue(LAVA_LOGGED, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(LAVA_LOGGED);
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);
        return state == null ? null : state.setValue(LAVA_LOGGED, context.getClickedFluidState().is(FluidTags.LAVA));
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        super.onPlace(state, level, pos, oldState, movedByPiston);
        scheduleLavaTick(state, level, level, pos);
        scheduleDecayTick(level, level, pos, level.getRandom());
    }

    @Override
    protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos,
                                     Direction directionToNeighbour, BlockPos neighbourPos, BlockState neighbourState,
                                     RandomSource random) {
        scheduleLavaTick(state, level, ticks, pos);
        scheduleDecayTick(level, ticks, pos, random);
        return super.updateShape(state, level, ticks, pos, directionToNeighbour, neighbourPos, neighbourState, random);
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (deadVariant != null && isUnsustainableSupport(level.getBlockState(pos.below()))) {
            BlockState deadState = deadVariant.defaultBlockState().setValue(LAVA_LOGGED, state.getValue(LAVA_LOGGED));
            level.setBlock(pos, deadState, 3);
        }
    }

    @Override
    protected FluidState getFluidState(BlockState state) {
        return state.getValue(LAVA_LOGGED) ? Fluids.LAVA.getSource() : super.getFluidState(state);
    }

    @Override
    public boolean canPlaceLiquid(@Nullable LivingEntity user, BlockGetter level, BlockPos pos, BlockState state,
                                  FluidState fluidState) {
        return !state.getValue(LAVA_LOGGED) && fluidState.is(FluidTags.LAVA);
    }

    @Override
    public boolean placeLiquid(LevelAccessor level, BlockPos pos, BlockState state, FluidState fluidState) {
        if (!canPlaceLiquid(null, level, pos, state, fluidState)) {
            return false;
        }

        level.setBlock(pos, state.setValue(LAVA_LOGGED, true), 3);
        level.scheduleTick(pos, Fluids.LAVA, Fluids.LAVA.getTickDelay(level));
        return true;
    }

    @Override
    public ItemStack pickupBlock(@Nullable LivingEntity user, LevelAccessor level, BlockPos pos, BlockState state) {
        if (!state.getValue(LAVA_LOGGED)) {
            return ItemStack.EMPTY;
        }

        level.setBlock(pos, state.setValue(LAVA_LOGGED, false), 3);
        return new ItemStack(Items.LAVA_BUCKET);
    }

    private static void scheduleLavaTick(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos) {
        if (state.getValue(LAVA_LOGGED)) {
            ticks.scheduleTick(pos, Fluids.LAVA, Fluids.LAVA.getTickDelay(level));
        }
    }

    private void scheduleDecayTick(LevelReader level, ScheduledTickAccess ticks, BlockPos pos, RandomSource random) {
        if (deadVariant != null && isUnsustainableSupport(level.getBlockState(pos.below()))) {
            ticks.scheduleTick(pos, this, DECAY_MIN_DELAY + random.nextInt(DECAY_DELAY_VARIANCE));
        }
    }

    @Override
    protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
        return isValidSupport(state) || super.mayPlaceOn(state, level, pos);
    }

    public static boolean isValidSupport(BlockState state) {
        return state.is(Blocks.NETHERRACK) || state.is(Blocks.SOUL_SAND) || state.is(Blocks.SOUL_SOIL) || state.is(Blocks.CRIMSON_NYLIUM) || state.is(Blocks.WARPED_NYLIUM);
    }

    public static boolean isNaturalGenerationSupport(BlockState state) {
        return isValidSupport(state) && !isUnsustainableSupport(state);
    }

    private static boolean isUnsustainableSupport(BlockState state) {
        return state.is(Blocks.SOUL_SAND) || state.is(Blocks.SOUL_SOIL);
    }
}
