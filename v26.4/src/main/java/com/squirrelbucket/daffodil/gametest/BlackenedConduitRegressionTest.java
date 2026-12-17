package com.squirrelbucket.daffodil.gametest;

import com.squirrelbucket.daffodil.core.ModBlocks;
import com.squirrelbucket.daffodil.core.ModEffects;
import com.squirrelbucket.daffodil.core.ModItems;
import com.squirrelbucket.daffodil.core.BlackenedConduitPowerEffect;
import com.squirrelbucket.daffodil.core.customBlocks.BlackenedConduitBlock;
import com.squirrelbucket.daffodil.core.customBlocks.BlackenedConduitLogic;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.BuiltinTestFunctions;
import net.minecraft.gametest.framework.FunctionGameTestInstance;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ConduitBlock;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;

import java.util.List;
import java.util.Optional;

public final class BlackenedConduitRegressionTest {
    private BlackenedConduitRegressionTest() {}

    public static void register(RegisterGameTestsEvent event) {
        Holder<TestEnvironmentDefinition<?>> environment = event.registerEnvironment(
                Identifier.fromNamespaceAndPath("daffodil", "blackened_conduit_regression"));
        TestData<Holder<TestEnvironmentDefinition<?>>> testData = new TestData<>(
                environment, Identifier.withDefaultNamespace("empty"), 1, 0, true);
        event.registerTest(Identifier.fromNamespaceAndPath("daffodil", "blackened_conduit"),
                data -> new FunctionGameTestInstance(BuiltinTestFunctions.ALWAYS_PASS, data) {
                    @Override
                    public void run(GameTestHelper helper) {
                        assertConduit(helper);
                        helper.succeed();
                    }
                }, testData);
    }

