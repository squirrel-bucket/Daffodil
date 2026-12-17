package com.squirrelbucket.daffodil.gametest;

import com.squirrelbucket.daffodil.core.ModBlocks;
import com.squirrelbucket.daffodil.core.ModItems;
import com.squirrelbucket.daffodil.core.customBlocks.LavaCoralBlock;
import com.squirrelbucket.daffodil.core.customBlocks.LavaCoralFluidLogging;
import com.squirrelbucket.daffodil.core.customBlocks.LavaCoralFanBlock;
import com.squirrelbucket.daffodil.core.customBlocks.LavaCoralPlantBlock;
import com.squirrelbucket.daffodil.core.customBlocks.LavaCoralWallFanBlock;
import com.squirrelbucket.daffodil.core.customBlocks.FireLilyFlowerBlock;
import com.squirrelbucket.daffodil.core.customBlocks.LavaCoralSupport;
import com.squirrelbucket.daffodil.core.customBlocks.LavaLivingCoral;
import com.squirrelbucket.daffodil.worldgen.LavaPoolDetector;
import com.squirrelbucket.daffodil.worldgen.LavaCoralReefFeature;
import com.squirrelbucket.daffodil.worldgen.ModFeatures;
import net.minecraft.gametest.framework.BuiltinTestFunctions;
import net.minecraft.gametest.framework.FunctionGameTestInstance;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.StandingAndWallBlockItem;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BaseCoralFanBlock;
import net.minecraft.world.level.block.BaseCoralPlantBlock;
import net.minecraft.world.level.block.BaseCoralWallFanBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.RarityFilter;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

public final class CoralRegistrationRegressionTest {
    private CoralRegistrationRegressionTest() {}

    public static void register(RegisterGameTestsEvent event) {
        Holder<TestEnvironmentDefinition<?>> environment = event.registerEnvironment(
                Identifier.fromNamespaceAndPath("daffodil", "coral_registration_regression"));
        TestData<Holder<TestEnvironmentDefinition<?>>> testData = new TestData<>(
                environment, Identifier.withDefaultNamespace("empty"), 1, 0, true);
        TestData<Holder<TestEnvironmentDefinition<?>>> fireLilyDecayTestData = new TestData<>(
                environment, Identifier.withDefaultNamespace("empty"), 120, 0, true);
        event.registerTest(Identifier.fromNamespaceAndPath("daffodil", "coral_registrations"),
                data -> new FunctionGameTestInstance(BuiltinTestFunctions.ALWAYS_PASS, data) {
                    @Override
                    public void run(GameTestHelper helper) {
                        assertFamily(helper,
                                ModBlocks.CARNATION_CORAL_BLOCK.get(), ModItems.CARNATION_CORAL_BLOCK.get(),
                                ModBlocks.DEAD_CARNATION_CORAL_BLOCK.get(), ModItems.DEAD_CARNATION_CORAL_BLOCK.get(),
                                ModBlocks.CARNATION_CORAL.get(), ModItems.CARNATION_CORAL.get(),
                                ModBlocks.DEAD_CARNATION_CORAL.get(), ModItems.DEAD_CARNATION_CORAL.get(),
                                ModBlocks.CARNATION_CORAL_FAN.get(), ModItems.CARNATION_CORAL_FAN.get(),
                                ModBlocks.DEAD_CARNATION_CORAL_FAN.get(), ModItems.DEAD_CARNATION_CORAL_FAN.get(),
                                ModBlocks.CARNATION_CORAL_WALL_FAN.get(), ModBlocks.DEAD_CARNATION_CORAL_WALL_FAN.get());
                        assertFamily(helper,
                                ModBlocks.MONTIPORA_CORAL_BLOCK.get(), ModItems.MONTIPORA_CORAL_BLOCK.get(),
                                ModBlocks.DEAD_MONTIPORA_CORAL_BLOCK.get(), ModItems.DEAD_MONTIPORA_CORAL_BLOCK.get(),
                                ModBlocks.MONTIPORA_CORAL.get(), ModItems.MONTIPORA_CORAL.get(),
                                ModBlocks.DEAD_MONTIPORA_CORAL.get(), ModItems.DEAD_MONTIPORA_CORAL.get(),
                                ModBlocks.MONTIPORA_CORAL_FAN.get(), ModItems.MONTIPORA_CORAL_FAN.get(),
                                ModBlocks.DEAD_MONTIPORA_CORAL_FAN.get(), ModItems.DEAD_MONTIPORA_CORAL_FAN.get(),
                                ModBlocks.MONTIPORA_CORAL_WALL_FAN.get(), ModBlocks.DEAD_MONTIPORA_CORAL_WALL_FAN.get());
                        assertFamily(helper,
                                ModBlocks.SEA_WHIP_CORAL_BLOCK.get(), ModItems.SEA_WHIP_CORAL_BLOCK.get(),
                                ModBlocks.DEAD_SEA_WHIP_CORAL_BLOCK.get(), ModItems.DEAD_SEA_WHIP_CORAL_BLOCK.get(),
                                ModBlocks.SEA_WHIP_CORAL.get(), ModItems.SEA_WHIP_CORAL.get(),
                                ModBlocks.DEAD_SEA_WHIP_CORAL.get(), ModItems.DEAD_SEA_WHIP_CORAL.get(),
                                ModBlocks.SEA_WHIP_CORAL_FAN.get(), ModItems.SEA_WHIP_CORAL_FAN.get(),
                                ModBlocks.DEAD_SEA_WHIP_CORAL_FAN.get(), ModItems.DEAD_SEA_WHIP_CORAL_FAN.get(),
                                ModBlocks.SEA_WHIP_CORAL_WALL_FAN.get(), ModBlocks.DEAD_SEA_WHIP_CORAL_WALL_FAN.get());
                        assertFamily(helper,
                                ModBlocks.SUN_CORAL_BLOCK.get(), ModItems.SUN_CORAL_BLOCK.get(),
                                ModBlocks.DEAD_SUN_CORAL_BLOCK.get(), ModItems.DEAD_SUN_CORAL_BLOCK.get(),
                                ModBlocks.SUN_CORAL.get(), ModItems.SUN_CORAL.get(),
                                ModBlocks.DEAD_SUN_CORAL.get(), ModItems.DEAD_SUN_CORAL.get(),
                                ModBlocks.SUN_CORAL_FAN.get(), ModItems.SUN_CORAL_FAN.get(),
                                ModBlocks.DEAD_SUN_CORAL_FAN.get(), ModItems.DEAD_SUN_CORAL_FAN.get(),
                                ModBlocks.SUN_CORAL_WALL_FAN.get(), ModBlocks.DEAD_SUN_CORAL_WALL_FAN.get());
                        assertLavaSupport(helper);
                        assertLavaPoolDetection(helper);
                        assertNetherFeatureScheduling(helper);
                        assertNoOverworldCoralGeneration(helper);
                        assertCoralFireproof(helper);
                        assertFireLilyLavaLogging(helper);
                        assertCrossFamilyCoralSupport(helper);
                        helper.succeed();
                    }
                }, testData);
        event.registerTest(Identifier.fromNamespaceAndPath("daffodil", "fire_lily_soul_support_decay"),
                data -> new FunctionGameTestInstance(BuiltinTestFunctions.ALWAYS_PASS, data) {
                    @Override
                    public void run(GameTestHelper helper) {
                        assertFireLilySoulSupportDecay(helper);
                        helper.succeed();
                    }
                }, fireLilyDecayTestData);
    }

