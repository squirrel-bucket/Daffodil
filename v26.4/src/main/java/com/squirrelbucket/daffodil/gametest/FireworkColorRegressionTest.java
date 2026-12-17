package com.squirrelbucket.daffodil.gametest;

import com.squirrelbucket.daffodil.client.CustomDyeColors;
import com.squirrelbucket.daffodil.core.ModItems;
import com.squirrelbucket.daffodil.core.VanillaDyeColors;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.component.DataComponents;
import net.minecraft.gametest.framework.BuiltinTestFunctions;
import net.minecraft.gametest.framework.FunctionGameTestInstance;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.FireworkExplosion;
import net.minecraft.world.item.component.Fireworks;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public final class FireworkColorRegressionTest {
    private FireworkColorRegressionTest() {}

    public static void register(RegisterGameTestsEvent event) {
        Holder<TestEnvironmentDefinition<?>> environment = event.registerEnvironment(
                Identifier.fromNamespaceAndPath("daffodil", "firework_color_regression"));
        TestData<Holder<TestEnvironmentDefinition<?>>> testData = new TestData<>(
                environment, Identifier.withDefaultNamespace("empty"), 1, 0, true);
        event.registerTest(Identifier.fromNamespaceAndPath("daffodil", "custom_firework_colors"),
                data -> new FunctionGameTestInstance(BuiltinTestFunctions.ALWAYS_PASS, data) {
                    @Override
                    public void run(GameTestHelper helper) {
                        assertColor(helper, ModItems.DAFFODIL_DYE.get(), CustomDyeColors.DAFFODIL, true);
                        assertColor(helper, ModItems.BURGUNDY_DYE.get(), CustomDyeColors.BURGUNDY, false);
                        assertColor(helper, ModItems.SCARLET_DYE.get(), CustomDyeColors.SCARLET, false);
                        assertColor(helper, ModItems.PLUM_DYE.get(), CustomDyeColors.PLUM, false);
                        assertColor(helper, ModItems.MINT_GREEN_DYE.get(), CustomDyeColors.MINT_GREEN, false);
                        assertColor(helper, ModItems.CORAL_DYE.get(), CustomDyeColors.CORAL, false);
                        assertCarrierColorsRemainVanilla(helper);
                        assertCoralCarrierRemainsVanilla(helper);
                        helper.succeed();
                    }
                }, testData);
    }

    private static void assertColor(GameTestHelper helper, Item dye, CustomDyeColors customColor,
                                    boolean checkModifiers) {
        List<ItemStack> starIngredients = new ArrayList<>(List.of(
                new ItemStack(Items.GUNPOWDER), new ItemStack(dye)));
        if (checkModifiers) {
            starIngredients.add(new ItemStack(Items.GOLD_NUGGET));
            starIngredients.add(new ItemStack(Items.DIAMOND));
            starIngredients.add(new ItemStack(Items.GLOWSTONE_DUST));
        }

        ItemStack star = craft(helper, starIngredients);
        helper.assertTrue(star.is(Items.FIREWORK_STAR), customColor.getSerializedName() + " dye should craft a firework star");
        FireworkExplosion explosion = star.get(DataComponents.FIREWORK_EXPLOSION);
        helper.assertTrue(explosion != null, customColor.getSerializedName() + " star should store an explosion");
        if (explosion == null) {
            return;
        }

        int expectedColor = customColor.getRgb() & 0x00FFFFFF;
        helper.assertTrue(explosion.colors().size() == 1 && explosion.colors().getInt(0) == expectedColor,
                customColor.getSerializedName() + " star should store its RGB particle color");
        if (checkModifiers) {
            helper.assertTrue(explosion.shape() == FireworkExplosion.Shape.STAR
                            && explosion.hasTrail() && explosion.hasTwinkle(),
                    "custom color conversion should preserve vanilla star shape and effects");
        }

        ItemStack fadedStar = craft(helper, List.of(star.copy(), new ItemStack(dye)));
        FireworkExplosion fadedExplosion = fadedStar.get(DataComponents.FIREWORK_EXPLOSION);
        helper.assertTrue(fadedExplosion != null && fadedExplosion.fadeColors().size() == 1
                        && fadedExplosion.fadeColors().getInt(0) == expectedColor,
                customColor.getSerializedName() + " dye should set the custom fade particle color");
        if (fadedExplosion != null) {
            assertFadeTooltip(helper, fadedExplosion, customColor);
        }

        ItemStack rocket = craft(helper, List.of(
                new ItemStack(Items.PAPER), new ItemStack(Items.GUNPOWDER), fadedStar.copy()));
        Fireworks fireworks = rocket.get(DataComponents.FIREWORKS);
        helper.assertTrue(rocket.is(Items.FIREWORK_ROCKET) && fireworks != null
                        && fireworks.explosions().size() == 1
                        && fireworks.explosions().getFirst().colors().size() == 1
                        && fireworks.explosions().getFirst().fadeColors().size() == 1
                        && fireworks.explosions().getFirst().colors().getInt(0) == expectedColor
                        && fireworks.explosions().getFirst().fadeColors().getInt(0) == expectedColor,
                customColor.getSerializedName() + " star should transfer its color to the rocket explosion");
        if (fireworks != null && !fireworks.explosions().isEmpty()) {
            assertFadeTooltip(helper, fireworks.explosions().getFirst(), customColor);
        }
    }

    private static void assertFadeTooltip(GameTestHelper helper, FireworkExplosion explosion,
                                          CustomDyeColors customColor) {
        List<Component> tooltip = new ArrayList<>();
        explosion.addAdditionalTooltip(tooltip::add);
        String colorName = Component.translatable("color.daffodil." + customColor.getSerializedName()).getString();
        helper.assertTrue(tooltip.stream().anyMatch(line -> line.getString().contains("Fade to " + colorName)),
                "firework fade tooltip should use the " + customColor.getSerializedName() + " color name");
    }

    private static ItemStack craft(GameTestHelper helper, List<ItemStack> ingredients) {
        List<ItemStack> grid = new ArrayList<>(ingredients);
        while (grid.size() < 9) {
            grid.add(ItemStack.EMPTY);
        }
        CraftingInput input = CraftingInput.of(3, 3, grid);
        Optional<RecipeHolder<CraftingRecipe>> recipe = helper.getLevel().recipeAccess()
                .getRecipeFor(RecipeType.CRAFTING, input, helper.getLevel());
        helper.assertTrue(recipe.isPresent(), "expected a matching vanilla firework crafting recipe");
        return recipe.map(holder -> holder.value().assemble(input)).orElse(ItemStack.EMPTY);
    }

    private static void assertCarrierColorsRemainVanilla(GameTestHelper helper) {
        ItemStack star = craft(helper, List.of(
                new ItemStack(Items.GUNPOWDER),
                new ItemStack(ModItems.DAFFODIL_DYE.get()), new ItemStack(vanillaDye("yellow")),
                new ItemStack(ModItems.BURGUNDY_DYE.get()), new ItemStack(vanillaDye("brown")),
                new ItemStack(ModItems.SCARLET_DYE.get()), new ItemStack(vanillaDye("red")),
                new ItemStack(ModItems.PLUM_DYE.get()), new ItemStack(vanillaDye("purple")),
                new ItemStack(ModItems.MINT_GREEN_DYE.get()), new ItemStack(vanillaDye("lime"))));
        FireworkExplosion explosion = star.get(DataComponents.FIREWORK_EXPLOSION);
        helper.assertTrue(explosion != null && explosion.colors().size() == 10
                        && explosion.colors().getInt(0) == (CustomDyeColors.DAFFODIL.getRgb() & 0x00FFFFFF)
                        && explosion.colors().getInt(1) == VanillaDyeColors.fireworkColor(DyeColor.YELLOW)
                        && explosion.colors().getInt(2) == (CustomDyeColors.BURGUNDY.getRgb() & 0x00FFFFFF)
                        && explosion.colors().getInt(3) == VanillaDyeColors.fireworkColor(DyeColor.BROWN)
                        && explosion.colors().getInt(4) == (CustomDyeColors.SCARLET.getRgb() & 0x00FFFFFF)
                        && explosion.colors().getInt(5) == VanillaDyeColors.fireworkColor(DyeColor.RED)
                        && explosion.colors().getInt(6) == (CustomDyeColors.PLUM.getRgb() & 0x00FFFFFF)
                        && explosion.colors().getInt(7) == VanillaDyeColors.fireworkColor(DyeColor.PURPLE)
                        && explosion.colors().getInt(8) == (CustomDyeColors.MINT_GREEN.getRgb() & 0x00FFFFFF)
                        && explosion.colors().getInt(9) == VanillaDyeColors.fireworkColor(DyeColor.LIME),
                "custom colors should not replace vanilla dyes that share their carrier colors");
    }

    private static void assertCoralCarrierRemainsVanilla(GameTestHelper helper) {
        ItemStack star = craft(helper, List.of(new ItemStack(Items.GUNPOWDER),
                new ItemStack(ModItems.CORAL_DYE.get()), new ItemStack(vanillaDye("orange"))));
        FireworkExplosion explosion = star.get(DataComponents.FIREWORK_EXPLOSION);
        helper.assertTrue(explosion != null && explosion.colors().size() == 2
                        && explosion.colors().getInt(0) == (CustomDyeColors.CORAL.getRgb() & 0x00FFFFFF)
                        && explosion.colors().getInt(1) == VanillaDyeColors.fireworkColor(DyeColor.ORANGE),
                "Coral's Orange carrier must not replace the vanilla Orange firework color");
    }

    private static Item vanillaDye(String color) {
        return BuiltInRegistries.ITEM.getValue(Identifier.withDefaultNamespace(color + "_dye"));
    }
}