package com.squirrelbucket.daffodil.core;

import com.squirrelbucket.daffodil.client.CustomDyeColors;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.block.entity.BannerPatternLayers;

import java.util.Arrays;

public final class CustomBannerPatternColors {
    private static final String DATA_KEY = "daffodil:custom_banner_pattern_colors";
    public static final int NO_CUSTOM_COLOR = -1;

    private CustomBannerPatternColors() {}

    public static int getColor(DataComponentGetter components, int layerIndex) {
        CustomData customData = components.get(DataComponents.CUSTOM_DATA);
        if (customData == null) {
            return NO_CUSTOM_COLOR;
        }

        int[] colors = customData.copyTag().getIntArray(DATA_KEY).orElseGet(() -> new int[0]);
        return layerIndex >= 0 && layerIndex < colors.length ? colors[layerIndex] : NO_CUSTOM_COLOR;
    }

    public static int[] getColors(DataComponentGetter components) {
        CustomData customData = components.get(DataComponents.CUSTOM_DATA);
        return customData == null
                ? new int[0]
                : customData.copyTag().getIntArray(DATA_KEY).orElseGet(() -> new int[0]);
    }

    public static int renderColor(DyeColor color, int customColor) {
        return customColor == NO_CUSTOM_COLOR ? VanillaDyeColors.textureDiffuseColor(color) : customColor;
    }

    public static CustomDyeColors getCustomDyeColor(int rgb) {
        for (CustomDyeColors color : CustomDyeColors.values()) {
            if (color.getRgb() == rgb) {
                return color;
            }
        }
        return null;
    }

    public static MutableComponent describeLayer(BannerPatternLayers.Layer layer, int customColorRgb) {
        CustomDyeColors customColor = getCustomDyeColor(customColorRgb);
        if (customColor == null) {
            return layer.description();
        }

        String description = layer.description().getString();
        String vanillaColorName = Component.translatable("color.minecraft." + layer.color().getName()).getString();
        String patternName = description.startsWith(vanillaColorName + " ")
                ? description.substring(vanillaColorName.length() + 1)
                : layer.pattern().value().translationKey();
        return Component.translatable("item.daffodil.banner_pattern_layer",
                Component.translatable("color.daffodil." + customColor.getSerializedName()),
                Component.literal(patternName));
    }

    public static MutableComponent describeLoomPattern(Component description, DyeColor carrierColor,
                                                         CustomDyeColors customColor) {
        String text = description.getString();
        String vanillaColorName = Component.translatable("color.minecraft." + carrierColor.getName()).getString();
        String patternName = text.startsWith(vanillaColorName + " ")
                ? text.substring(vanillaColorName.length() + 1)
                : text;
        return Component.translatable("item.daffodil.banner_pattern_layer",
                Component.translatable("color.daffodil." + customColor.getSerializedName()),
                Component.literal(patternName));
    }

    public static void updateLoomResult(ItemStack bannerStack, ItemStack resultStack,
                                        BannerPatternLayers patterns, CustomDyeColors newColor) {
        int layerCount = patterns.layers().size();
        if (layerCount == 0) {
            return;
        }

        CustomData inputData = bannerStack.get(DataComponents.CUSTOM_DATA);
        int[] inputColors = inputData == null
                ? new int[0]
                : inputData.copyTag().getIntArray(DATA_KEY).orElseGet(() -> new int[0]);
        if (inputColors.length == 0 && newColor == null) {
            return;
        }

        int[] colors = new int[layerCount];
        Arrays.fill(colors, NO_CUSTOM_COLOR);
        System.arraycopy(inputColors, 0, colors, 0, Math.min(inputColors.length, layerCount));
        if (newColor != null) {
            colors[layerCount - 1] = newColor.getRgb();
        }

        CustomData.update(DataComponents.CUSTOM_DATA, resultStack,
                tag -> tag.putIntArray(DATA_KEY, colors));
    }
}