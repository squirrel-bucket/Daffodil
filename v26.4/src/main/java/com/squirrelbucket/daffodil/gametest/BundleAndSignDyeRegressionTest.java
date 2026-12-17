package com.squirrelbucket.daffodil.gametest;

import com.squirrelbucket.daffodil.client.CustomDyeColors;
import com.squirrelbucket.daffodil.core.CustomDyeItem;
import com.squirrelbucket.daffodil.core.CustomSignTextColor;
import com.squirrelbucket.daffodil.core.ModItems;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.gametest.framework.BuiltinTestFunctions;
import net.minecraft.gametest.framework.FunctionGameTestInstance;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.BundleItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.BundleContents;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.entity.SignText;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;

import java.util.List;
import java.util.Optional;

public final class BundleAndSignDyeRegressionTest {
    private static final CustomDyeColors[] COLORS = CustomDyeColors.values();

    private BundleAndSignDyeRegressionTest() {}

    public static void register(RegisterGameTestsEvent event) {
        Holder<TestEnvironmentDefinition<?>> environment = event.registerEnvironment(
                Identifier.fromNamespaceAndPath("daffodil", "bundle_sign_dye_regression"));
        TestData<Holder<TestEnvironmentDefinition<?>>> testData = new TestData<>(
                environment, Identifier.withDefaultNamespace("empty"), 1, 0, true);
        event.registerTest(Identifier.fromNamespaceAndPath("daffodil", "custom_bundles_and_sign_dyes"),
                data -> new FunctionGameTestInstance(BuiltinTestFunctions.ALWAYS_PASS, data) {
                    @Override
                    public void run(GameTestHelper helper) {
                        assertBundleRecipes(helper);
                        assertCustomSignColors(helper);
                        helper.succeed();
                    }
                }, testData);
    }

    private static void assertBundleRecipes(GameTestHelper helper) {
        List<Item> dyeItems = List.of(ModItems.DAFFODIL_DYE.get(), ModItems.BURGUNDY_DYE.get(),
                ModItems.SCARLET_DYE.get(), ModItems.PLUM_DYE.get(), ModItems.MINT_GREEN_DYE.get(),
                ModItems.CORAL_DYE.get());
        List<Item> bundleItems = List.of(ModItems.DAFFODIL_BUNDLE.get(), ModItems.BURGUNDY_BUNDLE.get(),
                ModItems.SCARLET_BUNDLE.get(), ModItems.PLUM_BUNDLE.get(), ModItems.MINT_GREEN_BUNDLE.get(),
                ModItems.CORAL_BUNDLE.get());
        for (int i = 0; i < COLORS.length; i++) {
            Item bundleItem = bundleItems.get(i);
            Item dyeItem = dyeItems.get(i);
            helper.assertTrue(bundleItem instanceof BundleItem, COLORS[i] + " bundle should use vanilla BundleItem behavior");
            helper.assertTrue(bundleItem.getDefaultMaxStackSize() == 1,
                    COLORS[i] + " bundle should have vanilla's single-item stack size");
            helper.assertTrue(new ItemStack(bundleItem).has(DataComponents.BUNDLE_CONTENTS),
                    COLORS[i] + " bundle should have vanilla bundle contents");

            ItemStack inputBundle = new ItemStack(Items.BUNDLE);
            BundleContents.Mutable contents = BundleContents.EMPTY.asMutable();
            contents.tryInsert(new ItemStack(Items.DIAMOND, 3));
            BundleContents expectedContents = contents.toImmutable();
            inputBundle.set(DataComponents.BUNDLE_CONTENTS, expectedContents);
            ItemStack result = craftBundle(helper, inputBundle, new ItemStack(dyeItem));
            helper.assertTrue(result.is(bundleItem), COLORS[i] + " dye should craft its matching bundle");
            helper.assertTrue(expectedContents.equals(result.get(DataComponents.BUNDLE_CONTENTS)),
                    "dyeing a bundle should preserve its stored items");
        }

        ItemStack recolored = craftBundle(helper, new ItemStack(ModItems.DAFFODIL_BUNDLE.get()),
                new ItemStack(ModItems.MINT_GREEN_DYE.get()));
        helper.assertTrue(recolored.is(ModItems.MINT_GREEN_BUNDLE.get()),
                "custom bundles should be included in the vanilla bundle tag for recoloring");
    }

    private static ItemStack craftBundle(GameTestHelper helper, ItemStack bundle, ItemStack dye) {
        CraftingInput input = CraftingInput.of(2, 2,
                List.of(bundle, dye, ItemStack.EMPTY, ItemStack.EMPTY));
        Optional<RecipeHolder<CraftingRecipe>> recipe = helper.getLevel().recipeAccess()
                .getRecipeFor(RecipeType.CRAFTING, input, helper.getLevel());
        helper.assertTrue(recipe.isPresent(), "expected a matching custom bundle transmute recipe");
        return recipe.map(holder -> holder.value().assemble(input)).orElse(ItemStack.EMPTY);
    }

    private static void assertCustomSignColors(GameTestHelper helper) {
        for (CustomDyeColors customColor : COLORS) {
            SignText signText = CustomSignTextColor.withColor(SignText.EMPTY, customColor);
            TextColor rawColor = signText.getMessages(false).getFirst().getStyle().getColor();
            TextColor filteredColor = signText.getMessages(true).getFirst().getStyle().getColor();
            int expectedRgb = customColor.getRgb() & 0x00FFFFFF;
            helper.assertTrue(signText.getColor() == customColor.getVanillaCarrier(),
                    customColor + " sign text should retain a vanilla-compatible color value");
            helper.assertTrue(rawColor != null && rawColor.getValue() == expectedRgb,
                    customColor + " should apply its RGB to raw sign text");
            helper.assertTrue(filteredColor != null && filteredColor.getValue() == expectedRgb,
                    customColor + " should apply its RGB to filtered sign text");
            helper.assertTrue(itemFor(customColor) instanceof CustomDyeItem,
                    customColor + " dye should remain a vanilla sign applicator");
        }
    }

    private static Item itemFor(CustomDyeColors color) {
        return switch (color) {
            case DAFFODIL -> ModItems.DAFFODIL_DYE.get();
            case BURGUNDY -> ModItems.BURGUNDY_DYE.get();
            case SCARLET -> ModItems.SCARLET_DYE.get();
            case PLUM -> ModItems.PLUM_DYE.get();
            case MINT_GREEN -> ModItems.MINT_GREEN_DYE.get();
            case CORAL -> ModItems.CORAL_DYE.get();
        };
    }
}