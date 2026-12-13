package com.squirrelbucket.daffodil.core;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

public final class ChargedGlowstoneWorldgen {
    private ChargedGlowstoneWorldgen() {}

    public static List<BlockPos> findGlowstoneCluster(LevelAccessor level, BlockPos origin) {
        if (!level.getBlockState(origin).is(Blocks.GLOWSTONE)) {
            return List.of();
        }

        List<BlockPos> cluster = new ArrayList<>();
        Queue<BlockPos> pending = new ArrayDeque<>();
        Set<BlockPos> visited = new HashSet<>();
        BlockPos start = origin.immutable();
        visited.add(start);
        pending.add(start);

        while (!pending.isEmpty()) {
            BlockPos pos = pending.remove();
            cluster.add(pos);
            for (Direction direction : Direction.values()) {
                BlockPos neighbor = pos.relative(direction);
                if (isInsideFeatureBounds(neighbor, origin)
                        && level.getBlockState(neighbor).is(Blocks.GLOWSTONE)
                        && visited.add(neighbor)) {
                    pending.add(neighbor);
                }
            }
        }

        return cluster;
    }

    private static boolean isInsideFeatureBounds(BlockPos pos, BlockPos origin) {
        return pos.getX() >= origin.getX() - 7 && pos.getX() <= origin.getX() + 7
                && pos.getY() >= origin.getY() - 11 && pos.getY() <= origin.getY()
                && pos.getZ() >= origin.getZ() - 7 && pos.getZ() <= origin.getZ() + 7;
    }

    public static int replaceCentralGlowstone(LevelAccessor level, List<BlockPos> cluster, int count,
                                              RandomSource random) {
        List<BlockPos> candidates = cluster.stream()
                .filter(pos -> level.getBlockState(pos).is(Blocks.GLOWSTONE))
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
        int replacements = Math.min(Math.max(count, 0), 6);
        if (candidates.isEmpty() || replacements == 0) {
            return 0;
        }

        double centerX = candidates.stream().mapToInt(BlockPos::getX).average().orElse(0.0);
        double centerY = candidates.stream().mapToInt(BlockPos::getY).average().orElse(0.0);
        double centerZ = candidates.stream().mapToInt(BlockPos::getZ).average().orElse(0.0);
        for (int i = candidates.size() - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            BlockPos candidate = candidates.get(i);
            candidates.set(i, candidates.get(j));
            candidates.set(j, candidate);
        }
        candidates.sort(Comparator.comparingDouble(pos -> distanceSquared(pos, centerX, centerY, centerZ)));

        int replaced = 0;
        for (int i = 0; i < replacements && i < candidates.size(); i++) {
            if (level.setBlock(candidates.get(i), ModBlocks.CHARGED_GLOWSTONE.get().defaultBlockState(), 2)) {
                replaced++;
            }
        }
        return replaced;
    }

    private static double distanceSquared(BlockPos pos, double x, double y, double z) {
        double dx = pos.getX() - x;
        double dy = pos.getY() - y;
        double dz = pos.getZ() - z;
        return dx * dx + dy * dy + dz * dz;
    }
}