    private static void assertFamily(GameTestHelper helper,
                                     Block coralBlock, Item coralBlockItem,
                                     Block deadCoralBlock, Item deadCoralBlockItem,
                                     Block coral, Item coralItem,
                                     Block deadCoral, Item deadCoralItem,
                                     Block coralFan, Item coralFanItem,
                                     Block deadCoralFan, Item deadCoralFanItem,
                                     Block coralWallFan, Block deadCoralWallFan) {
        helper.assertTrue(coralBlock instanceof LavaCoralBlock && isBlockItem(coralBlockItem, coralBlock),
                "live coral blocks should use lava-based coral behavior and their matching item");
        helper.assertTrue(isBlockItem(deadCoralBlockItem, deadCoralBlock),
                "dead coral blocks should have their matching item");
        helper.assertTrue(coral instanceof LavaCoralPlantBlock && isBlockItem(coralItem, coral),
                "live coral plants should use lava-based coral behavior and their matching item");
        assertLavaLoggable(helper, coral);
        helper.assertTrue(deadCoral instanceof BaseCoralPlantBlock && isBlockItem(deadCoralItem, deadCoral),
                "dead coral plants should use vanilla coral behavior and their matching item");
        helper.assertTrue(coralFan instanceof LavaCoralFanBlock && coralFanItem instanceof StandingAndWallBlockItem
                        && isBlockItem(coralFanItem, coralFan),
                "coral fan items should place matching lava-based floor and wall fans");
        assertLavaLoggable(helper, coralFan);
        helper.assertTrue(deadCoralFan instanceof BaseCoralFanBlock && deadCoralFanItem instanceof StandingAndWallBlockItem
                        && isBlockItem(deadCoralFanItem, deadCoralFan),
                "dead coral fan items should place matching floor and wall fans");
        helper.assertTrue(coralWallFan instanceof LavaCoralWallFanBlock && deadCoralWallFan instanceof BaseCoralWallFanBlock,
                "wall coral fans should use lava-based behavior and dead wall-fan behavior");
        assertLavaLoggable(helper, coralWallFan);
    }

