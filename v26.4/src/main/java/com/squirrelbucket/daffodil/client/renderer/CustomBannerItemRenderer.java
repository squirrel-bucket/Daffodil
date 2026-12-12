package com.squirrelbucket.daffodil.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.serialization.MapCodec;
import com.squirrelbucket.daffodil.core.CustomBannerPatternColors;
import com.squirrelbucket.daffodil.core.VanillaDyeColors;
import com.squirrelbucket.daffodil.core.customBlocks.CustomBannerColorProvider;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.object.banner.BannerFlagModel;
import net.minecraft.client.model.object.banner.BannerModel;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.client.resources.model.sprite.SpriteGetter;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.Unit;
import net.minecraft.world.item.BannerItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;

import java.util.function.Consumer;

public final class CustomBannerItemRenderer implements SpecialModelRenderer<ItemStack> {
    private final SpriteGetter sprites;
    private final BannerModel model;
    private final BannerFlagModel flag;

    private CustomBannerItemRenderer(BakingContext context) {
        this.sprites = context.sprites();
        this.model = new BannerModel(context.entityModelSet().bakeLayer(ModelLayers.STANDING_BANNER));
        this.flag = new BannerFlagModel(context.entityModelSet().bakeLayer(ModelLayers.STANDING_BANNER_FLAG));
    }

    @Override
    public @Nullable ItemStack extractArgument(ItemStack stack) {
        return stack.getItem() instanceof BannerItem ? stack : null;
    }

    @Override
    public void submit(@Nullable ItemStack stack, PoseStack poseStack, SubmitNodeCollector collector,
                       int lightCoords, int overlayCoords, boolean hasFoil, int outlineColor) {
        if (stack == null || !(stack.getItem() instanceof BannerItem bannerItem)) return;

        int baseColor = bannerColor(stack, bannerItem);
        BannerPatternLayers patterns = stack.getOrDefault(DataComponents.BANNER_PATTERNS, BannerPatternLayers.EMPTY);
        SpriteId bannerBase = Sheets.BANNER_BASE;
        collector.submitModel(model, Unit.INSTANCE, poseStack, lightCoords, overlayCoords, -1,
                bannerBase, sprites, outlineColor);
        collector.submitModel(flag, 0.0F, poseStack, lightCoords, overlayCoords, -1,
                bannerBase, sprites, outlineColor);
        submitPattern(collector.order(1), poseStack, lightCoords, overlayCoords,
                Sheets.BANNER_PATTERN_BASE, baseColor, outlineColor);

        for (int i = 0; i < Math.min(16, patterns.layers().size()); i++) {
            BannerPatternLayers.Layer layer = patterns.layers().get(i);
            submitPattern(collector.order(i + 2), poseStack, lightCoords, overlayCoords,
                    Sheets.getBannerSprite(layer.pattern()), patternColor(stack, i, layer.color()), outlineColor);
        }
    }

    private int bannerColor(ItemStack stack, BannerItem bannerItem) {
        if (stack.getItem() instanceof BlockItem blockItem
                && blockItem.getBlock() instanceof CustomBannerColorProvider provider) {
            return provider.getBannerColor().getRgb();
        }
        return VanillaDyeColors.textureDiffuseColor(bannerItem.getColor());
    }

    private int patternColor(ItemStack stack, int layerIndex, DyeColor color) {
        int customColor = CustomBannerPatternColors.getColor(stack, layerIndex);
        return customColor == CustomBannerPatternColors.NO_CUSTOM_COLOR
                ? VanillaDyeColors.textureDiffuseColor(color)
                : customColor;
    }

    private void submitPattern(OrderedSubmitNodeCollector collector, PoseStack poseStack,
                               int lightCoords, int overlayCoords, SpriteId sprite,
                               int color, int outlineColor) {
        collector.submitModel(flag, 0.0F, poseStack, sprite.renderType(RenderTypes::bannerPattern),
                lightCoords, overlayCoords, color, sprites.get(sprite), outlineColor);
    }

    @Override
    public void getExtents(Consumer<Vector3fc> output) {
        PoseStack poseStack = new PoseStack();
        model.root().getExtentsForGui(poseStack, output);
        flag.setupAnim(0.0F);
        flag.root().getExtentsForGui(poseStack, output);
    }

    public record Unbaked() implements SpecialModelRenderer.Unbaked<ItemStack> {
        public static final MapCodec<Unbaked> MAP_CODEC = MapCodec.unit(new Unbaked());

        @Override
        public MapCodec<Unbaked> type() {
            return MAP_CODEC;
        }

        @Override
        public SpecialModelRenderer<ItemStack> bake(BakingContext context) {
            return new CustomBannerItemRenderer(context);
        }
    }
}