package com.squirrelbucket.daffodil.core.customBlocks;

import com.squirrelbucket.daffodil.core.ModBlocks;
import com.squirrelbucket.daffodil.core.ModItems;
import com.squirrelbucket.daffodil.core.PermafrostTrimMaterial;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.BuiltinTestFunctions;
import net.minecraft.gametest.framework.FunctionGameTestInstance;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.trim.TrimMaterial;
import net.minecraft.world.item.equipment.trim.TrimMaterials;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;

public final class PermafrostFunctionalityRegressionTest {
    private PermafrostFunctionalityRegressionTest() {}

    public static void register(RegisterGameTestsEvent event) {
        Holder<TestEnvironmentDefinition<?>> environment = event.registerEnvironment(
                Identifier.fromNamespaceAndPath("daffodil", "permafrost_functionality_regression"));
        TestData<Holder<TestEnvironmentDefinition<?>>> testData = new TestData<>(
                environment, Identifier.withDefaultNamespace("empty"), 1, 0, true);
        event.registerTest(Identifier.fromNamespaceAndPath("daffodil", "permafrost_growth"),
                data -> new FunctionGameTestInstance(BuiltinTestFunctions.ALWAYS_PASS, data) {
                    @Override
                    public void run(GameTestHelper helper) {
                        assertIceCavesGeodeFeature(helper);
                        assertBlockItem(helper, ModBlocks.PERMAFROST_BLOCK.get(), ModItems.PERMAFROST_BLOCK_ITEM.get());
                        assertBlockItem(helper, ModBlocks.POLISHED_PERMAFROST_BLOCK.get(), ModItems.POLISHED_PERMAFROST_BLOCK.get());
                        assertBlockItem(helper, ModBlocks.PERMAFROST_STAIRS.get(), ModItems.PERMAFROST_STAIRS.get());
                        assertBlockItem(helper, ModBlocks.PERMAFROST_SLAB.get(), ModItems.PERMAFROST_SLAB.get());
                        assertBlockItem(helper, ModBlocks.PERMAFROST_WALL.get(), ModItems.PERMAFROST_WALL.get());
                        assertBlockItem(helper, ModBlocks.POLISHED_PERMAFROST_STAIRS.get(), ModItems.POLISHED_PERMAFROST_STAIRS.get());
                        assertBlockItem(helper, ModBlocks.POLISHED_PERMAFROST_SLAB.get(), ModItems.POLISHED_PERMAFROST_SLAB.get());
                        assertBlockItem(helper, ModBlocks.POLISHED_PERMAFROST_WALL.get(), ModItems.POLISHED_PERMAFROST_WALL.get());
                        helper.assertTrue(ModBlocks.PERMAFROST_STAIRS.get() instanceof StairBlock
                                        && ModBlocks.POLISHED_PERMAFROST_STAIRS.get() instanceof StairBlock,
                                "permafrost stair variants should use stair block behavior");
                        helper.assertTrue(ModBlocks.PERMAFROST_SLAB.get() instanceof SlabBlock
                                        && ModBlocks.POLISHED_PERMAFROST_SLAB.get() instanceof SlabBlock,
                                "permafrost slab variants should use slab block behavior");
                        helper.assertTrue(ModBlocks.PERMAFROST_WALL.get() instanceof WallBlock
                                        && ModBlocks.POLISHED_PERMAFROST_WALL.get() instanceof WallBlock,
                                "permafrost wall variants should use wall block behavior");
                        assertBlockItem(helper, ModBlocks.BUDDING_PERMAFROST_BLOCK.get(), ModItems.BUDDING_PERMAFROST_ITEM.get());
                        assertBlockItem(helper, ModBlocks.SMALL_PERMAFROST_BUD.get(), ModItems.SMALL_PERMAFROST_BUD_ITEM.get());
                        assertBlockItem(helper, ModBlocks.MEDIUM_PERMAFROST_BUD.get(), ModItems.MEDIUM_PERMAFROST_BUD_ITEM.get());
                        assertBlockItem(helper, ModBlocks.LARGE_PERMAFROST_BUD.get(), ModItems.LARGE_PERMAFROST_BUD_ITEM.get());
                        assertBlockItem(helper, ModBlocks.PERMAFROST_CLUSTER.get(), ModItems.PERMAFROST_CLUSTER_ITEM.get());
                        helper.assertTrue(ModItems.PERMAFROST_SHARD.get() != null,
                                "permafrost shard item should be registered");
                        ResourceKey<TrimMaterial> otherMaterial = ResourceKey.create(Registries.TRIM_MATERIAL,
                                Identifier.fromNamespaceAndPath("daffodil", "other_test_material"));
                        helper.assertTrue(PermafrostTrimMaterial.isPermafrost(ModItems.PERMAFROST),
                                "permafrost trim material should be detected");
                        helper.assertTrue(!PermafrostTrimMaterial.isPermafrost(TrimMaterials.AMETHYST),
                                "vanilla trim materials should not be detected as permafrost");
                        helper.assertTrue(!PermafrostTrimMaterial.isPermafrost(otherMaterial),
                                "other custom trim materials should not be detected as permafrost");
                        String hitboxDifferences = hitboxDifferences(helper,
                                ModBlocks.SMALL_PERMAFROST_BUD.get(), Blocks.SMALL_AMETHYST_BUD,
                                ModBlocks.MEDIUM_PERMAFROST_BUD.get(), Blocks.MEDIUM_AMETHYST_BUD,
                                ModBlocks.LARGE_PERMAFROST_BUD.get(), Blocks.LARGE_AMETHYST_BUD,
                                ModBlocks.PERMAFROST_CLUSTER.get(), Blocks.AMETHYST_CLUSTER);
                        helper.assertTrue(hitboxDifferences.isEmpty(), hitboxDifferences);

                        BlockPos sourcePos = helper.absolutePos(new BlockPos(1, 1, 1));
                        PermafrostBuddingBlock budding = (PermafrostBuddingBlock) ModBlocks.BUDDING_PERMAFROST_BLOCK.get();
                        BlockState sourceState = budding.defaultBlockState();
                        helper.getLevel().setBlockAndUpdate(sourcePos, sourceState);
                        budding.tryGrowInDirection(helper.getLevel(), sourcePos, Direction.EAST);
                        assertStage(helper, sourcePos, Direction.EAST, ModBlocks.SMALL_PERMAFROST_BUD.get());
                        budding.tryGrowInDirection(helper.getLevel(), sourcePos, Direction.EAST);
                        assertStage(helper, sourcePos, Direction.EAST, ModBlocks.MEDIUM_PERMAFROST_BUD.get());
                        budding.tryGrowInDirection(helper.getLevel(), sourcePos, Direction.EAST);
                        assertStage(helper, sourcePos, Direction.EAST, ModBlocks.LARGE_PERMAFROST_BUD.get());
                        budding.tryGrowInDirection(helper.getLevel(), sourcePos, Direction.EAST);
                        assertStage(helper, sourcePos, Direction.EAST, ModBlocks.PERMAFROST_CLUSTER.get());

                        BlockPos wetSourcePos = helper.absolutePos(new BlockPos(4, 1, 1));
                        BlockPos waterPos = wetSourcePos.relative(Direction.UP);
                        helper.getLevel().setBlockAndUpdate(wetSourcePos, sourceState);
                        helper.getLevel().setBlockAndUpdate(waterPos, Blocks.WATER.defaultBlockState());
                        budding.tryGrowInDirection(helper.getLevel(), wetSourcePos, Direction.UP);
                        BlockState waterloggedBud = helper.getLevel().getBlockState(waterPos);
                        helper.assertTrue(waterloggedBud.is(ModBlocks.SMALL_PERMAFROST_BUD.get())
                                        && waterloggedBud.getValue(AmethystClusterBlock.WATERLOGGED),
                                "permafrost should grow into water as a waterlogged bud");
                        helper.succeed();
                    }
                }, testData);
    }

