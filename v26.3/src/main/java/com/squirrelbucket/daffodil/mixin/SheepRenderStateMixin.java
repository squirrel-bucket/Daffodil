package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.core.CustomWoolColorAccess;
import net.minecraft.client.renderer.entity.state.SheepRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SheepRenderState.class)
public abstract class SheepRenderStateMixin implements CustomWoolColorAccess {
    @Unique
    private int daffodil$customWoolColor = -1;

    @Inject(method = "getWoolColor", at = @At("HEAD"), cancellable = true)
    private void daffodil$renderCustomWoolColor(CallbackInfoReturnable<Integer> callbackInfo) {
        if (daffodil$customWoolColor != -1) {
            callbackInfo.setReturnValue(daffodil$customWoolColor);
        }
    }

    @Override
    public int daffodil$getCustomWoolColor() {
        return daffodil$customWoolColor;
    }

    @Override
    public void daffodil$setCustomWoolColor(int color) {
        daffodil$customWoolColor = color;
    }
}