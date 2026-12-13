package com.squirrelbucket.daffodil.core.customBlocks;

import com.squirrelbucket.daffodil.core.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public final class ChargedGlowstoneSignals {
    private ChargedGlowstoneSignals() {}

    public static boolean shouldSuppress(BlockState source, BlockState receiver) {
        return isChargedComponent(receiver) && isVanillaRedstoneComponent(source)
                || isVanillaRedstoneComponent(receiver) && isChargedComponent(source);
    }

    public static boolean shouldSuppress(BlockState source, BlockState receiver, Direction direction) {
        if (source.is(ModBlocks.LAYERED_DUST_WIRE.get())) {
            if (isVanillaRedstoneComponent(receiver)) {
                return direction.getAxis() != LayeredDustWireBlock.channelAxis(source, false);
            }
            if (isChargedComponent(receiver)) {
                return direction.getAxis() != LayeredDustWireBlock.channelAxis(source, true);
            }
        }

        if (receiver.is(ModBlocks.LAYERED_DUST_WIRE.get())) {
            if (isVanillaRedstoneComponent(source)) {
                return direction.getAxis() != LayeredDustWireBlock.channelAxis(receiver, false);
            }
            if (isChargedComponent(source)) {
                return direction.getAxis() != LayeredDustWireBlock.channelAxis(receiver, true);
            }
        }

        return shouldSuppress(source, receiver);
    }

    public static boolean isChargedComponent(BlockState state) {
        return state.is(ModBlocks.CHARGED_GLOWSTONE_BLOCK.get())
                || state.is(ModBlocks.CHARGED_GLOWSTONE_WIRE.get())
                || state.is(ModBlocks.CHARGED_GLOWSTONE_REPEATER.get())
                || state.is(ModBlocks.CHARGED_GLOWSTONE_COMPARATOR.get())
                || state.is(ModBlocks.CHARGED_GLOWSTONE_LAMP.get())
                || state.is(ModBlocks.CHARGED_GLOWSTONE_TORCH.get())
                || state.is(ModBlocks.CHARGED_GLOWSTONE_WALL_TORCH.get());
    }

    public static boolean isChargedSignalSource(BlockState state) {
        return state.is(ModBlocks.CHARGED_GLOWSTONE_BLOCK.get())
                || state.is(ModBlocks.CHARGED_GLOWSTONE_WIRE.get())
                || state.is(ModBlocks.CHARGED_GLOWSTONE_REPEATER.get())
                || state.is(ModBlocks.CHARGED_GLOWSTONE_COMPARATOR.get())
                || state.is(ModBlocks.CHARGED_GLOWSTONE_TORCH.get())
                || state.is(ModBlocks.CHARGED_GLOWSTONE_WALL_TORCH.get())
                || state.is(ModBlocks.LAYERED_DUST_WIRE.get());
    }

    public static boolean hasChargedNeighborSignal(Level level, BlockPos pos) {
        for (Direction direction : Direction.values()) {
            BlockPos neighborPos = pos.relative(direction);
            BlockState neighborState = level.getBlockState(neighborPos);
            if (isChargedSignalSource(neighborState) && level.getSignal(neighborPos, direction) > 0) {
                return true;
            }
        }

        return false;
    }

    public static boolean isVanillaRedstoneComponent(BlockState state) {
        return state.is(Blocks.REDSTONE_BLOCK)
                || state.is(Blocks.REDSTONE_WIRE)
                || state.is(Blocks.REPEATER)
                || state.is(Blocks.COMPARATOR)
                || state.is(Blocks.REDSTONE_LAMP)
                || state.is(Blocks.REDSTONE_TORCH)
                || state.is(Blocks.REDSTONE_WALL_TORCH);
    }
}