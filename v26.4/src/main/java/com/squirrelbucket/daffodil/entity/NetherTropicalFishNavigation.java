package com.squirrelbucket.daffodil.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.navigation.WaterBoundPathNavigation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.PathFinder;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.pathfinder.PathfindingContext;
import net.minecraft.world.level.pathfinder.SwimNodeEvaluator;

public class NetherTropicalFishNavigation extends WaterBoundPathNavigation {
    public NetherTropicalFishNavigation(Mob mob, Level level) {
        super(mob, level);
    }

    @Override
    protected boolean canUpdatePath() {
        return super.canUpdatePath()
                || this.mob instanceof NetherTropicalFishEntity fish && fish.isInLava();
    }

    @Override
    protected PathFinder createPathFinder(int maxVisitedNodes) {
        this.nodeEvaluator = new LavaSwimNodeEvaluator();
        this.nodeEvaluator.setCanPassDoors(false);
        return new PathFinder(this.nodeEvaluator, maxVisitedNodes);
    }

    private static final class LavaSwimNodeEvaluator extends SwimNodeEvaluator {
        private LavaSwimNodeEvaluator() {
            super(false);
        }

        @Override
        public PathType getPathTypeOfMob(PathfindingContext context, int x, int y, int z, Mob mob) {
            BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
            for (int blockX = x; blockX < x + this.entityWidth; blockX++) {
                for (int blockY = y; blockY < y + this.entityHeight; blockY++) {
                    for (int blockZ = z; blockZ < z + this.entityDepth; blockZ++) {
                        BlockState state = context.getBlockState(pos.set(blockX, blockY, blockZ));
                        if (!state.getFluidState().is(FluidTags.LAVA)
                                && !state.getFluidState().is(FluidTags.WATER)) {
                            return PathType.BLOCKED;
                        }
                    }
                }
            }

            return PathType.WATER;
        }
    }
}