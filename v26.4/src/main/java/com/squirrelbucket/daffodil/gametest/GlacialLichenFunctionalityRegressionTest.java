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
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.GlowLichenBlock;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;

public final class GlacialLichenFunctionalityRegressionTest {
    private GlacialLichenFunctionalityRegressionTest() {}

    public static void register(RegisterGameTestsEvent event) {
        Holder<TestEnvironmentDefinition<?>> environment = event.registerEnvironment(
                Identifier.fromNamespaceAndPath("daffodil", "glacial_lichen_functionality_regression"));
        TestData<Holder<TestEnvironmentDefinition<?>>> testData = new TestData<>(
                environment, Identifier.withDefaultNamespace("empty"), 1, 0, true);
        event.registerTest(Identifier.fromNamespaceAndPath("daffodil", "glacial_lichen_behavior"),
                data -> new FunctionGameTestInstance(BuiltinTestFunctions.ALWAYS_PASS, data) {
                    @Override
                    public void run(GameTestHelper helper) {
                        helper.assertTrue(ModBlocks.GLACIAL_LICHEN.get() instanceof GlowLichenBlock,
                                "Glacial Lichen should use vanilla glow-lichen behavior");
                        helper.assertTrue(ModItems.GLACIAL_LICHEN_ITEM.get() instanceof BlockItem blockItem
                                        && blockItem.getBlock() == ModBlocks.GLACIAL_LICHEN.get(),
                                "Glacial Lichen should have its matching placeable block item");
                        var defaultState = ModBlocks.GLACIAL_LICHEN.get().defaultBlockState();
                        helper.assertTrue(defaultState.getLightEmission() == 8,
                                "Glacial Lichen should emit one more light level than glow lichen");
                        helper.assertTrue(defaultState.hasProperty(BlockStateProperties.WATERLOGGED),
                                "Glacial Lichen should retain glow lichen waterlogging behavior");
                        helper.succeed();
                    }
                }, testData);
    }
}