    private static void assertConduit(GameTestHelper helper) {
        assertBlackenedConduitRecipe(helper);

        var conduit = ModBlocks.BLACKENED_CONDUIT.get();
        helper.assertTrue(conduit instanceof ConduitBlock,
                "blackened conduit should retain vanilla conduit block behavior");
        helper.assertTrue(conduit instanceof BlackenedConduitBlock,
                "blackened conduit should support lava logging");
        helper.assertTrue(ModItems.BLACKENED_CONDUIT.get() instanceof BlockItem item && item.getBlock() == conduit,
                "blackened conduit item should place the registered block");
        helper.assertTrue(BlockEntityTypes.CONDUIT.isValid(conduit.defaultBlockState()),
                "blackened conduit should use the vanilla conduit block entity");
        for (Direction direction : Direction.values()) {
            BlockState state = conduit.defaultBlockState();
            helper.assertTrue(state.getIgniteOdds(helper.getLevel(), helper.absolutePos(BlockPos.ZERO), direction) == 0
                            && state.getBurnOdds(helper.getLevel(), helper.absolutePos(BlockPos.ZERO), direction) == 0
                            && !state.ignitedByLava(helper.getLevel(), helper.absolutePos(BlockPos.ZERO), direction),
                    "blackened conduit should neither burn in fire nor ignite from lava");
        }
        helper.assertTrue(BlackenedConduitLogic.isBlackenedConduit(conduit.defaultBlockState()),
                "the custom block should be recognized by the frame rule");
        BlockState[] blackstoneFrameBlocks = {
                Blocks.BLACKSTONE.defaultBlockState(),
                Blocks.GILDED_BLACKSTONE.defaultBlockState(),
                Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS.defaultBlockState(),
                Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState(),
                Blocks.POLISHED_BLACKSTONE.defaultBlockState(),
                Blocks.CHISELED_POLISHED_BLACKSTONE.defaultBlockState()
        };
        for (BlockState frameState : blackstoneFrameBlocks) {
            helper.assertTrue(BlackenedConduitLogic.isBlackstoneFrame(frameState),
                    "all requested blackstone-family blocks should activate the blackened conduit frame");
        }
        helper.assertTrue(!BlackenedConduitLogic.isBlackstoneFrame(Blocks.PRISMARINE.defaultBlockState()),
                "prismarine should not count as a blackened conduit frame block");
        helper.assertTrue(!BlackenedConduitLogic.isLavaActivationPosition(
                        Blocks.WATER.defaultBlockState().getFluidState()),
                "water in the conduit position should not count as lava for activation");
        helper.assertTrue(BlackenedConduitLogic.isLavaActivationPosition(
                        Blocks.LAVA.defaultBlockState().getFluidState()),
                "lava in the conduit position should satisfy the fluid activation check");
        helper.assertTrue(BlackenedConduitLogic.shouldAffectPlayer(conduit.defaultBlockState(), false, true),
                "blackened conduit power should affect players in lava");
        helper.assertTrue(!BlackenedConduitLogic.shouldAffectPlayer(conduit.defaultBlockState(), true, false),
                "blackened conduit power should not affect players only in water or rain");
        helper.assertTrue(BlackenedConduitLogic.shouldAffectPlayer(Blocks.CONDUIT.defaultBlockState(), true, false),
                "vanilla conduit power should continue affecting players in water or rain");
        helper.assertTrue(!BlackenedConduitLogic.shouldAffectPlayer(Blocks.CONDUIT.defaultBlockState(), false, true),
                "vanilla conduit power should not affect players only in lava");
        helper.assertTrue(BlackenedConduitPowerEffect.boostLavaMovementSpeed(0.1F, true, 0) == 0.1F * 4.5F,
                "blackened conduit power should use half its previous movement boost in lava");
        helper.assertTrue(BlackenedConduitPowerEffect.boostLavaMovementSpeed(0.1F, false, 0) == 0.1F,
                "blackened conduit power should not increase movement acceleration outside lava");
        helper.assertTrue(BlackenedConduitPowerEffect.boostLavaMovementSpeed(0.1F, true, 1) == 0.1F * 4.875F,
                "higher Blackened Conduit Power amplifiers should increase the lava movement boost");
        helper.assertTrue(BlackenedConduitPowerEffect.boostLavaSwimSpeed(0.04D, true, true) == 0.08D,
                "Blackened Conduit Power should double upward swimming acceleration in lava");
        helper.assertTrue(BlackenedConduitPowerEffect.boostLavaSwimSpeed(-0.04D, true, true) == -0.08D,
                "Blackened Conduit Power should double downward swimming acceleration in lava");
        helper.assertTrue(BlackenedConduitPowerEffect.boostLavaSwimSpeed(0.04D, true, false) == 0.04D
                        && BlackenedConduitPowerEffect.boostLavaSwimSpeed(-0.04D, true, false) == -0.04D
                        && BlackenedConduitPowerEffect.boostLavaSwimSpeed(0.04D, false, true) == 0.04D
                        && BlackenedConduitPowerEffect.boostLavaSwimSpeed(-0.04D, false, true) == -0.04D,
                "swimming acceleration should remain unchanged without the effect or outside lava");
        helper.assertTrue(BlackenedConduitPowerEffect.shouldRenderFireOverlay(false)
                        && !BlackenedConduitPowerEffect.shouldRenderFireOverlay(true),
                "Blackened Conduit Power should suppress only the fire overlay");

        if (conduit instanceof BlackenedConduitBlock blackenedConduit) {
            BlockPos fluidTestPos = helper.absolutePos(BlockPos.ZERO);
            BlockState emptyConduit = blackenedConduit.defaultBlockState()
                    .setValue(ConduitBlock.WATERLOGGED, false)
                    .setValue(BlackenedConduitBlock.LAVA_LOGGED, false);
            helper.getLevel().setBlock(fluidTestPos, emptyConduit, 3);
            helper.assertTrue(blackenedConduit.canPlaceLiquid(null, helper.getLevel(), fluidTestPos, emptyConduit,
                            Fluids.LAVA.defaultFluidState()),
                    "an empty blackened conduit should accept a lava bucket");
            helper.assertTrue(blackenedConduit.placeLiquid(helper.getLevel(), fluidTestPos, emptyConduit,
                            Fluids.LAVA.defaultFluidState()),
                    "a lava bucket should lava-log the blackened conduit");
            BlockState lavaLogged = helper.getLevel().getBlockState(fluidTestPos);
            helper.assertTrue(lavaLogged.getValue(BlackenedConduitBlock.LAVA_LOGGED)
                            && lavaLogged.getFluidState().is(FluidTags.LAVA),
                    "lava-logged conduit should expose lava as its contained fluid");
            helper.assertTrue(blackenedConduit.pickupBlock(null, helper.getLevel(), fluidTestPos, lavaLogged).is(Items.LAVA_BUCKET),
                    "a lava-logged conduit should return a lava bucket when drained");

            BlockState drainedConduit = helper.getLevel().getBlockState(fluidTestPos);
            helper.assertTrue(blackenedConduit.canPlaceLiquid(null, helper.getLevel(), fluidTestPos, drainedConduit,
                            Fluids.WATER.defaultFluidState()),
                    "an empty blackened conduit should still accept a water bucket");
            helper.assertTrue(blackenedConduit.placeLiquid(helper.getLevel(), fluidTestPos, drainedConduit,
                            Fluids.WATER.defaultFluidState()),
                    "the blackened conduit should retain vanilla waterlogging support");
            BlockState waterLogged = helper.getLevel().getBlockState(fluidTestPos);
            helper.assertTrue(waterLogged.getValue(ConduitBlock.WATERLOGGED)
                            && waterLogged.getFluidState().is(FluidTags.WATER),
                    "waterlogging should remain mutually exclusive with lava logging");
            helper.assertTrue(blackenedConduit.pickupBlock(null, helper.getLevel(), fluidTestPos, waterLogged).is(Items.WATER_BUCKET),
                    "a waterlogged blackened conduit should still return a water bucket when drained");
        }
        helper.assertTrue(Identifier.fromNamespaceAndPath("daffodil", "blackened_conduit_power")
                        .equals(BuiltInRegistries.MOB_EFFECT.getKey(ModEffects.BLACKENED_CONDUIT_POWER.get())),
                "blackened conduit power should be registered");
        helper.assertTrue(BlackenedConduitLogic.effectFor(conduit.defaultBlockState()) == ModEffects.BLACKENED_CONDUIT_POWER,
                "blackened conduits should apply their custom effect");
        helper.assertTrue(BlackenedConduitLogic.effectFor(Blocks.CONDUIT.defaultBlockState()) == MobEffects.CONDUIT_POWER,
                "vanilla conduits should keep applying Conduit Power");
    }