    private static void assertIceCavesGeodeFeature(GameTestHelper helper) {
        ResourceKey<Biome> iceCavesKey = ResourceKey.create(Registries.BIOME,
                Identifier.fromNamespaceAndPath("minecraft", "ice_caves"));
        Holder<Biome> iceCaves = helper.getLevel().registryAccess()
                .lookupOrThrow(Registries.BIOME).getOrThrow(iceCavesKey);
        ResourceKey<PlacedFeature> permafrostGeodeKey = ResourceKey.create(Registries.PLACED_FEATURE,
                Identifier.fromNamespaceAndPath("daffodil", "permafrost_geode"));
        ResourceKey<PlacedFeature> amethystGeodeKey = ResourceKey.create(Registries.PLACED_FEATURE,
                Identifier.fromNamespaceAndPath("minecraft", "amethyst_geode"));
        boolean hasPermafrostGeode = iceCaves.value().getGenerationSettings().features().stream()
                .anyMatch(featureSet -> featureSet.stream().anyMatch(feature -> feature.is(permafrostGeodeKey)));
        boolean hasAmethystGeode = iceCaves.value().getGenerationSettings().features().stream()
                .anyMatch(featureSet -> featureSet.stream().anyMatch(feature -> feature.is(amethystGeodeKey)));
        helper.assertTrue(hasPermafrostGeode,
                "Ice Caves should include the Permafrost Geode placed feature");
        helper.assertTrue(!hasAmethystGeode,
                "Ice Caves should not include the vanilla Amethyst Geode placed feature");
    }

