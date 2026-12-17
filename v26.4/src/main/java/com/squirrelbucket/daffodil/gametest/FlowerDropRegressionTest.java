package com.squirrelbucket.daffodil.gametest;

import com.squirrelbucket.daffodil.core.ModBlocks;
import com.squirrelbucket.daffodil.core.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.gametest.framework.BuiltinTestFunctions;
import net.minecraft.gametest.framework.FunctionGameTestInstance;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.BonemealSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;

import java.util.List;
import java.util.Optional;

public final class FlowerDropRegressionTest {
    private FlowerDropRegressionTest() {}

    public static void register(RegisterGameTestsEvent event) {
        Holder<TestEnvironmentDefinition<?>> environment = event.registerEnvironment(
                Identifier.fromNamespaceAndPath("daffodil", "flower_drop_regression"));
        TestData<Holder<TestEnvironmentDefinition<?>>> testData = new TestData<>(environment,
                Identifier.withDefaultNamespace("empty"), 1, 0, true);
        event.registerTest(Identifier.fromNamespaceAndPath("daffodil", "flower_drops"),
                data -> new FunctionGameTestInstance(BuiltinTestFunctions.ALWAYS_PASS, data) {
                    @Override
                    public void run(GameTestHelper helper) {
                        Block[] flowers = {
                                ModBlocks.DAFFODIL_BLOCK.get(),
                                ModBlocks.HIBISCUS_BLOCK.get(),
                                ModBlocks.CORAL_FIRE_LILY_BLOCK.get(),
                                ModBlocks.ORANGE_FIRE_LILY_BLOCK.get(),
                                ModBlocks.DEAD_FIRE_LILY_BLOCK.get()
                        };
                        Item[] items = {
                                ModItems.DAFFODIL_ITEM.get(),
                                ModItems.HIBISCUS_ITEM.get(),
                                ModItems.CORAL_FIRE_LILY_ITEM.get(),
                                ModItems.ORANGE_FIRE_LILY_ITEM.get(),
                                ModItems.DEAD_FIRE_LILY_ITEM.get()
                        };

                        for (int i = 0; i < flowers.length; i++) {
                            assertFlowerDrops(helper, flowers[i], items[i], i);
                        }
                        assertFlowersCanBePotted(helper);
                        assertHibiscusDyeRecipe(helper);
                        helper.succeed();
                    }
                }, testData);
    }

    private static void assertHibiscusDyeRecipe(GameTestHelper helper) {
        CraftingInput input = CraftingInput.of(1, 1, List.of(new ItemStack(ModItems.HIBISCUS_ITEM.get())));
        Optional<RecipeHolder<CraftingRecipe>> recipe = helper.getLevel().recipeAccess()
                .getRecipeFor(RecipeType.CRAFTING, input, helper.getLevel());
        helper.assertTrue(recipe.isPresent(), "Hibiscus should craft into Burgundy Dye");
        ItemStack result = recipe.map(holder -> holder.value().assemble(input)).orElse(ItemStack.EMPTY);
        helper.assertTrue(result.is(ModItems.BURGUNDY_DYE.get()),
                "Hibiscus should craft into Burgundy Dye, got " + result);
    }

    private static void assertFlowersCanBePotted(GameTestHelper helper) {
        Block[] plants = {
                ModBlocks.DAFFODIL_BLOCK.get(),
                ModBlocks.HIBISCUS_BLOCK.get(),
                ModBlocks.CORAL_FIRE_LILY_BLOCK.get(),
                ModBlocks.ORANGE_FIRE_LILY_BLOCK.get(),
                ModBlocks.DEAD_FIRE_LILY_BLOCK.get(),
                ModBlocks.PLUM_SAPLING.get()
        };
        Block[] pottedPlants = {
                ModBlocks.POTTED_DAFFODIL.get(),
                ModBlocks.POTTED_HIBISCUS.get(),
                ModBlocks.POTTED_CORAL_FIRE_LILY.get(),
                ModBlocks.POTTED_ORANGE_FIRE_LILY.get(),
                ModBlocks.POTTED_DEAD_FIRE_LILY.get(),
                ModBlocks.POTTED_PLUM_SAPLING.get()
        };
        Item[] items = {
                ModItems.DAFFODIL_ITEM.get(),
                ModItems.HIBISCUS_ITEM.get(),
                ModItems.CORAL_FIRE_LILY_ITEM.get(),
                ModItems.ORANGE_FIRE_LILY_ITEM.get(),
                ModItems.DEAD_FIRE_LILY_ITEM.get(),
                ModItems.PLUM_SAPLING.get()
        };
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);

