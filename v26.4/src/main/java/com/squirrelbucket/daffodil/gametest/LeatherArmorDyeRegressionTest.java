package com.squirrelbucket.daffodil.gametest;

import com.squirrelbucket.daffodil.client.CustomDyeColors;
import com.squirrelbucket.daffodil.core.ModItems;
import com.squirrelbucket.daffodil.core.VanillaDyeColors;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.gametest.framework.BuiltinTestFunctions;
import net.minecraft.gametest.framework.FunctionGameTestInstance;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.DyedItemColor;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public final class LeatherArmorDyeRegressionTest {
    private LeatherArmorDyeRegressionTest() {}

    public static void register(RegisterGameTestsEvent event) {
        Holder<TestEnvironmentDefinition<?>> environment = event.registerEnvironment(
                Identifier.fromNamespaceAndPath("daffodil", "leather_armor_dye_regression"));
        TestData<Holder<TestEnvironmentDefinition<?>>> testData = new TestData<>(
                environment, Identifier.withDefaultNamespace("empty"), 1, 0, true);
        event.registerTest(Identifier.fromNamespaceAndPath("daffodil", "custom_leather_armor_dyes"),
                data -> new FunctionGameTestInstance(BuiltinTestFunctions.ALWAYS_PASS, data) {
                    @Override
                    public void run(GameTestHelper helper) {
                        assertCustomColor(helper, ModItems.DAFFODIL_DYE.get(), CustomDyeColors.DAFFODIL,
                                Items.LEATHER_HELMET);
                        assertCustomColor(helper, ModItems.BURGUNDY_DYE.get(), CustomDyeColors.BURGUNDY,
                                Items.LEATHER_CHESTPLATE);
                        assertCustomColor(helper, ModItems.SCARLET_DYE.get(), CustomDyeColors.SCARLET,
                                Items.LEATHER_LEGGINGS);
                        assertCustomColor(helper, ModItems.PLUM_DYE.get(), CustomDyeColors.PLUM,
                                Items.LEATHER_BOOTS);
                        assertCustomColor(helper, ModItems.MINT_GREEN_DYE.get(), CustomDyeColors.MINT_GREEN,
                                Items.LEATHER_HORSE_ARMOR);
                        assertCustomColor(helper, ModItems.CORAL_DYE.get(), CustomDyeColors.CORAL,
                                Items.LEATHER_HELMET);
                        assertMixedCustomAndVanillaDyes(helper);
                        assertExistingDyeColorIsPreservedInMix(helper);
                        assertVanillaDyeColorIsUnchanged(helper);
                        helper.succeed();
                    }
                }, testData);
    }

    private static void assertCustomColor(GameTestHelper helper, Item dye, CustomDyeColors customColor,
                                          Item armorItem) {
        ItemStack result = craft(helper, List.of(new ItemStack(armorItem), new ItemStack(dye)));
        DyedItemColor dyedColor = result.get(DataComponents.DYED_COLOR);
        helper.assertTrue(result.is(armorItem) && dyedColor != null
                        && dyedColor.rgb() == (customColor.getRgb() & 0x00FFFFFF),
                customColor.getSerializedName() + " dye should apply its own RGB to " + armorItem);
    }

    private static void assertMixedCustomAndVanillaDyes(GameTestHelper helper) {
        int expected = expectedMix(null, CustomDyeColors.BURGUNDY.getRgb(), VanillaDyeColors.textureDiffuseColor(DyeColor.BLUE));
        ItemStack result = craft(helper, List.of(new ItemStack(Items.LEATHER_CHESTPLATE),
                new ItemStack(ModItems.BURGUNDY_DYE.get()), new ItemStack(vanillaDye("blue"))));
        DyedItemColor dyedColor = result.get(DataComponents.DYED_COLOR);
        helper.assertTrue(dyedColor != null && dyedColor.rgb() == expected,
                "custom and vanilla dyes should blend using both dyes' actual colors");
    }

    private static void assertExistingDyeColorIsPreservedInMix(GameTestHelper helper) {
        ItemStack armor = new ItemStack(Items.LEATHER_BOOTS);
        DyedItemColor previousColor = new DyedItemColor(0x00345678);
        armor.set(DataComponents.DYED_COLOR, previousColor);
        int expected = expectedMix(previousColor.rgb(), CustomDyeColors.PLUM.getRgb());
        ItemStack result = craft(helper, List.of(armor, new ItemStack(ModItems.PLUM_DYE.get())));
        DyedItemColor dyedColor = result.get(DataComponents.DYED_COLOR);
        helper.assertTrue(dyedColor != null && dyedColor.rgb() == expected,
                "dyeing already-colored leather armor should include its existing color in the mix");
    }

    private static void assertVanillaDyeColorIsUnchanged(GameTestHelper helper) {
        ItemStack result = craft(helper, List.of(
                new ItemStack(Items.LEATHER_BOOTS), new ItemStack(vanillaDye("red"))));
        DyedItemColor expected = DyedItemColor.applyDyes((DyedItemColor) null, List.of(DyeColor.RED));
        DyedItemColor actual = result.get(DataComponents.DYED_COLOR);
        helper.assertTrue(actual != null && actual.equals(expected),
                "vanilla dye recipes should retain their original vanilla color");
    }

    private static int expectedMix(Integer existingColor, int... dyeColors) {
        int redTotal = 0;
        int greenTotal = 0;
        int blueTotal = 0;
        int intensityTotal = 0;
        int colorCount = 0;
        if (existingColor != null) {
            int red = existingColor >> 16 & 255;
            int green = existingColor >> 8 & 255;
            int blue = existingColor & 255;
            redTotal += red;
            greenTotal += green;
            blueTotal += blue;
            intensityTotal += Math.max(red, Math.max(green, blue));
            colorCount++;
        }
        for (int color : dyeColors) {
            int red = color >> 16 & 255;
            int green = color >> 8 & 255;
            int blue = color & 255;
            redTotal += red;
            greenTotal += green;
            blueTotal += blue;
            intensityTotal += Math.max(red, Math.max(green, blue));
            colorCount++;
        }

        int red = redTotal / colorCount;
        int green = greenTotal / colorCount;
        int blue = blueTotal / colorCount;
        float averageIntensity = (float) intensityTotal / colorCount;
        int resultIntensity = Math.max(red, Math.max(green, blue));
        red = (int) (red * averageIntensity / resultIntensity);
        green = (int) (green * averageIntensity / resultIntensity);
        blue = (int) (blue * averageIntensity / resultIntensity);
        return red << 16 | green << 8 | blue;
    }

    private static ItemStack craft(GameTestHelper helper, List<ItemStack> ingredients) {
        List<ItemStack> grid = new ArrayList<>(ingredients);
        while (grid.size() < 9) {
            grid.add(ItemStack.EMPTY);
        }
        CraftingInput input = CraftingInput.of(3, 3, grid);
        Optional<RecipeHolder<CraftingRecipe>> recipe = helper.getLevel().recipeAccess()
                .getRecipeFor(RecipeType.CRAFTING, input, helper.getLevel());
        helper.assertTrue(recipe.isPresent(), "expected a matching vanilla leather armor dye recipe");
        return recipe.map(holder -> holder.value().assemble(input)).orElse(ItemStack.EMPTY);
    }

    private static Item vanillaDye(String color) {
        return net.minecraft.core.registries.BuiltInRegistries.ITEM.getValue(
                Identifier.withDefaultNamespace(color + "_dye"));
    }
}