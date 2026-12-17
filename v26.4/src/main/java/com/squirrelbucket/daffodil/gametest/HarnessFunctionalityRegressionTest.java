package com.squirrelbucket.daffodil.gametest;

import com.squirrelbucket.daffodil.core.ModItems;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.gametest.framework.BuiltinTestFunctions;
import net.minecraft.gametest.framework.FunctionGameTestInstance;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.item.equipment.Equippable;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;

public final class HarnessFunctionalityRegressionTest {
    private HarnessFunctionalityRegressionTest() {}

    public static void register(RegisterGameTestsEvent event) {
        Holder<TestEnvironmentDefinition<?>> environment = event.registerEnvironment(
                Identifier.fromNamespaceAndPath("daffodil", "harness_functionality_regression"));
        TestData<Holder<TestEnvironmentDefinition<?>>> testData = new TestData<>(
                environment, Identifier.withDefaultNamespace("empty"), 1, 0, true);
        event.registerTest(Identifier.fromNamespaceAndPath("daffodil", "custom_harnesses"),
                data -> new FunctionGameTestInstance(BuiltinTestFunctions.ALWAYS_PASS, data) {
                    @Override
                    public void run(GameTestHelper helper) {
                        assertHarness(helper, ModItems.DAFFODIL_HARNESS.get(), "daffodil_harness");
                        assertHarness(helper, ModItems.BURGUNDY_HARNESS.get(), "burgundy_harness");
                        assertHarness(helper, ModItems.SCARLET_HARNESS.get(), "scarlet_harness");
                        assertHarness(helper, ModItems.PLUM_HARNESS.get(), "plum_harness");
                        assertHarness(helper, ModItems.MINT_GREEN_HARNESS.get(), "mint_green_harness");
                        assertHarness(helper, ModItems.CORAL_HARNESS.get(), "coral_harness");
                        helper.succeed();
                    }
                }, testData);
    }

    private static void assertHarness(GameTestHelper helper, Item item, String assetName) {
        ItemStack stack = new ItemStack(item);
        Equippable equippable = stack.get(DataComponents.EQUIPPABLE);
        helper.assertTrue(equippable != null, assetName + " should be equippable");
        if (equippable == null) {
            return;
        }

        ResourceKey<EquipmentAsset> expectedAsset = ResourceKey.create(EquipmentAssets.ROOT_ID,
                Identifier.fromNamespaceAndPath("daffodil", assetName));
        helper.assertTrue(equippable.slot() == EquipmentSlot.BODY
                        && expectedAsset.equals(equippable.assetId().orElse(null))
                        && equippable.equipOnInteract()
                        && equippable.canBeSheared()
                        && equippable.dispensable(),
                assetName + " should use its body asset and vanilla harness interactions");
    }
}