package com.squirrelbucket.daffodil.gametest;

import com.squirrelbucket.daffodil.core.ModItems;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.component.DataComponents;
import net.minecraft.gametest.framework.BuiltinTestFunctions;
import net.minecraft.gametest.framework.FunctionGameTestInstance;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.item.equipment.Equippable;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;

public final class LlamaCarpetFunctionalityRegressionTest {
    private LlamaCarpetFunctionalityRegressionTest() {}

    public static void register(RegisterGameTestsEvent event) {
        Holder<TestEnvironmentDefinition<?>> environment = event.registerEnvironment(
                Identifier.fromNamespaceAndPath("daffodil", "llama_carpet_functionality_regression"));
        TestData<Holder<TestEnvironmentDefinition<?>>> testData = new TestData<>(
                environment, Identifier.withDefaultNamespace("empty"), 1, 0, true);
        event.registerTest(Identifier.fromNamespaceAndPath("daffodil", "llama_carpets"),
                data -> new FunctionGameTestInstance(BuiltinTestFunctions.ALWAYS_PASS, data) {
                    @Override
                    public void run(GameTestHelper helper) {
                        assertCarpet(helper, ModItems.DAFFODIL_CARPET_ITEM.get(), "daffodil_carpet");
                        assertCarpet(helper, ModItems.BURGUNDY_CARPET_ITEM.get(), "burgundy_carpet");
                        assertCarpet(helper, ModItems.SCARLET_CARPET_ITEM.get(), "scarlet_carpet");
                        assertCarpet(helper, ModItems.PLUM_CARPET_ITEM.get(), "plum_carpet");
                        assertCarpet(helper, ModItems.MINT_GREEN_CARPET_ITEM.get(), "mint_green_carpet");
                        assertCarpet(helper, ModItems.CORAL_CARPET_ITEM.get(), "coral_carpet");
                        helper.succeed();
                    }
                }, testData);
    }

    private static void assertCarpet(GameTestHelper helper, Item item, String assetName) {
        ItemStack stack = new ItemStack(item);
        Equippable equippable = stack.get(DataComponents.EQUIPPABLE);
        helper.assertTrue(equippable != null, assetName + " should be equippable");
        if (equippable == null) {
            return;
        }

        ResourceKey<EquipmentAsset> expectedAsset = ResourceKey.create(EquipmentAssets.ROOT_ID,
                Identifier.fromNamespaceAndPath("daffodil", assetName));
        boolean llamaAllowed = equippable.canBeEquippedBy(
                BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.LLAMA));
        boolean traderLlamaAllowed = equippable.canBeEquippedBy(
                BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.TRADER_LLAMA));
        helper.assertTrue(equippable.slot() == EquipmentSlot.BODY
                        && expectedAsset.equals(equippable.assetId().orElse(null))
                        && llamaAllowed
                        && traderLlamaAllowed
                        && equippable.equipOnInteract()
                        && equippable.canBeSheared()
                        && equippable.equipSound().orElse(null).equals(SoundEvents.LLAMA_SWAG)
                        && equippable.shearingSound().orElse(null).equals(SoundEvents.LLAMA_CARPET_UNEQUIP),
                assetName + " should match vanilla llama carpet equipment behavior; actual: " + equippable
                        + ", expected asset: " + expectedAsset + ", llama allowed: " + llamaAllowed
                        + ", trader llama allowed: " + traderLlamaAllowed);
    }
}