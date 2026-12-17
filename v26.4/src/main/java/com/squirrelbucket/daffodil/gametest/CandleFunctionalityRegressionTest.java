package com.squirrelbucket.daffodil.gametest;

import com.squirrelbucket.daffodil.core.ModBlocks;
import com.squirrelbucket.daffodil.core.ModItems;
import net.minecraft.core.Holder;
import net.minecraft.gametest.framework.BuiltinTestFunctions;
import net.minecraft.gametest.framework.FunctionGameTestInstance;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CandleBlock;
import net.minecraft.world.level.block.CandleCakeBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;

public final class CandleFunctionalityRegressionTest {
    private CandleFunctionalityRegressionTest() {}

    public static void register(RegisterGameTestsEvent event) {
        Holder<TestEnvironmentDefinition<?>> environment = event.registerEnvironment(
                Identifier.fromNamespaceAndPath("daffodil", "candle_functionality_regression"));
        TestData<Holder<TestEnvironmentDefinition<?>>> testData = new TestData<>(
                environment, Identifier.withDefaultNamespace("empty"), 1, 0, true);
        event.registerTest(Identifier.fromNamespaceAndPath("daffodil", "custom_candles"),
                data -> new FunctionGameTestInstance(BuiltinTestFunctions.ALWAYS_PASS, data) {
                    @Override
                    public void run(GameTestHelper helper) {
                        assertCandle(helper, ModBlocks.DAFFODIL_CANDLE.get(), ModItems.DAFFODIL_CANDLE_ITEM.get(), ModBlocks.DAFFODIL_CANDLE_CAKE.get(), "daffodil_candle");
                        assertCandle(helper, ModBlocks.BURGUNDY_CANDLE.get(), ModItems.BURGUNDY_CANDLE_ITEM.get(), ModBlocks.BURGUNDY_CANDLE_CAKE.get(), "burgundy_candle");
                        assertCandle(helper, ModBlocks.SCARLET_CANDLE.get(), ModItems.SCARLET_CANDLE_ITEM.get(), ModBlocks.SCARLET_CANDLE_CAKE.get(), "scarlet_candle");
                        assertCandle(helper, ModBlocks.PLUM_CANDLE.get(), ModItems.PLUM_CANDLE_ITEM.get(), ModBlocks.PLUM_CANDLE_CAKE.get(), "plum_candle");
                        assertCandle(helper, ModBlocks.MINT_GREEN_CANDLE.get(), ModItems.MINT_GREEN_CANDLE_ITEM.get(), ModBlocks.MINT_GREEN_CANDLE_CAKE.get(), "mint_green_candle");
                        assertCandle(helper, ModBlocks.CORAL_CANDLE.get(), ModItems.CORAL_CANDLE_ITEM.get(), ModBlocks.CORAL_CANDLE_CAKE.get(), "coral_candle");
                        helper.succeed();
                    }
                }, testData);
    }

    private static void assertCandle(GameTestHelper helper, Block block, Item item, Block candleCakeBlock, String name) {
        helper.assertTrue(block instanceof CandleBlock, name + " should use vanilla candle behavior");
        BlockState state = block.defaultBlockState();
        helper.assertTrue(state.getValue(BlockStateProperties.CANDLES) == 1
                        && !state.getValue(BlockStateProperties.LIT)
                        && !state.getValue(BlockStateProperties.WATERLOGGED),
                name + " should have vanilla default states");
        helper.assertTrue(state.is(BlockTags.CANDLES), name + " should be in the vanilla candle block tag");
        helper.assertTrue(new ItemStack(item).is(ItemTags.CANDLES), name + " should be in the vanilla candle item tag");
        BlockState candleCake = CandleCakeBlock.byCandle((CandleBlock) block);
        helper.assertTrue(candleCake.is(candleCakeBlock), name + " should map to its matching candle cake");
    }
}