    private static void assertLavaLoggable(GameTestHelper helper, Block coral) {
        BlockState defaultState = coral.defaultBlockState();
        helper.assertTrue(coral instanceof net.minecraft.world.level.block.SimpleWaterloggedBlock
                        && defaultState.hasProperty(LavaLivingCoral.LAVA_LOGGED)
                        && defaultState.hasProperty(BlockStateProperties.WATERLOGGED),
                "live coral plants and fans should support bucket interaction and expose both fluid states");
        if (!(coral instanceof net.minecraft.world.level.block.SimpleWaterloggedBlock)
                || !defaultState.hasProperty(LavaLivingCoral.LAVA_LOGGED)
                || !defaultState.hasProperty(BlockStateProperties.WATERLOGGED)) {
            return;
        }

        helper.assertTrue(!defaultState.getValue(LavaLivingCoral.LAVA_LOGGED)
                        && !defaultState.getValue(BlockStateProperties.WATERLOGGED),
                "live coral plants and fans should not default to either logged state");

        BlockState lavaLogged = LavaCoralFluidLogging.lavaLoggedState(defaultState);
        helper.assertTrue(LavaCoralFluidLogging.isLavaLogged(lavaLogged)
                        && !lavaLogged.getValue(BlockStateProperties.WATERLOGGED)
                        && lavaLogged.getFluidState().is(FluidTags.LAVA),
                "lava-logged coral should contain lava without also being waterlogged");

        BlockState waterlogged = defaultState.setValue(BlockStateProperties.WATERLOGGED, true);
        helper.assertTrue(!LavaCoralFluidLogging.isLavaLogged(waterlogged)
                        && waterlogged.getFluidState().is(FluidTags.WATER),
                "waterlogging a coral state should not mark it as lava-logged");

        BlockPos pos = new BlockPos(5, 2, 5);
        BlockPos absolutePos = helper.absolutePos(pos);
        helper.setBlock(pos.below(), Blocks.BASALT);
        for (net.minecraft.core.Direction direction : net.minecraft.core.Direction.Plane.HORIZONTAL) {
            helper.setBlock(pos.relative(direction), Blocks.BASALT);
        }
        helper.setBlock(pos, defaultState);

        BlockState placedState = helper.getLevel().getBlockState(absolutePos);
        helper.assertTrue(LavaCoralFluidLogging.canPlaceLiquid(placedState, Fluids.WATER.getSource()),
                "custom live coral plants and fans should accept water");
        helper.assertTrue(LavaCoralFluidLogging.placeLiquid(helper.getLevel(), absolutePos, placedState,
                        Fluids.WATER.getSource()),
                "water should fill custom live coral plants and fans");
        BlockState waterFilled = helper.getLevel().getBlockState(absolutePos);
        helper.assertTrue(waterFilled.getValue(BlockStateProperties.WATERLOGGED)
                        && !LavaCoralFluidLogging.isLavaLogged(waterFilled)
                        && waterFilled.getFluidState().is(FluidTags.WATER),
                "water-filled custom live coral should expose water without a lava state");
        ItemStack waterBucket = LavaCoralFluidLogging.pickupBlock(null, helper.getLevel(), absolutePos, waterFilled);
        helper.assertTrue(waterBucket.is(Items.WATER_BUCKET)
                        && !helper.getLevel().getBlockState(absolutePos).getValue(BlockStateProperties.WATERLOGGED),
                "water should be recoverable from custom live coral plants and fans");

        BlockState drainedState = helper.getLevel().getBlockState(absolutePos);
        helper.assertTrue(LavaCoralFluidLogging.canPlaceLiquid(drainedState, Fluids.LAVA.getSource()),
                "custom live coral plants and fans should continue accepting lava");
        helper.assertTrue(LavaCoralFluidLogging.placeLiquid(helper.getLevel(), absolutePos, drainedState,
                        Fluids.LAVA.getSource()),
                "lava should fill custom live coral plants and fans");
        BlockState lavaFilled = helper.getLevel().getBlockState(absolutePos);
        helper.assertTrue(LavaCoralFluidLogging.isLavaLogged(lavaFilled)
                        && !lavaFilled.getValue(BlockStateProperties.WATERLOGGED)
                        && lavaFilled.getFluidState().is(FluidTags.LAVA),
                "lava-filled custom live coral should expose lava without a water state");
    }

    private static void assertLavaSupport(GameTestHelper helper) {
        BlockPos coralPos = new BlockPos(1, 1, 1);
        BlockPos absoluteCoralPos = helper.absolutePos(coralPos);
        helper.setBlock(coralPos.east(), Blocks.WATER);
        helper.assertTrue(!LavaCoralSupport.hasAdjacentLava(helper.getLevel(), absoluteCoralPos),
                "water alone should not keep custom coral alive");

        helper.setBlock(coralPos.west(), Blocks.LAVA);
        helper.assertTrue(LavaCoralSupport.hasAdjacentLava(helper.getLevel(), absoluteCoralPos),
                "adjacent lava should keep custom coral alive");

        helper.setBlock(coralPos.west(), Blocks.AIR);
        helper.assertTrue(!LavaCoralSupport.hasAdjacentLava(helper.getLevel(), absoluteCoralPos),
                "custom coral should not accept water as a substitute for lava");
    }

    private static void assertFireLilyLavaLogging(GameTestHelper helper) {
        Block[] lilies = {
                ModBlocks.CORAL_FIRE_LILY_BLOCK.get(),
                ModBlocks.ORANGE_FIRE_LILY_BLOCK.get(),
                ModBlocks.DEAD_FIRE_LILY_BLOCK.get()
        };

        for (int index = 0; index < lilies.length; index++) {
            Block registeredLily = lilies[index];
            BlockState defaultState = registeredLily.defaultBlockState();
            helper.assertTrue(registeredLily instanceof FireLilyFlowerBlock
                            && defaultState.hasProperty(FireLilyFlowerBlock.LAVA_LOGGED),
                    "all fire lily variants should use the lava-loggable flower block");
            if (!(registeredLily instanceof FireLilyFlowerBlock lily)
                    || !defaultState.hasProperty(FireLilyFlowerBlock.LAVA_LOGGED)) {
                continue;
            }
            helper.assertTrue(!defaultState.getValue(FireLilyFlowerBlock.LAVA_LOGGED),
                    "fire lily variants should default to not lava-logged");

            BlockPos pos = new BlockPos(index * 2 + 1, 2, 1);
            BlockPos absolutePos = helper.absolutePos(pos);
            helper.setBlock(pos.below(), Blocks.NETHERRACK);
            helper.setBlock(pos, defaultState);
            BlockState state = helper.getLevel().getBlockState(absolutePos);
            helper.assertTrue(lily.canPlaceLiquid(null, helper.getLevel(), absolutePos, state, Fluids.LAVA.getSource()),
                    "fire lily variants should accept a lava bucket");
            helper.assertTrue(!lily.canPlaceLiquid(null, helper.getLevel(), absolutePos, state, Fluids.WATER.getSource()),
                    "lava logging should not make fire lilies waterloggable");
            helper.assertTrue(lily.placeLiquid(helper.getLevel(), absolutePos, state, Fluids.LAVA.getSource()),
                    "lava should fill each fire lily variant");

            BlockState lavaLogged = helper.getLevel().getBlockState(absolutePos);
            helper.assertTrue(lavaLogged.getValue(FireLilyFlowerBlock.LAVA_LOGGED)
                            && lavaLogged.getFluidState().is(FluidTags.LAVA),
                    "lava-logged fire lilies should expose a lava fluid state");
            ItemStack bucket = lily.pickupBlock(null, helper.getLevel(), absolutePos, lavaLogged);
            helper.assertTrue(bucket.is(Items.LAVA_BUCKET)
                            && !helper.getLevel().getBlockState(absolutePos).getValue(FireLilyFlowerBlock.LAVA_LOGGED),
                    "lava can be picked back up from each fire lily variant");

            for (Block support : new Block[]{Blocks.NETHERRACK, Blocks.SOUL_SAND, Blocks.SOUL_SOIL}) {
                helper.setBlock(pos.below(), support);
                helper.assertTrue(defaultState.canSurvive(helper.getLevel(), absolutePos),
                        "all fire lily variants should be placeable on " + support.getName().getString());
            }
            helper.setBlock(pos.below(), Blocks.BASALT);
            helper.assertTrue(!defaultState.canSurvive(helper.getLevel(), absolutePos),
                    "fire lilies should still reject unsupported basalt surfaces");
        }
    }

