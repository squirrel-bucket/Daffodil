package com.squirrelbucket.daffodil.gametest;

import com.squirrelbucket.daffodil.client.CustomDyeColors;
import com.squirrelbucket.daffodil.core.CustomBannerPatternColors;
import com.squirrelbucket.daffodil.core.ModBlocks;
import com.squirrelbucket.daffodil.core.ModItems;
import com.squirrelbucket.daffodil.core.VanillaDyeColors;
import com.squirrelbucket.daffodil.core.customBlocks.CustomBannerColorProvider;
import com.squirrelbucket.daffodil.customBlockEntities.customBannerBlockEntity;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.gametest.framework.BuiltinTestFunctions;
import net.minecraft.gametest.framework.FunctionGameTestInstance;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.block.entity.BannerPattern;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;

import java.util.ArrayList;
import java.util.List;

public final class CustomBannerPatternColorRegressionTest {
    private CustomBannerPatternColorRegressionTest() {}

    public static void register(RegisterGameTestsEvent event) {
        Holder<TestEnvironmentDefinition<?>> environment = event.registerEnvironment(
                Identifier.fromNamespaceAndPath("daffodil", "banner_color_regression"));
        TestData<Holder<TestEnvironmentDefinition<?>>> testData = new TestData<>(
                environment, Identifier.withDefaultNamespace("empty"), 1, 0, true);
        event.registerTest(Identifier.fromNamespaceAndPath("daffodil", "vanilla_carrier_colors"),
                data -> new FunctionGameTestInstance(BuiltinTestFunctions.ALWAYS_PASS, data) {
                    @Override
                    public void run(GameTestHelper helper) {
                        helper.assertTrue(CustomDyeColors.PLUM.getRgb() == 0xFF3B0733
                                        && ((CustomBannerColorProvider) ModBlocks.PLUM_BANNER.get()).getBannerColor()
                                        == CustomDyeColors.PLUM,
                                "The Plum banner base should use the specified RGB color");
                        helper.assertTrue(CustomDyeColors.MINT_GREEN.getRgb() == 0xFF58C687
                                        && ((CustomBannerColorProvider) ModBlocks.MINT_GREEN_BANNER.get()).getBannerColor()
                                        == CustomDyeColors.MINT_GREEN,
                                "The Mint Green banner base should use the custom RGB color");
                        helper.assertTrue(CustomDyeColors.CORAL.getRgb() == 0xFFED4A2D
                                        && ((CustomBannerColorProvider) ModBlocks.CORAL_BANNER.get()).getBannerColor()
                                        == CustomDyeColors.CORAL,
                                "The Coral banner base should use the custom RGB color");
                        helper.assertTrue(CustomBannerPatternColors.renderColor(DyeColor.YELLOW,
                                        CustomBannerPatternColors.NO_CUSTOM_COLOR) == VanillaDyeColors.textureDiffuseColor(DyeColor.YELLOW),
                                "Vanilla yellow banner patterns must not render as Daffodil");
                        helper.assertTrue(CustomBannerPatternColors.renderColor(DyeColor.BROWN,
                                        CustomBannerPatternColors.NO_CUSTOM_COLOR) == VanillaDyeColors.textureDiffuseColor(DyeColor.BROWN),
                                "Vanilla brown banner patterns must not render as Burgundy");
                        helper.assertTrue(CustomBannerPatternColors.renderColor(DyeColor.RED,
                                        CustomBannerPatternColors.NO_CUSTOM_COLOR) == VanillaDyeColors.textureDiffuseColor(DyeColor.RED),
                                "Vanilla red banner patterns must not render as Scarlet");
                        helper.assertTrue(CustomBannerPatternColors.renderColor(DyeColor.BROWN, CustomDyeColors.BURGUNDY.getRgb())
                                        == CustomDyeColors.BURGUNDY.getRgb(),
                                "A stored custom pattern color must take precedence over its carrier color");

                        var bannerStack = new ItemStack(ModItems.DAFFODIL_BANNER.get());
                        CustomData.update(DataComponents.CUSTOM_DATA, bannerStack,
                                tag -> tag.putIntArray("daffodil:custom_banner_pattern_colors",
                                        new int[]{CustomDyeColors.BURGUNDY.getRgb()}));
                        var placedBanner = new customBannerBlockEntity(
                                net.minecraft.core.BlockPos.ZERO, ModBlocks.DAFFODIL_BANNER.get().defaultBlockState());
                        placedBanner.applyComponentsFromItemStack(bannerStack);
                        helper.assertTrue(CustomBannerPatternColors.renderColor(DyeColor.BROWN,
                                        CustomBannerPatternColors.getColor(placedBanner.components(), 0))
                                        == CustomDyeColors.BURGUNDY.getRgb(),
                                "Custom pattern RGB must survive placement on a banner block entity");

                        var pattern = new BannerPatternLayers.Layer(Holder.direct(
                                new BannerPattern(Identifier.fromNamespaceAndPath("minecraft", "flower"),
                                        "block.minecraft.banner.flower")), DyeColor.BROWN);
                        var patterns = new BannerPatternLayers(List.of(pattern));
                        List<Component> tooltip = new ArrayList<>();
                        patterns.addToTooltip(null, tooltip::add, null, bannerStack.getComponents());
                        helper.assertTrue(tooltip.size() == 1, "A banner with one pattern should have one tooltip line");
                        var line = (TranslatableContents) tooltip.get(0).getContents();
                        var customColor = (TranslatableContents) ((Component) line.getArgs()[0]).getContents();
                        helper.assertTrue(customColor.getKey().equals("color.daffodil.burgundy"),
                                "Custom banner pattern tooltip should use the custom dye color name");
                        helper.assertTrue(((Component) line.getArgs()[1]).getString().equals("Flower Charge"),
                                "Custom banner pattern tooltip should keep the vanilla pattern name");

                        Component gradientTooltip = CustomBannerPatternColors.describeLoomPattern(
                                Component.translatable("block.minecraft.banner.gradient.brown"), DyeColor.BROWN,
                                CustomDyeColors.BURGUNDY);
                        helper.assertTrue(gradientTooltip.getString().equals("Burgundy Gradient"),
                                "A loom base-pattern tooltip should use the custom dye name instead of its carrier");
                        Component mintGradientTooltip = CustomBannerPatternColors.describeLoomPattern(
                                Component.translatable("block.minecraft.banner.gradient.lime"), DyeColor.LIME,
                                CustomDyeColors.MINT_GREEN);
                        helper.assertTrue(mintGradientTooltip.getString().equals("Mint Green Gradient"),
                                "A loom base-pattern tooltip should show Mint Green instead of its Lime carrier");
                        Component coralGradientTooltip = CustomBannerPatternColors.describeLoomPattern(
                                Component.translatable("block.minecraft.banner.gradient.orange"), DyeColor.ORANGE,
                                CustomDyeColors.CORAL);
                        helper.assertTrue(coralGradientTooltip.getString().equals("Coral Gradient"),
                                "A loom base-pattern tooltip should show Coral instead of its Orange carrier");
                        helper.succeed();
                    }
                }, testData);
    }
}