        for (int i = 0; i < plants.length; i++) {
            BlockPos pos = new BlockPos(i + 1, 1, 4);
            BlockPos absolutePos = helper.absolutePos(pos);
            helper.setBlock(pos, Blocks.FLOWER_POT);
            ItemStack plantItem = new ItemStack(items[i]);
            player.setItemInHand(InteractionHand.MAIN_HAND, plantItem);
            BlockHitResult hit = new BlockHitResult(Vec3.atCenterOf(absolutePos), Direction.UP, absolutePos, false);

            InteractionResult result = helper.getBlockState(pos).useItemOn(plantItem, helper.getLevel(), player,
                    InteractionHand.MAIN_HAND, hit);
            helper.assertTrue(result == InteractionResult.SUCCESS,
                    plants[i].getDescriptionId() + " should be accepted by an empty flowerpot");
            helper.assertTrue(helper.getBlockState(pos).is(pottedPlants[i]),
                    plants[i].getDescriptionId() + " should create its matching potted block");
            helper.assertTrue(plantItem.isEmpty(),
                    "Potted " + plants[i].getDescriptionId() + " should consume its plant item");
        }
    }

    private static void assertFlowerDrops(GameTestHelper helper, Block flower, Item item, int index) {
        BlockPos pos = new BlockPos(index + 1, 1, 1);
        Block support = index < 2 ? Blocks.GRASS_BLOCK : Blocks.NETHERRACK;
        helper.setBlock(pos.below(), support);
        helper.setBlock(pos, flower.defaultBlockState());

        BlockState state = helper.getBlockState(pos);
        BlockPos absolutePos = helper.absolutePos(pos);
        List<ItemStack> breakDrops = Block.getDrops(state, helper.getLevel(), absolutePos,
                null, null, ItemStack.EMPTY);
        helper.assertTrue(breakDrops.size() == 1 && breakDrops.getFirst().is(item),
                flower.getDescriptionId() + " should drop its own item when broken: " + breakDrops);

        helper.assertTrue(flower instanceof BonemealableBlock,
                flower.getDescriptionId() + " should support bonemeal");
        BonemealableBlock bonemealable = (BonemealableBlock) flower;
        RandomSource random = RandomSource.create(index + 1L);
        helper.assertTrue(bonemealable.isValidBonemealTarget(helper.getLevel(), absolutePos, state,
                        BonemealSource.INTERACTION),
                flower.getDescriptionId() + " should be a valid bonemeal target");
        helper.assertTrue(bonemealable.isBonemealSuccess(helper.getLevel(), random, absolutePos, state,
                        BonemealSource.INTERACTION),
                flower.getDescriptionId() + " should always produce its item from bonemeal");
        bonemealable.performBonemeal((ServerLevel) helper.getLevel(), random, absolutePos, state,
                BonemealSource.INTERACTION);

        List<ItemEntity> bonemealDrops = helper.getLevel().getEntitiesOfClass(ItemEntity.class,
                new AABB(absolutePos).inflate(1.0));
        helper.assertTrue(bonemealDrops.stream().anyMatch(drop -> drop.getItem().is(item)),
                flower.getDescriptionId() + " should emit its own item when bonemealed");
        helper.assertTrue(helper.getBlockState(pos).is(flower),
                flower.getDescriptionId() + " should remain placed after bonemealing");
    }
}