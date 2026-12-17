package com.squirrelbucket.daffodil.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.squirrelbucket.daffodil.core.ModBlocks;
import com.squirrelbucket.daffodil.customBlockEntities.CustomShulkerBoxBlockEntity;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.ShulkerBoxRenderer;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

public final class CustomShulkerBoxRenderer implements BlockEntityRenderer<CustomShulkerBoxBlockEntity, CustomShulkerBoxRenderState> {
    private final ShulkerBoxRenderer renderer;

    public CustomShulkerBoxRenderer(BlockEntityRendererProvider.Context context) {
        this.renderer = new ShulkerBoxRenderer(context);
    }

    @Override
    public CustomShulkerBoxRenderState createRenderState() {
        return new CustomShulkerBoxRenderState();
    }

    @Override
    public void extractRenderState(CustomShulkerBoxBlockEntity blockEntity, CustomShulkerBoxRenderState state,
                                   float partialTicks, Vec3 cameraPosition,
                                   ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        renderer.extractRenderState(blockEntity, state, partialTicks, cameraPosition, breakProgress);
        state.texture = getTexture(blockEntity.getBlockState());
    }

    @Override
    public void submit(CustomShulkerBoxRenderState state, PoseStack poseStack,
                       SubmitNodeCollector collector, CameraRenderState camera) {
        poseStack.pushPose();
        poseStack.mulPose(ShulkerBoxRenderer.modelTransform(state.direction));
        renderer.submit(poseStack, collector, state.lightCoords, OverlayTexture.NO_OVERLAY,
                state.progress, state.breakProgress, state.texture, 0);
        poseStack.popPose();
    }

    private static SpriteId getTexture(BlockState state) {
        String color;
        if (state.is(ModBlocks.DAFFODIL_SHULKER_BOX.get())) {
            color = "daffodil";
        } else if (state.is(ModBlocks.BURGUNDY_SHULKER_BOX.get())) {
            color = "burgundy";
        } else if (state.is(ModBlocks.SCARLET_SHULKER_BOX.get())) {
            color = "scarlet";
        } else if (state.is(ModBlocks.PLUM_SHULKER_BOX.get())) {
            color = "plum";
        } else if (state.is(ModBlocks.MINT_GREEN_SHULKER_BOX.get())) {
            color = "mint_green";
        } else if (state.is(ModBlocks.CORAL_SHULKER_BOX.get())) {
            color = "coral";
        } else {
            return Sheets.DEFAULT_SHULKER_TEXTURE_LOCATION;
        }
        return new SpriteId(Sheets.DEFAULT_SHULKER_TEXTURE_LOCATION.atlasLocation(),
                Identifier.fromNamespaceAndPath("daffodil", "entity/shulker/shulker_" + color + "_box"));
    }
}