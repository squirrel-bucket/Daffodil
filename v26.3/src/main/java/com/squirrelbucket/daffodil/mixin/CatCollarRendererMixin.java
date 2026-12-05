package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.core.CustomCollarColorAccess;
import net.minecraft.client.renderer.entity.CatRenderer;
import net.minecraft.client.renderer.entity.state.CatRenderState;
import net.minecraft.world.entity.animal.feline.Cat;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CatRenderer.class)
public abstract class CatCollarRendererMixin {
    @Inject(method = "extractRenderState", at = @At("TAIL"))
    private void daffodil$extractCustomCollarColor(Cat cat, CatRenderState state, float partialTicks,
                                                   CallbackInfo callbackInfo) {
        int customColor = ((CustomCollarColorAccess) cat).daffodil$getCustomCollarColor();
        ((CustomCollarColorAccess) state).daffodil$setCustomCollarColor(customColor);
    }
}