    private static void assertLavaPoolDetection(GameTestHelper helper) {
        BlockPos poolFloor = new BlockPos(8, 1, 8);
        placeLavaPool(helper, poolFloor, 4, 9);

        BlockPos absolutePoolFloor = helper.absolutePos(poolFloor);
        Optional<LavaPoolDetector.PoolSite> pool = LavaPoolDetector.findPool(
                helper.getLevel(), absolutePoolFloor.getX(), absolutePoolFloor.getZ(),
                absolutePoolFloor.getY(), absolutePoolFloor.getY() + 10);
        helper.assertTrue(pool.isPresent(), "a deep, broad lava pool should qualify");
        if (pool.isPresent()) {
            helper.assertTrue(pool.get().floor().equals(absolutePoolFloor) && pool.get().depth() == 9,
                    "the detector should return the pool floor and nine-block depth");
        }

        BlockPos isolatedFloor = new BlockPos(2, 1, 2);
        placeLavaColumn(helper, isolatedFloor, 5);
        BlockPos absoluteIsolatedFloor = helper.absolutePos(isolatedFloor);
        Optional<LavaPoolDetector.PoolSite> isolated = LavaPoolDetector.findPool(
                helper.getLevel(), absoluteIsolatedFloor.getX(), absoluteIsolatedFloor.getZ(),
                absoluteIsolatedFloor.getY(), absoluteIsolatedFloor.getY() + 6);
        helper.assertTrue(isolated.isEmpty(), "a deep isolated lava column should not qualify");

        BlockPos shallowFloor = new BlockPos(13, 1, 2);
        placeLavaColumn(helper, shallowFloor, 3);
        placeLavaColumn(helper, shallowFloor.north(), 3);
        placeLavaColumn(helper, shallowFloor.south(), 3);
        placeLavaColumn(helper, shallowFloor.east(), 3);
        placeLavaColumn(helper, shallowFloor.west(), 3);
        BlockPos absoluteShallowFloor = helper.absolutePos(shallowFloor);
        Optional<LavaPoolDetector.PoolSite> shallow = LavaPoolDetector.findPool(
                helper.getLevel(), absoluteShallowFloor.getX(), absoluteShallowFloor.getZ(),
                absoluteShallowFloor.getY(), absoluteShallowFloor.getY() + 4);
        helper.assertTrue(shallow.isEmpty(), "a broad but shallow lava pool should not qualify");

        assertNativeShape(helper, poolFloor, LavaCoralReefFeature.Shape.TREE);
        placeLavaPool(helper, poolFloor, 4, 9);
        assertNativeShape(helper, poolFloor, LavaCoralReefFeature.Shape.CLAW);
        placeLavaPool(helper, poolFloor, 4, 9);

        boolean placed = placeReef(helper, absolutePoolFloor, RandomSource.create(42L), null);
        BlockState centerCoral = helper.getLevel().getBlockState(absolutePoolFloor.above());
        helper.assertTrue(placed && centerCoral.getBlock() instanceof LavaLivingCoral,
                "the reef feature should place live custom coral in a qualifying pool");
        helper.assertTrue(LavaCoralSupport.hasAdjacentLava(helper.getLevel(), absolutePoolFloor.above()),
                "generated coral should remain adjacent to lava");
        int coralSegments = 0;
        int coralPlants = 0;
        int coralFans = 0;
        int coralWallFans = 0;
        int clusterRoots = 0;
        boolean plantsAreLavaLogged = true;
        boolean fansAreLavaLogged = true;
        boolean wallFansAreLavaLogged = true;
        for (int x = -7; x <= 7; x++) {
            for (int y = 1; y <= 12; y++) {
                for (int z = -7; z <= 7; z++) {
                    BlockState state = helper.getLevel().getBlockState(absolutePoolFloor.offset(x, y, z));
                    if (state.getBlock() instanceof LavaCoralBlock) {
                        coralSegments++;
                        if (y == 1) {
                            clusterRoots++;
                        }
                    }
                    if (state.getBlock() instanceof LavaCoralPlantBlock) {
                        coralPlants++;
                        plantsAreLavaLogged &= LavaCoralFluidLogging.isLavaLogged(state)
                                && state.getFluidState().is(FluidTags.LAVA);
                    }
                    if (state.getBlock() instanceof LavaCoralFanBlock) {
                        coralFans++;
                        fansAreLavaLogged &= LavaCoralFluidLogging.isLavaLogged(state)
                                && !state.getValue(BlockStateProperties.WATERLOGGED)
                                && state.getFluidState().is(FluidTags.LAVA);
                    }
                    if (state.getBlock() instanceof LavaCoralWallFanBlock) {
                        coralWallFans++;
                        wallFansAreLavaLogged &= LavaCoralFluidLogging.isLavaLogged(state)
                                && !state.getValue(BlockStateProperties.WATERLOGGED)
                                && state.getFluidState().is(FluidTags.LAVA)
                                && state.hasProperty(BlockStateProperties.HORIZONTAL_FACING);
                    }
                }
            }
        }
        helper.assertTrue(coralSegments >= 8 && clusterRoots >= 2,
                "one qualifying pool site should generate multiple native coral structures as a cluster");
        helper.assertTrue(coralPlants >= 2 && plantsAreLavaLogged,
                "a coral cluster should include multiple lava-logged coral plants");
        helper.assertTrue(coralFans >= 2 && fansAreLavaLogged,
                "a coral cluster should include multiple lava-logged fans");
        helper.assertTrue(coralWallFans >= 1 && wallFansAreLavaLogged,
                "a coral cluster should include lava-logged wall fans attached to structure sides");
        assertReefBelowLavaSurface(helper, absolutePoolFloor, 9);

        boolean placedInIsolatedColumn = placeReef(helper, absoluteIsolatedFloor, RandomSource.create(42L), null);
        boolean placedInShallowPool = placeReef(helper, absoluteShallowFloor, RandomSource.create(42L), null);
        helper.assertTrue(!placedInIsolatedColumn && !placedInShallowPool,
                "the reef feature should reject isolated and shallow lava formations");
        assertFireLilyPlacement(helper, poolFloor, absolutePoolFloor, 9);
    }