    private static void assertBlackenedConduitRecipe(GameTestHelper helper) {
        List<ItemStack> grid = List.of(
                new ItemStack(Items.MAGMA_CREAM), new ItemStack(Items.MAGMA_CREAM), new ItemStack(Items.MAGMA_CREAM),
                new ItemStack(Items.MAGMA_CREAM), new ItemStack(ModItems.BLACKENED_HEART_OF_THE_SEA.get()), new ItemStack(Items.MAGMA_CREAM),
                new ItemStack(Items.MAGMA_CREAM), new ItemStack(Items.MAGMA_CREAM), new ItemStack(Items.MAGMA_CREAM));
        CraftingInput input = CraftingInput.of(3, 3, grid);
        Optional<RecipeHolder<CraftingRecipe>> recipe = helper.getLevel().recipeAccess()
                .getRecipeFor(RecipeType.CRAFTING, input, helper.getLevel());
        helper.assertTrue(recipe.isPresent(), "the blackened conduit recipe should accept a magma-cream ring around its heart");
        ItemStack result = recipe.map(holder -> holder.value().assemble(input)).orElse(ItemStack.EMPTY);
        helper.assertTrue(result.is(ModItems.BLACKENED_CONDUIT.get()),
                "the blackened heart and magma cream recipe should produce a Blackened Conduit");
    }
}