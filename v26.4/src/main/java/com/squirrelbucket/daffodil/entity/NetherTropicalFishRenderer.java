package com.squirrelbucket.daffodil.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

public class NetherTropicalFishRenderer extends MobRenderer<
        NetherTropicalFishEntity,
        NetherTropicalFishRenderState,
        NetherTropicalFish> {

    public NetherTropicalFishRenderer(EntityRendererProvider.Context context) {
        super(
                context,
                new NetherTropicalFish(context.bakeLayer(NetherTropicalFish.layerLocation())),
                0.3F
        );
    }

    @Override
    public NetherTropicalFishRenderState createRenderState() {
        return new NetherTropicalFishRenderState();
    }

    @Override
    public void extractRenderState(NetherTropicalFishEntity entity, NetherTropicalFishRenderState state,
                                   float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.variant = entity.getVariant();
    }

    @Override
    public Identifier getTextureLocation(NetherTropicalFishRenderState state) {
        return Identifier.fromNamespaceAndPath("daffodil", state.variant.texture());
    }

    @Override
    protected void setupRotations(NetherTropicalFishRenderState state, PoseStack poseStack, float bodyRot, float scale) {
        super.setupRotations(state, poseStack, bodyRot, scale);
        if (state.variant.species() == NetherTropicalFishEntity.Species.CINDERFISH) {
            float wiggle = 4.3F * Mth.sin(0.6F * state.ageInTicks);
            poseStack.rotateDegrees(Axis.YP, wiggle);
        }
    }
}