    private static void assertBlockItem(GameTestHelper helper, Block block, Item item) {
        helper.assertTrue(item instanceof BlockItem blockItem && blockItem.getBlock() == block,
                "each permafrost block should have its matching block item");
    }

    private static String hitboxDifferences(GameTestHelper helper, Block... blocks) {
        BlockPos pos = helper.absolutePos(new BlockPos(0, 0, 0));
        StringBuilder differences = new StringBuilder();
        for (int i = 0; i < blocks.length; i += 2) {
            Block customBlock = blocks[i];
            Block vanillaBlock = blocks[i + 1];
            for (Direction direction : Direction.values()) {
                BlockState customState = customBlock.defaultBlockState().setValue(AmethystClusterBlock.FACING, direction);
                BlockState vanillaState = vanillaBlock.defaultBlockState().setValue(AmethystClusterBlock.FACING, direction);
                var customOutline = customState.getShape(helper.getLevel(), pos).toAabbs();
                var vanillaOutline = vanillaState.getShape(helper.getLevel(), pos).toAabbs();
                var customCollision = customState.getCollisionShape(helper.getLevel(), pos).toAabbs();
                var vanillaCollision = vanillaState.getCollisionShape(helper.getLevel(), pos).toAabbs();
                if (!customOutline.equals(vanillaOutline) || !customCollision.equals(vanillaCollision)) {
                    differences.append(customBlock).append(" differs from ").append(vanillaBlock)
                            .append(" facing ").append(direction)
                            .append(" (outline ").append(customOutline).append(" != ").append(vanillaOutline)
                            .append(", collision ").append(customCollision).append(" != ").append(vanillaCollision)
                            .append(")\n");
                    break;
                }
            }
        }
        return differences.toString();
    }

    private static void assertStage(GameTestHelper helper, BlockPos sourcePos, Direction direction, Block expected) {
        BlockState state = helper.getLevel().getBlockState(sourcePos.relative(direction));
        helper.assertTrue(state.is(expected) && state.getValue(AmethystClusterBlock.FACING) == direction,
                "permafrost growth should advance to the expected stage and face away from its source");
        helper.assertTrue(!state.getValue(BlockStateProperties.WATERLOGGED),
                "dry permafrost growth should remain non-waterlogged");
    }
}