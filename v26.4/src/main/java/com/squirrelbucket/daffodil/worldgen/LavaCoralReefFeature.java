package com.squirrelbucket.daffodil.worldgen;

import com.squirrelbucket.daffodil.core.ModBlocks;
import com.squirrelbucket.daffodil.core.customBlocks.FireLilyFlowerBlock;
import com.squirrelbucket.daffodil.core.customBlocks.LavaCoralBlock;
import com.squirrelbucket.daffodil.core.customBlocks.LavaCoralFluidLogging;
import com.squirrelbucket.daffodil.core.customBlocks.LavaLivingCoral;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.CoralClawFeature;
import net.minecraft.world.level.levelgen.feature.CoralTreeFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.SimpleBlockFeature;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.placement.BlockPredicateFilter;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.material.Fluids;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public record LavaCoralReefFeature() implements Feature {
    private static final int CLUSTER_SIZE = 3;
    private static final int CLUSTER_SPACING = 3;
    private static final int DECORATION_RADIUS = 7;
    private static final int DECORATION_HEIGHT = 10;
    private static final int FIRE_LILY_MIN_RADIUS = 5;
    private static final int FIRE_LILY_MAX_RADIUS = 8;
    private static final Direction[] HORIZONTAL_DIRECTIONS = {
            Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST
    };
    public static final MapCodec<LavaCoralReefFeature> CODEC = MapCodec.unit(LavaCoralReefFeature::new);

    @Override
    public MapCodec<LavaCoralReefFeature> codec() {
        return CODEC;
    }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos origin) {
        return placeAt(level, chunkGenerator, origin.getX(), origin.getZ(), level.getMinY(),
                level.getMaxY() - 1, random);
    }

    public boolean placeAt(WorldGenLevel level, ChunkGenerator chunkGenerator, int x, int z,
                           int minY, int maxY, RandomSource random) {
        return placeAt(level, chunkGenerator, x, z, minY, maxY, random, null);
    }

    public boolean placeAt(WorldGenLevel level, ChunkGenerator chunkGenerator, int x, int z,
                           int minY, int maxY, RandomSource random, @Nullable Shape forcedShape) {
        Optional<LavaPoolDetector.PoolSite> detected = LavaPoolDetector.findPool(level, x, z, minY, maxY);
        if (detected.isEmpty()) {
            return false;
        }

        CoralFamily family = family(random.nextInt(4));
        List<BlockPos> origins = clusterOrigins(level, detected.get(), x, z, minY, maxY, random);
        PlacedFeature coralBlock = new PlacedFeature(
                Holder.direct(new SimpleBlockFeature(BlockStateProvider.of(family.block()))),
                List.of(BlockPredicateFilter.forPredicate(BlockPredicate.allOf(
                        BlockPredicate.matchesFluids(Fluids.LAVA),
                        BlockPredicate.matchesFluids(Direction.UP, Fluids.LAVA)))));
        Holder<PlacedFeature> coralBlockHolder = Holder.direct(coralBlock);
        Feature coralTree = new CoralTreeFeature(coralBlockHolder);
        Feature coralClaw = new CoralClawFeature(coralBlockHolder);

        boolean placedAny = false;
        for (BlockPos origin : origins) {
            Shape shape = forcedShape == null
                    ? (random.nextBoolean() ? Shape.TREE : Shape.CLAW)
                    : forcedShape;
            Feature shapeFeature = shape == Shape.TREE ? coralTree : coralClaw;
            if (shapeFeature.place(level, chunkGenerator, random, origin)) {
                placedAny = true;
            }
        }

        if (placedAny) {
            addCoralGrowth(level, detected.get().floor().above(), random);
            addFireLily(level, detected.get(), random);
        }
        return placedAny;
    }

    private static List<BlockPos> clusterOrigins(WorldGenLevel level, LavaPoolDetector.PoolSite center,
                                                  int x, int z, int minY, int maxY, RandomSource random) {
        List<BlockPos> origins = new ArrayList<>(CLUSTER_SIZE);
        origins.add(center.floor().above());

        for (Direction direction : Direction.Plane.HORIZONTAL.shuffledCopy(random)) {
            if (origins.size() == CLUSTER_SIZE) {
                break;
            }

            int candidateX = x + direction.getStepX() * CLUSTER_SPACING;
            int candidateZ = z + direction.getStepZ() * CLUSTER_SPACING;
            Optional<LavaPoolDetector.PoolSite> candidate = LavaPoolDetector.findPool(
                    level, candidateX, candidateZ, minY, maxY);
            if (candidate.isPresent()
                    && Math.abs(candidate.get().floor().getY() - center.floor().getY()) <= 2) {
                origins.add(candidate.get().floor().above());
            }
        }

        return origins;
    }

    private static void addCoralGrowth(WorldGenLevel level, BlockPos origin, RandomSource random) {
        List<WallFanCandidate> wallFanCandidates = new ArrayList<>();
        BlockPos.MutableBlockPos pos = origin.mutable();
        for (int x = -DECORATION_RADIUS; x <= DECORATION_RADIUS; x++) {
            for (int y = 0; y <= DECORATION_HEIGHT; y++) {
                for (int z = -DECORATION_RADIUS; z <= DECORATION_RADIUS; z++) {
                    pos.set(origin.getX() + x, origin.getY() + y, origin.getZ() + z);
                    if (!(level.getBlockState(pos).getBlock() instanceof LavaCoralBlock)) {
                        continue;
                    }

                    BlockPos cap = pos.above();
                    CoralFamily growthFamily = family(random.nextInt(4));
                    if (random.nextFloat() < 0.3F && placeLavaLogged(level, cap, growthFamily.plant())) {
                        continue;
                    }
                    if (random.nextFloat() < 0.4F) {
                        placeLavaLogged(level, cap, growthFamily.fan());
                    }

                    for (Direction direction : HORIZONTAL_DIRECTIONS) {
                        BlockPos side = pos.relative(direction);
                        CoralFamily sideFamily = family(random.nextInt(4));
                        BlockState wallFan = sideFamily.wallFan().defaultBlockState()
                                .setValue(BlockStateProperties.HORIZONTAL_FACING, direction);
                        if (random.nextFloat() < 0.35F && canPlaceLavaLogged(level, side, wallFan)) {
                            wallFanCandidates.add(new WallFanCandidate(side, wallFan));
                        }
                    }
                }
            }
        }

        int sideFanCount = Math.min(wallFanCandidates.size(), 1 + random.nextInt(3));
        for (int index = 0; index < sideFanCount; index++) {
            WallFanCandidate candidate = wallFanCandidates.remove(random.nextInt(wallFanCandidates.size()));
            placeLavaLogged(level, candidate.pos(), candidate.state());
        }
    }

    private static boolean placeLavaLogged(WorldGenLevel level, BlockPos pos, Block coral) {
        return placeLavaLogged(level, pos, coral.defaultBlockState());
    }

    private static boolean placeLavaLogged(WorldGenLevel level, BlockPos pos, BlockState state) {
        BlockState lavaLoggedState = LavaCoralFluidLogging.lavaLoggedState(state);
        if (canPlaceLavaLogged(level, pos, state)) {
            return level.setBlock(pos, lavaLoggedState, 2);
        }
        return false;
    }

    private static boolean canPlaceLavaLogged(WorldGenLevel level, BlockPos pos, BlockState state) {
        return isBelowLavaSurface(level, pos)
                && !(level.getBlockState(pos).getBlock() instanceof LavaLivingCoral)
                && LavaCoralFluidLogging.lavaLoggedState(state).canSurvive(level, pos);
    }

    private static boolean isBelowLavaSurface(WorldGenLevel level, BlockPos pos) {
        return isLava(level, pos) && isLava(level, pos.above());
    }

    private static boolean isLava(WorldGenLevel level, BlockPos pos) {
        return level.getFluidState(pos).is(FluidTags.LAVA);
    }

    private static void addFireLily(WorldGenLevel level, LavaPoolDetector.PoolSite pool, RandomSource random) {
        int surfaceY = pool.floor().getY() + pool.depth();
        List<BlockPos> candidates = new ArrayList<>();
        BlockState coralLily = ModBlocks.CORAL_FIRE_LILY_BLOCK.get().defaultBlockState();
        BlockState orangeLily = ModBlocks.ORANGE_FIRE_LILY_BLOCK.get().defaultBlockState();

        for (int x = -FIRE_LILY_MAX_RADIUS; x <= FIRE_LILY_MAX_RADIUS; x++) {
            for (int z = -FIRE_LILY_MAX_RADIUS; z <= FIRE_LILY_MAX_RADIUS; z++) {
                int distanceSquared = x * x + z * z;
                if (distanceSquared < FIRE_LILY_MIN_RADIUS * FIRE_LILY_MIN_RADIUS
                        || distanceSquared > FIRE_LILY_MAX_RADIUS * FIRE_LILY_MAX_RADIUS) {
                    continue;
                }

                for (int yOffset = -1; yOffset <= 1; yOffset++) {
                    BlockPos candidate = new BlockPos(pool.floor().getX() + x, surfaceY + yOffset,
                            pool.floor().getZ() + z);
                    if (!level.getBlockState(candidate).isAir() || !level.getFluidState(candidate).isEmpty()
                            || !FireLilyFlowerBlock.isNaturalGenerationSupport(level.getBlockState(candidate.below()))) {
                        continue;
                    }

                    if (coralLily.canSurvive(level, candidate) || orangeLily.canSurvive(level, candidate)) {
                        candidates.add(candidate);
                    }
                }
            }
        }

        if (!candidates.isEmpty()) {
            BlockPos position = candidates.get(random.nextInt(candidates.size()));
            BlockState lily = random.nextBoolean()
                    ? ModBlocks.CORAL_FIRE_LILY_BLOCK.get().defaultBlockState()
                    : ModBlocks.ORANGE_FIRE_LILY_BLOCK.get().defaultBlockState();
            if (lily.canSurvive(level, position)) {
                level.setBlock(position, lily, 2);
            }
        }
    }

    private static CoralFamily family(int index) {
        return switch (index) {
            case 0 -> new CoralFamily(ModBlocks.CARNATION_CORAL_BLOCK.get(), ModBlocks.CARNATION_CORAL.get(),
                    ModBlocks.CARNATION_CORAL_FAN.get(), ModBlocks.CARNATION_CORAL_WALL_FAN.get());
            case 1 -> new CoralFamily(ModBlocks.MONTIPORA_CORAL_BLOCK.get(), ModBlocks.MONTIPORA_CORAL.get(),
                    ModBlocks.MONTIPORA_CORAL_FAN.get(), ModBlocks.MONTIPORA_CORAL_WALL_FAN.get());
            case 2 -> new CoralFamily(ModBlocks.SEA_WHIP_CORAL_BLOCK.get(), ModBlocks.SEA_WHIP_CORAL.get(),
                    ModBlocks.SEA_WHIP_CORAL_FAN.get(), ModBlocks.SEA_WHIP_CORAL_WALL_FAN.get());
            default -> new CoralFamily(ModBlocks.SUN_CORAL_BLOCK.get(), ModBlocks.SUN_CORAL.get(),
                    ModBlocks.SUN_CORAL_FAN.get(), ModBlocks.SUN_CORAL_WALL_FAN.get());
        };
    }

    public enum Shape {
        TREE,
        CLAW
    }

    private record CoralFamily(Block block, Block plant, Block fan, Block wallFan) {
        private CoralFamily {
            if (!(block instanceof LavaLivingCoral) || !(plant instanceof LavaLivingCoral)
                    || !(fan instanceof LavaLivingCoral) || !(wallFan instanceof LavaLivingCoral)) {
                throw new IllegalStateException("Lava reef features require lava-living coral blocks");
            }
        }
    }

    private record WallFanCandidate(BlockPos pos, BlockState state) {}
}