package com.squirrelbucket.daffodil.client.screen;

import com.squirrelbucket.daffodil.core.CustomBannerPatternColors;
import com.squirrelbucket.daffodil.core.CustomDyeItem;
import com.squirrelbucket.daffodil.core.VanillaDyeColors;
import com.squirrelbucket.daffodil.core.customBlocks.CustomBannerColorProvider;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.LoomMenu;
import net.minecraft.world.item.BannerItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BannerPatternLayers;

public final class CustomLoomScreen {
    private static final int BANNER_X = 141;
    private static final int BANNER_Y = 8;
    private static final int BANNER_WIDTH = 20;
    private static final int BANNER_HEIGHT = 40;

    private CustomLoomScreen() {}

    public static void drawPreview(GuiGraphicsExtractor graphics, LoomMenu menu, int leftPos, int topPos) {
        ItemStack bannerStack = menu.getBannerSlot().getItem();
        ItemStack resultStack = menu.getResultSlot().getItem();
        if (bannerStack.isEmpty() || resultStack.isEmpty()
                || !(bannerStack.getItem() instanceof BannerItem bannerItem)) {
            return;
        }

        BannerPatternLayers patterns = resultStack.getOrDefault(
                DataComponents.BANNER_PATTERNS, BannerPatternLayers.EMPTY);
        ItemStack dyeStack = menu.getDyeSlot().getItem();
        graphics.blit(GuiPipeline.TEXTURED,
                Identifier.fromNamespaceAndPath("minecraft", "textures/gui/container/loom.png"),
                leftPos + 136, topPos + 4, 136, 4, 28, 52, 256, 256);
        drawPattern(graphics, leftPos, topPos, Sheets.BANNER_PATTERN_BASE, bannerColor(bannerStack, bannerItem));
        for (int i = 0; i < patterns.layers().size(); i++) {
            BannerPatternLayers.Layer layer = patterns.layers().get(i);
            int color = patternColor(resultStack, i, layer.color(), dyeStack,
                    i == patterns.layers().size() - 1);
            drawPattern(graphics, leftPos, topPos, Sheets.getBannerSprite(layer.pattern()), color);
        }
    }

    private static int bannerColor(ItemStack bannerStack, BannerItem bannerItem) {
        if (bannerStack.getItem() instanceof BlockItem blockItem
                && blockItem.getBlock() instanceof CustomBannerColorProvider provider) {
            return provider.getBannerColor().getRgb();
        }
        return VanillaDyeColors.textureDiffuseColor(bannerItem.getColor());
    }

    private static int patternColor(ItemStack resultStack, int layerIndex, DyeColor color,
                                    ItemStack dyeStack, boolean newestLayer) {
        if (newestLayer && !dyeStack.isEmpty()) {
            if (dyeStack.getItem() instanceof CustomDyeItem customDye) {
                return customDye.getCustomColor().getRgb();
            }
        }
        int customColor = CustomBannerPatternColors.getColor(resultStack, layerIndex);
        if (customColor != CustomBannerPatternColors.NO_CUSTOM_COLOR) {
            return customColor;
        }
        if (newestLayer && !dyeStack.isEmpty()) {
            DyeColor vanillaDye = dyeStack.get(DataComponents.DYE);
            if (vanillaDye != null) {
                return VanillaDyeColors.textureDiffuseColor(vanillaDye);
            }
        }
        return VanillaDyeColors.textureDiffuseColor(color);
    }

    private static void drawPattern(GuiGraphicsExtractor graphics, int leftPos, int topPos,
                                    SpriteId spriteId, int color) {
        TextureAtlasSprite sprite = graphics.getSprite(spriteId);
        int atlasWidth = Math.round(64.0F / (sprite.getU1() - sprite.getU0()));
        int atlasHeight = Math.round(64.0F / (sprite.getV1() - sprite.getV0()));
        float u = sprite.getU0() * atlasWidth;
        float v = sprite.getV0() * atlasHeight + atlasHeight / 64.0F;

        graphics.blit(GuiPipeline.TEXTURED, sprite.atlasLocation(),
                leftPos + BANNER_X, topPos + BANNER_Y,
                u, v, BANNER_WIDTH, BANNER_HEIGHT, 21, 40, atlasWidth, atlasHeight, color);
    }
}