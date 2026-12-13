package com.squirrelbucket.daffodil.core.customBlocks;

import com.squirrelbucket.daffodil.core.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RedstoneWireBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.redstone.Orientation;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;

public class LayeredDustWireBlock extends Block {
    public static final EnumProperty<Direction.Axis> REDSTONE_AXIS = EnumProperty.create(
            "redstone_axis", Direction.Axis.class, Direction.Axis.X, Direction.Axis.Z);
    public static final IntegerProperty REDSTONE_POWER = IntegerProperty.create("redstone_power", 0, 15);
    public static final IntegerProperty CHARGED_POWER = IntegerProperty.create("charged_power", 0, 15);

    private static final VoxelShape SHAPE = Shapes.or(
            Block.box(3, 0, 3, 13, 1, 13),
            Block.box(0, 0, 6, 16, 1, 10),
            Block.box(6, 0, 0, 10, 1, 16));

    public LayeredDustWireBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.defaultBlockState()
                .setValue(REDSTONE_AXIS, Direction.Axis.X)
                .setValue(REDSTONE_POWER, 0)
                .setValue(CHARGED_POWER, 0));
    }

    public static Direction.Axis channelAxis(BlockState state, boolean charged) {
        Direction.Axis redstoneAxis = state.getValue(REDSTONE_AXIS);
        return charged ? perpendicular(redstoneAxis) : redstoneAxis;
    }

    public static boolean connectsChannel(BlockState state, Direction direction, boolean charged) {
        return direction.getAxis() == channelAxis(state, charged);
    }

    public static int channelPower(BlockState state, boolean charged) {
        return state.getValue(charged ? CHARGED_POWER : REDSTONE_POWER);
    }

    public static Direction.Axis perpendicular(Direction.Axis axis) {
        return axis == Direction.Axis.X ? Direction.Axis.Z : Direction.Axis.X;
    }

    public static Direction.Axis inferAxis(BlockState wireState, Direction fallbackDirection) {
        int xConnections = (wireState.getValue(RedstoneWireBlock.EAST).isConnected() ? 1 : 0)
                + (wireState.getValue(RedstoneWireBlock.WEST).isConnected() ? 1 : 0);
        int zConnections = (wireState.getValue(RedstoneWireBlock.NORTH).isConnected() ? 1 : 0)
                + (wireState.getValue(RedstoneWireBlock.SOUTH).isConnected() ? 1 : 0);
        if (xConnections > zConnections) {
            return Direction.Axis.X;
        }
        if (zConnections > xConnections) {
            return Direction.Axis.Z;
        }
        return fallbackDirection.getAxis() == Direction.Axis.Z ? Direction.Axis.Z : Direction.Axis.X;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected boolean isSignalSource(BlockState state) {
        return true;
    }

    @Override
    protected int getSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        if (direction.getAxis() == channelAxis(state, false)) {
            return state.getValue(REDSTONE_POWER);
        }
        if (direction.getAxis() == channelAxis(state, true)) {
            return state.getValue(CHARGED_POWER);
        }
        return 0;
    }

    @Override
    protected int getDirectSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return this.getSignal(state, level, pos, direction);
    }

    @Override
    protected boolean shouldRedstoneWireConnectTo(BlockState state, BlockGetter level, BlockPos pos,
                                                   @Nullable Direction direction) {
        if (direction == null || direction.getAxis() == Direction.Axis.Y) {
            return false;
        }

        BlockState wireState = level.getBlockState(pos.relative(direction.getOpposite()));
        return canConnectTo(state, wireState, direction);
    }

    public static boolean canConnectTo(BlockState state, BlockState neighborState, Direction direction) {
        if (neighborState.is(Blocks.REDSTONE_WIRE)) {
            return connectsChannel(state, direction, false);
        }
        if (neighborState.is(ModBlocks.CHARGED_GLOWSTONE_WIRE.get())) {
            return connectsChannel(state, direction, true);
        }
        if (neighborState.is(ModBlocks.LAYERED_DUST_WIRE.get())) {
            return connectsChannel(state, direction, false)
                    && channelAxis(state, false) == channelAxis(neighborState, false)
                    || connectsChannel(state, direction, true)
                    && channelAxis(state, true) == channelAxis(neighborState, true);
        }
        return false;
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockPos supportPos = pos.below();
        BlockState supportState = level.getBlockState(supportPos);
        return supportState.isFaceSturdy(level, supportPos, Direction.UP) || supportState.is(Blocks.HOPPER);
    }

    @Override
    protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos,
                                     Direction directionToNeighbour, BlockPos neighbourPos, BlockState neighbourState,
                                     RandomSource random) {
        return directionToNeighbour == Direction.DOWN && !this.canSurvive(state, level, pos)
                ? Blocks.AIR.defaultBlockState() : state;
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        if (!oldState.is(state.getBlock()) && !level.isClientSide()) {
            this.refreshNeighborWireShapes(level, pos, state);
            this.updatePower(level, pos, state);
        }
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block block,
                                   @Nullable Orientation orientation, boolean movedByPiston) {
        if (level.isClientSide()) {
            return;
        }
        if (!this.canSurvive(state, level, pos)) {
            dropResources(state, level, pos);
            level.removeBlock(pos, false);
            return;
        }
        this.refreshNeighborWireShapes(level, pos, state);
        this.updatePower(level, pos, state);
    }

    private void refreshNeighborWireShapes(Level level, BlockPos pos, BlockState state) {
        for (Direction direction : Direction.Plane.HORIZONTAL) {
            BlockPos neighborPos = pos.relative(direction);
            BlockState neighborState = level.getBlockState(neighborPos);
            if (neighborState.getBlock() instanceof RedstoneWireBlock
                    && canConnectTo(state, neighborState, direction)) {
                level.neighborShapeChanged(direction.getOpposite(), neighborPos, pos, state, Block.UPDATE_ALL, 512);
            }
        }
    }

    @Override
    protected void affectNeighborsAfterRemoval(BlockState state, ServerLevel level, BlockPos pos,
                                                boolean movedByPiston) {
        if (!movedByPiston) {
            this.updateNeighbors(level, pos);
        }
    }

    private void updatePower(Level level, BlockPos pos, BlockState state) {
        int redstonePower = this.calculatePower(level, pos, state, false);
        int chargedPower = this.calculatePower(level, pos, state, true);
        if (state.getValue(REDSTONE_POWER) == redstonePower && state.getValue(CHARGED_POWER) == chargedPower) {
            return;
        }

        level.setBlock(pos, state.setValue(REDSTONE_POWER, redstonePower).setValue(CHARGED_POWER, chargedPower),
                Block.UPDATE_CLIENTS);
        this.updateNeighbors(level, pos);
    }

    private void updateNeighbors(Level level, BlockPos pos) {
        for (Direction direction : Direction.values()) {
            level.updateNeighborsAt(pos.relative(direction), this);
        }
        level.updateNeighborsAt(pos, this);
    }

    private int calculatePower(Level level, BlockPos pos, BlockState state, boolean charged) {
        Direction.Axis axis = channelAxis(state, charged);
        int wireSignal = 0;
        for (Direction direction : Direction.Plane.HORIZONTAL) {
            BlockPos neighborPos = pos.relative(direction);
            BlockState neighborState = level.getBlockState(neighborPos);
            if (neighborState.is(ModBlocks.LAYERED_DUST_WIRE.get())) {
                if (direction.getAxis() == axis && channelAxis(neighborState, charged) == axis) {
                    wireSignal = Math.max(wireSignal, channelPower(neighborState, charged));
                }
            } else if (neighborState.getBlock() instanceof RedstoneWireBlock) {
                boolean matchingWire = charged
                        ? neighborState.is(ModBlocks.CHARGED_GLOWSTONE_WIRE.get())
                        : neighborState.is(Blocks.REDSTONE_WIRE);
                if (direction.getAxis() == axis && matchingWire) {
                    wireSignal = Math.max(wireSignal, neighborState.getValue(RedstoneWireBlock.POWER));
                }
            }
        }

        int blockSignal = 0;
        for (Direction direction : Direction.values()) {
            BlockPos sourcePos = pos.relative(direction);
            BlockState sourceState = level.getBlockState(sourcePos);
            if (sourceState.getBlock() instanceof RedstoneWireBlock
                    || sourceState.is(ModBlocks.LAYERED_DUST_WIRE.get())
                    || !isChannelSignalSource(sourceState, direction.getAxis(), charged, state)) {
                continue;
            }
            blockSignal = Math.max(blockSignal, getChannelSignal(level, sourcePos, direction, sourceState, charged, state));
        }

        return Math.max(blockSignal, Math.max(0, wireSignal - 1));
    }

    private static int getChannelSignal(Level level, BlockPos sourcePos, Direction direction, BlockState sourceState,
                                        boolean charged, BlockState targetState) {
        int signal = sourceState.getSignal(level, sourcePos, direction);
        if (sourceState.shouldCheckWeakPower(level, sourcePos, direction)) {
            for (Direction sourceDirection : Direction.values()) {
                BlockPos directSourcePos = sourcePos.relative(sourceDirection);
                BlockState directSourceState = level.getBlockState(directSourcePos);
                if (isChannelSignalSource(directSourceState, sourceDirection.getAxis(), charged, targetState)) {
                    signal = Math.max(signal, level.getDirectSignal(directSourcePos, sourceDirection));
                }
            }
        }
        return signal;
    }

    private static boolean isChannelSignalSource(BlockState sourceState, Direction.Axis sourceAxis, boolean charged,
                                                  BlockState targetState) {
        if (sourceState.is(ModBlocks.LAYERED_DUST_WIRE.get())) {
            return sourceAxis == channelAxis(sourceState, charged);
        }
        if (sourceState.getBlock() instanceof RedstoneWireBlock) {
            return charged
                    ? sourceState.is(ModBlocks.CHARGED_GLOWSTONE_WIRE.get())
                    : sourceState.is(Blocks.REDSTONE_WIRE);
        }
        if (ChargedGlowstoneSignals.isChargedComponent(sourceState)) {
            return charged && (sourceAxis == Direction.Axis.Y || sourceAxis == channelAxis(targetState, true));
        }
        if (ChargedGlowstoneSignals.isVanillaRedstoneComponent(sourceState)) {
            return !charged && (sourceAxis == Direction.Axis.Y || sourceAxis == channelAxis(targetState, false));
        }
        return true;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(REDSTONE_AXIS, REDSTONE_POWER, CHARGED_POWER);
    }
}