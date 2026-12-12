package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.core.CustomWoolColorAccess;
import net.minecraft.client.renderer.entity.SheepRenderer;
import net.minecraft.client.renderer.entity.state.SheepRenderState;
import net.minecraft.world.entity.animal.sheep.Sheep;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SheepRenderer.class)
public abstract class SheepRendererMixin {
    @Inject(method = "extractRenderState", at = @At("TAIL"))
    private void daffodil$extractCustomWoolColor(Sheep sheep, SheepRenderState state, float partialTicks,
                                                CallbackInfo callbackInfo) {
        int customColor = ((CustomWoolColorAccess) sheep).daffodil$getCustomWoolColor();
        ((CustomWoolColorAccess) state).daffodil$setCustomWoolColor(customColor);
    }
}