    private static void assertNativeShape(GameTestHelper helper, BlockPos floor,
                                          LavaCoralReefFeature.Shape shape) {
        BlockPos absoluteFloor = helper.absolutePos(floor);
        boolean placed = placeReef(helper, absoluteFloor, RandomSource.create(42L), shape);
        int coralBlocks = 0;
        int minX = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int minY = Integer.MAX_VALUE;
        int maxY = Integer.MIN_VALUE;
        int minZ = Integer.MAX_VALUE;
        int maxZ = Integer.MIN_VALUE;
        for (int x = -7; x <= 7; x++) {
            for (int y = 1; y <= 12; y++) {
                for (int z = -7; z <= 7; z++) {
                    BlockPos pos = absoluteFloor.offset(x, y, z);
                    if (helper.getLevel().getBlockState(pos).getBlock() instanceof LavaCoralBlock) {
                        coralBlocks++;
                        minX = Math.min(minX, x);
                        maxX = Math.max(maxX, x);
                        minY = Math.min(minY, y);
                        maxY = Math.max(maxY, y);
                        minZ = Math.min(minZ, z);
                        maxZ = Math.max(maxZ, z);
                    }
                }
            }
        }

        helper.assertTrue(placed && coralBlocks >= 5,
                "the native " + shape.name().toLowerCase() + " generator should make a substantial coral shape");
        helper.assertTrue(maxY - minY >= 2 && Math.max(maxX - minX, maxZ - minZ) >= 2,
                "the native " + shape.name().toLowerCase() + " shape should branch in three dimensions");
        assertReefBelowLavaSurface(helper, absoluteFloor, 9);
    }

    private static void assertReefBelowLavaSurface(GameTestHelper helper, BlockPos floor, int depth) {
        boolean belowSurface = true;
        for (int x = -7; x <= 7; x++) {
            for (int y = 1; y <= depth + 5; y++) {
                for (int z = -7; z <= 7; z++) {
                    BlockPos pos = floor.offset(x, y, z);
                    if (helper.getLevel().getBlockState(pos).getBlock() instanceof LavaLivingCoral
                            && pos.getY() >= floor.getY() + depth) {
                        belowSurface = false;
                    }
                }
            }
        }
        helper.assertTrue(belowSurface,
                "reef coral, plants, and fans must leave the top lava layer clear");
    }

