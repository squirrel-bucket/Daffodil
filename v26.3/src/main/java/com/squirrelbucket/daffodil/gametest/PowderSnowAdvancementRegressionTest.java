package com.squirrelbucket.daffodil.gametest;

import com.squirrelbucket.daffodil.core.PermafrostPowderSnowAdvancement;
import net.minecraft.core.Holder;
import net.minecraft.gametest.framework.BuiltinTestFunctions;
import net.minecraft.gametest.framework.FunctionGameTestInstance;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;

public final class PowderSnowAdvancementRegressionTest {
    private PowderSnowAdvancementRegressionTest() {}

    public static void register(RegisterGameTestsEvent event) {
        Holder<TestEnvironmentDefinition<?>> environment = event.registerEnvironment(
                Identifier.fromNamespaceAndPath("daffodil", "powder_snow_advancement_regression"));
        TestData<Holder<TestEnvironmentDefinition<?>>> testData = new TestData<>(
                environment, Identifier.withDefaultNamespace("empty"), 1, 0, true);
        event.registerTest(Identifier.fromNamespaceAndPath("daffodil", "powder_snow_advancement_replacement"),
                data -> new FunctionGameTestInstance(BuiltinTestFunctions.ALWAYS_PASS, data) {
                    @Override
                    public void run(GameTestHelper helper) {
                        Identifier unrelatedAdvancement = Identifier.fromNamespaceAndPath("minecraft", "story/root");

                        helper.assertTrue(PermafrostPowderSnowAdvancement.shouldBlockAward(
                                        PermafrostPowderSnowAdvancement.VANILLA_ADVANCEMENT_ID),
                                "the vanilla Powder Snow advancement must never be awarded");
                        helper.assertTrue(!PermafrostPowderSnowAdvancement.shouldBlockAward(
                                        PermafrostPowderSnowAdvancement.CUSTOM_ADVANCEMENT_ID),
                                "the Daffodil replacement advancement must remain awardable");
                        helper.assertTrue(!PermafrostPowderSnowAdvancement.shouldBlockAward(unrelatedAdvancement),
                                "the safeguard must not affect unrelated advancements");
                        helper.succeed();
                    }
                }, testData);
    }
}