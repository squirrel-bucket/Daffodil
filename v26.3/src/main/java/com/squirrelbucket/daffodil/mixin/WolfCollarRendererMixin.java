package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.core.CustomCollarColorAccess;
import net.minecraft.client.renderer.entity.WolfRenderer;
import net.minecraft.client.renderer.entity.state.WolfRenderState;
import net.minecraft.world.entity.animal.wolf.Wolf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WolfRenderer.class)
public abstract class WolfCollarRendererMixin {
    @Inject(method = "extractRenderState", at = @At("TAIL"))
    private void daffodil$extractCustomCollarColor(Wolf wolf, WolfRenderState state, float partialTicks,
                                                   CallbackInfo callbackInfo) {
        int customColor = ((CustomCollarColorAccess) wolf).daffodil$getCustomCollarColor();
        ((CustomCollarColorAccess) state).daffodil$setCustomCollarColor(customColor);
    }
}