    private static void assertFireLilyPlacement(GameTestHelper helper, BlockPos poolFloor,
                                                BlockPos absolutePoolFloor, int depth) {
        for (Block support : new Block[]{Blocks.NETHERRACK, Blocks.CRIMSON_NYLIUM, Blocks.WARPED_NYLIUM}) {
            resetLilyTestPool(helper, poolFloor, depth);
            BlockPos lilySupport = poolFloor.offset(5, depth - 1, 0);
            BlockPos lilyPosition = lilySupport.above();
            helper.setBlock(lilySupport, support);

            boolean placed = placeReef(helper, absolutePoolFloor, RandomSource.create(43L), null);
            Block generatedLily = helper.getBlockState(lilyPosition).getBlock();
            helper.assertTrue(placed, "the fresh qualifying pool should generate a coral reef");
            helper.assertTrue(generatedLily == ModBlocks.CORAL_FIRE_LILY_BLOCK.get()
                            || generatedLily == ModBlocks.ORANGE_FIRE_LILY_BLOCK.get(),
                    "a successful reef should generate a live fire lily on exposed "
                            + support.getName().getString() + " near the lava surface");
            helper.assertTrue(generatedLily != ModBlocks.DEAD_FIRE_LILY_BLOCK.get(),
                    "dead fire lilies must not be generated with reefs");
            helper.assertTrue(helper.getLevel().getFluidState(lilyPosition).isEmpty()
                            && helper.getBlockState(lilyPosition.below()).is(support),
                    "generated fire lilies should remain exposed on their valid support block");
        }

        for (Block support : new Block[]{Blocks.SOUL_SAND, Blocks.SOUL_SOIL}) {
            resetLilyTestPool(helper, poolFloor, depth);
            BlockPos lilySupport = poolFloor.offset(5, depth - 1, 0);
            BlockPos lilyPosition = lilySupport.above();
            helper.setBlock(lilySupport, support);

            boolean placed = placeReef(helper, absolutePoolFloor, RandomSource.create(43L), null);
            helper.assertTrue(placed, "the fresh qualifying pool should generate a coral reef");
            Block generatedLily = helper.getBlockState(lilyPosition).getBlock();
            helper.assertTrue(generatedLily != ModBlocks.CORAL_FIRE_LILY_BLOCK.get()
                            && generatedLily != ModBlocks.ORANGE_FIRE_LILY_BLOCK.get(),
                    "Nether reef generation must not place fire lilies on " + support.getName().getString());
        }

        resetLilyTestPool(helper, poolFloor, depth);
        BlockPos lilySupport = poolFloor.offset(5, depth - 1, 0);
        BlockPos lilyPosition = lilySupport.above();
        helper.setBlock(lilySupport, Blocks.NETHERRACK);
        helper.setBlock(lilyPosition, Blocks.LAVA);
        boolean placedBesideLava = placeReef(helper, absolutePoolFloor, RandomSource.create(43L), null);
        helper.assertTrue(placedBesideLava, "the submerged-site fixture should still generate its reef");
        helper.assertTrue(helper.getBlockState(lilyPosition).is(Blocks.LAVA),
                "the reef feature should not replace lava with a submerged fire lily");

        resetLilyTestPool(helper, poolFloor, depth);
        helper.setBlock(lilySupport, Blocks.BASALT);
        boolean placedWithoutSupport = placeReef(helper, absolutePoolFloor, RandomSource.create(43L), null);
        helper.assertTrue(placedWithoutSupport, "the unsupported-site fixture should still generate its reef");
        Block unsupportedGeneratedLily = helper.getBlockState(lilyPosition).getBlock();
        helper.assertTrue(unsupportedGeneratedLily != ModBlocks.CORAL_FIRE_LILY_BLOCK.get()
                        && unsupportedGeneratedLily != ModBlocks.ORANGE_FIRE_LILY_BLOCK.get(),
                "the reef feature should not place a fire lily without valid support");
    }

    private static void assertFireLilySoulSupportDecay(GameTestHelper helper) {
        Block[] liveLilies = {
                ModBlocks.CORAL_FIRE_LILY_BLOCK.get(),
                ModBlocks.ORANGE_FIRE_LILY_BLOCK.get()
        };
        Block[] soulSupports = {Blocks.SOUL_SAND, Blocks.SOUL_SOIL};
        int index = 0;
        for (Block lily : liveLilies) {
            for (Block support : soulSupports) {
                BlockPos pos = new BlockPos(index * 2 + 1, 2, 1);
                BlockPos absolutePos = helper.absolutePos(pos);
                helper.setBlock(pos.below(), support);
                helper.assertTrue(lily.defaultBlockState().canSurvive(helper.getLevel(), absolutePos),
                        lily.getDescriptionId() + " should remain placeable on " + support.getDescriptionId());
                helper.setBlock(pos, lily);
                helper.assertTrue(helper.getBlockState(pos).is(lily),
                        lily.getDescriptionId() + " should not turn dead immediately on " + support.getDescriptionId());
                helper.assertTrue(helper.getLevel().getBlockTicks().hasScheduledTick(absolutePos, lily),
                        lily.getDescriptionId() + " should schedule a delayed death tick on " + support.getDescriptionId());
                index++;
            }
        }

        int liveLilyCount = index;
        BlockPos deadPos = new BlockPos(liveLilyCount * 2 + 1, 2, 1);
        helper.setBlock(deadPos.below(), Blocks.SOUL_SOIL);
        helper.setBlock(deadPos, ModBlocks.DEAD_FIRE_LILY_BLOCK.get());
        helper.runAfterDelay(59, () -> {
            for (int lilyIndex = 0; lilyIndex < liveLilyCount; lilyIndex++) {
                Block expectedLily = liveLilies[lilyIndex / soulSupports.length];
                BlockPos pos = new BlockPos(lilyIndex * 2 + 1, 2, 1);
                helper.assertTrue(helper.getBlockState(pos).is(expectedLily),
                        expectedLily.getDescriptionId() + " should remain alive before the coral-style decay window");
            }
            helper.assertTrue(helper.getBlockState(deadPos).is(ModBlocks.DEAD_FIRE_LILY_BLOCK.get()),
                    "the Dead Fire Lily should remain dead on Soul Soil");
        });
        helper.runBeforeTestEnd(() -> {
            for (int lilyIndex = 0; lilyIndex < liveLilyCount; lilyIndex++) {
                BlockPos pos = new BlockPos(lilyIndex * 2 + 1, 2, 1);
                helper.assertTrue(helper.getBlockState(pos).is(ModBlocks.DEAD_FIRE_LILY_BLOCK.get()),
                        "a live Fire Lily should decay to the Dead Fire Lily within the coral-style window");
            }
            helper.assertTrue(helper.getBlockState(deadPos).is(ModBlocks.DEAD_FIRE_LILY_BLOCK.get()),
                    "the Dead Fire Lily should remain dead on Soul Soil");
            helper.succeed();
        });
    }

