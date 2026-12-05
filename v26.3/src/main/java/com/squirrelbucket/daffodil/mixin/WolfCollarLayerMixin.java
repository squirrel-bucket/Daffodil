package com.squirrelbucket.daffodil.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.squirrelbucket.daffodil.core.CustomCollarColorAccess;
import net.minecraft.client.renderer.entity.layers.WolfCollarLayer;
import net.minecraft.client.renderer.entity.state.WolfRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(WolfCollarLayer.class)
public abstract class WolfCollarLayerMixin {
    @ModifyExpressionValue(
            method = "submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/WolfRenderState;FF)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/item/DyeColor;getTextureDiffuseColor()I"
            )
    )
    private int daffodil$useCustomCollarColor(int vanillaColor,
                                               @Local(argsOnly = true) WolfRenderState state) {
        int customColor = ((CustomCollarColorAccess) state).daffodil$getCustomCollarColor();
        return customColor == -1 ? vanillaColor : customColor & 0x00FFFFFF;
    }
}