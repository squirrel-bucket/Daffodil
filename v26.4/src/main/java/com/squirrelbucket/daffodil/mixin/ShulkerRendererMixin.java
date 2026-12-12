package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.client.CustomDyeColors;
import com.squirrelbucket.daffodil.core.CustomShulkerColorAccess;
import net.minecraft.client.renderer.entity.ShulkerRenderer;
import net.minecraft.client.renderer.entity.state.ShulkerRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.monster.Shulker;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ShulkerRenderer.class)
public abstract class ShulkerRendererMixin {
    @Inject(method = "extractRenderState", at = @At("TAIL"))
    private void daffodil$extractCustomColor(Shulker shulker, ShulkerRenderState state, float partialTicks,
                                             CallbackInfo callbackInfo) {
        int color = ((CustomShulkerColorAccess) shulker).daffodil$getCustomShulkerColor();
        ((CustomShulkerColorAccess) state).daffodil$setCustomShulkerColor(color);
    }

    @Inject(method = "getTextureLocation(Lnet/minecraft/client/renderer/entity/state/ShulkerRenderState;)Lnet/minecraft/resources/Identifier;",
            at = @At("HEAD"), cancellable = true)
    private void daffodil$useCustomTexture(ShulkerRenderState state, CallbackInfoReturnable<Identifier> callbackInfo) {
        int customColor = ((CustomShulkerColorAccess) state).daffodil$getCustomShulkerColor();
        for (CustomDyeColors color : CustomDyeColors.values()) {
            if (color.getRgb() == customColor) {
                callbackInfo.setReturnValue(Identifier.fromNamespaceAndPath("daffodil",
                        "textures/entity/shulker/shulker_" + color.getSerializedName() + ".png"));
                return;
            }
        }
    }
}