    private static void assertCrossFamilyCoralSupport(GameTestHelper helper) {
        Block[] coralBlocks = {
                ModBlocks.CARNATION_CORAL_BLOCK.get(), ModBlocks.MONTIPORA_CORAL_BLOCK.get(),
                ModBlocks.SEA_WHIP_CORAL_BLOCK.get(), ModBlocks.SUN_CORAL_BLOCK.get()
        };
        Block[] coralPlants = {
                ModBlocks.CARNATION_CORAL.get(), ModBlocks.MONTIPORA_CORAL.get(),
                ModBlocks.SEA_WHIP_CORAL.get(), ModBlocks.SUN_CORAL.get()
        };
        Block[] coralFans = {
                ModBlocks.CARNATION_CORAL_FAN.get(), ModBlocks.MONTIPORA_CORAL_FAN.get(),
                ModBlocks.SEA_WHIP_CORAL_FAN.get(), ModBlocks.SUN_CORAL_FAN.get()
        };
        Block[] coralWallFans = {
                ModBlocks.CARNATION_CORAL_WALL_FAN.get(), ModBlocks.MONTIPORA_CORAL_WALL_FAN.get(),
                ModBlocks.SEA_WHIP_CORAL_WALL_FAN.get(), ModBlocks.SUN_CORAL_WALL_FAN.get()
        };

        BlockPos supportPos = new BlockPos(2, 13, 2);
        BlockPos plantPos = supportPos.above();
        BlockPos absolutePlantPos = helper.absolutePos(plantPos);
        for (Block coralBlock : coralBlocks) {
            helper.setBlock(supportPos, coralBlock.defaultBlockState());
            for (Direction direction : Direction.Plane.HORIZONTAL) {
                helper.setBlock(supportPos.relative(direction), Blocks.LAVA);
                helper.setBlock(plantPos.relative(direction), Blocks.LAVA);
            }
            helper.setBlock(plantPos.above(), Blocks.LAVA);
            helper.setBlock(supportPos.east(), Blocks.LAVA);

            for (Block coralPlant : coralPlants) {
                BlockState state = LavaCoralFluidLogging.lavaLoggedState(coralPlant.defaultBlockState());
                helper.assertTrue(state.canSurvive(helper.getLevel(), absolutePlantPos),
                        coralPlant.getDescriptionId() + " should generate on " + coralBlock.getDescriptionId());
            }
            for (Block coralFan : coralFans) {
                BlockState state = LavaCoralFluidLogging.lavaLoggedState(coralFan.defaultBlockState());
                helper.assertTrue(state.canSurvive(helper.getLevel(), absolutePlantPos),
                        coralFan.getDescriptionId() + " should generate on " + coralBlock.getDescriptionId());
            }

            BlockPos wallFanPos = supportPos.east();
            BlockPos absoluteWallFanPos = helper.absolutePos(wallFanPos);
            for (Block coralWallFan : coralWallFans) {
                BlockState state = LavaCoralFluidLogging.lavaLoggedState(coralWallFan.defaultBlockState())
                        .setValue(BlockStateProperties.HORIZONTAL_FACING, Direction.EAST);
                helper.assertTrue(state.canSurvive(helper.getLevel(), absoluteWallFanPos),
                        coralWallFan.getDescriptionId() + " should generate on the side of "
                                + coralBlock.getDescriptionId());
            }
        }
    }

    private static void resetLilyTestPool(GameTestHelper helper, BlockPos poolFloor, int depth) {
        for (int x = -7; x <= 7; x++) {
            for (int y = 0; y <= depth + 6; y++) {
                for (int z = -7; z <= 7; z++) {
                    helper.setBlock(poolFloor.offset(x, y, z), Blocks.AIR);
                }
            }
        }
        placeLavaPool(helper, poolFloor, 4, depth);
    }

    private static boolean placeReef(GameTestHelper helper, BlockPos absoluteFloor,
                                     RandomSource random, LavaCoralReefFeature.@Nullable Shape shape) {
        return new LavaCoralReefFeature().placeAt(
                helper.getLevel(), helper.getLevel().getChunkSource().getGenerator(),
                absoluteFloor.getX(), absoluteFloor.getZ(), helper.getLevel().getMinY(),
                helper.getLevel().getMaxY() - 1, random, shape);
    }

    private static void placeLavaPool(GameTestHelper helper, BlockPos floor, int radius, int depth) {
        for (int x = -radius; x <= radius; x++) {
            for (int z = -radius; z <= radius; z++) {
                placeLavaColumn(helper, floor.offset(x, 0, z), depth);
            }
        }
    }

    private static void placeLavaColumn(GameTestHelper helper, BlockPos floor, int depth) {
        helper.setBlock(floor, Blocks.BASALT);
        for (int offset = 1; offset <= depth; offset++) {
            helper.setBlock(floor.above(offset), Blocks.LAVA);
        }
    }

    private static void assertNetherFeatureScheduling(GameTestHelper helper) {
        var featureLookup = helper.getLevel().registryAccess().lookupOrThrow(Registries.FEATURE);
        helper.assertTrue(featureLookup.getOrThrow(ModFeatures.LAVA_CORAL_REEF).value()
                        instanceof LavaCoralReefFeature,
                "the lava-coral feature JSON should load using its registered feature type");
        PlacedFeature placedFeature = helper.getLevel().registryAccess().lookupOrThrow(Registries.PLACED_FEATURE)
                .getOrThrow(ModFeatures.LAVA_CORAL_REEF_PLACED).value();
        helper.assertTrue(placedFeature.placement().stream().anyMatch(modifier ->
                        modifier instanceof RarityFilter rarityFilter && rarityFilter.chance() == 16),
                "lava-coral reefs should attempt generation once per sixteen chunks on average");

        var biomeLookup = helper.getLevel().registryAccess().lookupOrThrow(Registries.BIOME);
        String[] netherBiomes = {
                "nether_wastes", "soul_sand_valley", "basalt_deltas", "crimson_forest", "warped_forest"
        };
        for (String biomeName : netherBiomes) {
            ResourceKey<Biome> biomeKey = ResourceKey.create(Registries.BIOME,
                    Identifier.fromNamespaceAndPath("minecraft", biomeName));
            Holder<Biome> biome = biomeLookup.getOrThrow(biomeKey);
            boolean hasFeature = biome.value().getGenerationSettings().features().stream()
                    .anyMatch(featureSet -> featureSet.stream().anyMatch(feature ->
                            feature.is(ModFeatures.LAVA_CORAL_REEF_PLACED)));
            helper.assertTrue(hasFeature, biomeName + " should schedule the lava-coral reef feature");
        }
    }

