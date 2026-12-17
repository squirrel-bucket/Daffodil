package com.squirrelbucket.daffodil.worldgen;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.BlockGetter;

import java.util.Optional;

public final class LavaPoolDetector {
    private static final int MIN_DEPTH = 5;
    private static final int MIN_NEIGHBORS = 2;
    private static final int MAX_FLOOR_DIFFERENCE = 2;

    private LavaPoolDetector() {}

    public record PoolSite(BlockPos floor, int depth) {
        public PoolSite {
            floor = floor.immutable();
        }
    }
    private record Column(BlockPos floor, int depth) {}

    public static Optional<PoolSite> findPool(
            BlockGetter level, int x, int z, int minY, int maxY) {
        if (minY > maxY) {
            return Optional.empty();
        }

        Optional<Column> center = findDeepColumn(level, x, z, minY, maxY);
        if (center.isEmpty()) {
            return Optional.empty();
        }

        int matchingNeighbors = 0;
        for (Direction direction : Direction.Plane.HORIZONTAL) {
            Optional<Column> neighbor = findDeepColumn(
                    level, x + direction.getStepX(), z + direction.getStepZ(), minY, maxY);
            if (neighbor.isPresent()
                    && Math.abs(neighbor.get().floor().getY() - center.get().floor().getY())
                    <= MAX_FLOOR_DIFFERENCE) {
                matchingNeighbors++;
            }
        }

        if (matchingNeighbors < MIN_NEIGHBORS) {
            return Optional.empty();
        }

        return Optional.of(new PoolSite(center.get().floor(), center.get().depth()));
    }

    private static Optional<Column> findDeepColumn(
            BlockGetter level, int x, int z, int minY, int maxY) {
        for (int y = maxY; y >= minY; y--) {
            BlockPos top = new BlockPos(x, y, z);
            if (!isLava(level, top) || isLava(level, top.above())) {
                continue;
            }

            int floorY = y;
            while (floorY >= minY && isLava(level, new BlockPos(x, floorY, z))) {
                floorY--;
            }
            if (floorY < minY) {
                return Optional.empty(); // The search range ended inside the lava column.
            }

            int depth = y - floorY;
            if (depth < MIN_DEPTH) {
                continue;
            }

            BlockPos floor = new BlockPos(x, floorY, z);
            if (level.getBlockState(floor).isFaceSturdy(level, floor, Direction.UP)) {
                return Optional.of(new Column(floor, depth));
            }
        }
        return Optional.empty();
    }

    private static boolean isLava(BlockGetter level, BlockPos pos) {
        return level.getFluidState(pos).is(FluidTags.LAVA);
    }
}