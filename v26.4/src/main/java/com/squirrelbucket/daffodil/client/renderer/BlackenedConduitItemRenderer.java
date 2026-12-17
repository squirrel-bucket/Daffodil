package com.squirrelbucket.daffodil.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.serialization.MapCodec;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.special.NoDataSpecialModelRenderer;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.resources.model.sprite.SpriteGetter;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.resources.Identifier;
import org.joml.Vector3fc;

import java.util.function.Consumer;

public final class BlackenedConduitItemRenderer implements NoDataSpecialModelRenderer {
    private static final SpriteId SHELL_TEXTURE = new SpriteId(TextureAtlas.LOCATION_BLOCKS,
            Identifier.fromNamespaceAndPath("daffodil", "entity/blackened_conduit/base"));

    private final SpriteGetter sprites;
    private final ModelPart shell;

    private BlackenedConduitItemRenderer(SpriteGetter sprites, ModelPart shell) {
        this.sprites = sprites;
        this.shell = shell;
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector collector, int lightCoords, int overlayCoords,
                       boolean hasFoil, int outlineColor) {
        collector.submitModelPart(this.shell, poseStack,
                SHELL_TEXTURE.renderType(RenderTypes::entitySolid), lightCoords, overlayCoords,
                this.sprites.get(SHELL_TEXTURE), -1, outlineColor);
    }

    @Override
    public void getExtents(Consumer<Vector3fc> output) {
        PoseStack poseStack = new PoseStack();
        this.shell.getExtentsForGui(poseStack, output);
    }

    public record Unbaked() implements NoDataSpecialModelRenderer.Unbaked {
        public static final MapCodec<Unbaked> MAP_CODEC = MapCodec.unit(new Unbaked());

        @Override
        public MapCodec<Unbaked> type() {
            return MAP_CODEC;
        }

        @Override
        public BlackenedConduitItemRenderer bake(BakingContext context) {
            return new BlackenedConduitItemRenderer(context.sprites(),
                    context.entityModelSet().bakeLayer(ModelLayers.CONDUIT_SHELL));
        }
    }
}