    private static void assertNoOverworldCoralGeneration(GameTestHelper helper) {
        TagKey<Block> underwaterBonemeals = TagKey.create(Registries.BLOCK,
                Identifier.fromNamespaceAndPath("minecraft", "underwater_bonemeals"));
        TagKey<Block> coralBlocks = TagKey.create(Registries.BLOCK,
                Identifier.fromNamespaceAndPath("minecraft", "coral_blocks"));
        TagKey<Block> corals = TagKey.create(Registries.BLOCK,
                Identifier.fromNamespaceAndPath("minecraft", "corals"));
        for (Block block : customCoralBlocks()) {
            BlockState state = block.defaultBlockState();
            helper.assertTrue(!state.is(corals),
                    block.getDescriptionId() + " should not be selected by vanilla Overworld coral reefs");
            helper.assertTrue(!state.is(coralBlocks),
                    block.getDescriptionId() + " should not be selected as a vanilla reef's solid coral");
            helper.assertTrue(!state.is(underwaterBonemeals),
                    block.getDescriptionId() + " should not be selected by vanilla underwater coral growth");
        }

        var biomeLookup = helper.getLevel().registryAccess().lookupOrThrow(Registries.BIOME);
        ResourceKey<Biome> warmOceanKey = ResourceKey.create(Registries.BIOME,
                Identifier.fromNamespaceAndPath("minecraft", "warm_ocean"));
        Holder<Biome> warmOcean = biomeLookup.getOrThrow(warmOceanKey);
        boolean scheduledInWarmOcean = warmOcean.value().getGenerationSettings().features().stream()
                .anyMatch(featureSet -> featureSet.stream().anyMatch(feature ->
                        feature.is(ModFeatures.LAVA_CORAL_REEF_PLACED)));
        helper.assertTrue(!scheduledInWarmOcean,
                "the custom lava reef feature must not be scheduled in Warm Ocean coral reefs");
    }

    private static void assertCoralFireproof(GameTestHelper helper) {
        BlockPos pos = helper.absolutePos(BlockPos.ZERO);
        for (Block block : customCoralBlocks()) {
            BlockState state = block.defaultBlockState();
            for (Direction direction : Direction.values()) {
                helper.assertTrue(state.getIgniteOdds(helper.getLevel(), pos, direction) == 0
                                && state.getBurnOdds(helper.getLevel(), pos, direction) == 0
                                && !state.ignitedByLava(helper.getLevel(), pos, direction),
                        block.getDescriptionId() + " should neither burn in fire nor ignite from lava");
            }
        }
    }

    private static Block[] customCoralBlocks() {
        return new Block[] {
                ModBlocks.CARNATION_CORAL_BLOCK.get(), ModBlocks.DEAD_CARNATION_CORAL_BLOCK.get(),
                ModBlocks.CARNATION_CORAL.get(), ModBlocks.DEAD_CARNATION_CORAL.get(),
                ModBlocks.CARNATION_CORAL_FAN.get(), ModBlocks.DEAD_CARNATION_CORAL_FAN.get(),
                ModBlocks.CARNATION_CORAL_WALL_FAN.get(), ModBlocks.DEAD_CARNATION_CORAL_WALL_FAN.get(),
                ModBlocks.MONTIPORA_CORAL_BLOCK.get(), ModBlocks.DEAD_MONTIPORA_CORAL_BLOCK.get(),
                ModBlocks.MONTIPORA_CORAL.get(), ModBlocks.DEAD_MONTIPORA_CORAL.get(),
                ModBlocks.MONTIPORA_CORAL_FAN.get(), ModBlocks.DEAD_MONTIPORA_CORAL_FAN.get(),
                ModBlocks.MONTIPORA_CORAL_WALL_FAN.get(), ModBlocks.DEAD_MONTIPORA_CORAL_WALL_FAN.get(),
                ModBlocks.SEA_WHIP_CORAL_BLOCK.get(), ModBlocks.DEAD_SEA_WHIP_CORAL_BLOCK.get(),
                ModBlocks.SEA_WHIP_CORAL.get(), ModBlocks.DEAD_SEA_WHIP_CORAL.get(),
                ModBlocks.SEA_WHIP_CORAL_FAN.get(), ModBlocks.DEAD_SEA_WHIP_CORAL_FAN.get(),
                ModBlocks.SEA_WHIP_CORAL_WALL_FAN.get(), ModBlocks.DEAD_SEA_WHIP_CORAL_WALL_FAN.get(),
                ModBlocks.SUN_CORAL_BLOCK.get(), ModBlocks.DEAD_SUN_CORAL_BLOCK.get(),
                ModBlocks.SUN_CORAL.get(), ModBlocks.DEAD_SUN_CORAL.get(),
                ModBlocks.SUN_CORAL_FAN.get(), ModBlocks.DEAD_SUN_CORAL_FAN.get(),
                ModBlocks.SUN_CORAL_WALL_FAN.get(), ModBlocks.DEAD_SUN_CORAL_WALL_FAN.get()
        };
    }

    private static boolean isBlockItem(Item item, Block block) {
        return item instanceof BlockItem blockItem && blockItem.getBlock() == block;
    }
}