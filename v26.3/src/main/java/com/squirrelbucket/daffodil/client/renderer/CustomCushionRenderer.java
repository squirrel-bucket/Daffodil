package com.squirrelbucket.daffodil.client.renderer;

import com.squirrelbucket.daffodil.entity.CushionColorVariant;
import com.squirrelbucket.daffodil.entity.CustomCushionEntity;
import net.minecraft.client.renderer.entity.CushionRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.CushionRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.decoration.Cushion;

public final class CustomCushionRenderer extends CushionRenderer {
    public CustomCushionRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void extractRenderState(Cushion cushion, CushionRenderState state, float partialTicks) {
        super.extractRenderState(cushion, state, partialTicks);
        if (cushion instanceof CustomCushionEntity customCushion) {
            CushionColorVariant colorVariant = customCushion.getColorVariant();
            state.texture = Identifier.fromNamespaceAndPath("daffodil",
                    "textures/entity/cushion/" + colorVariant.getName() + "_cushion.png");
        }
    }
}