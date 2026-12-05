package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.core.CustomCollarColorAccess;
import net.minecraft.client.renderer.entity.state.CatRenderState;
import net.minecraft.client.renderer.entity.state.WolfRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin({WolfRenderState.class, CatRenderState.class})
public abstract class CustomCollarRenderStateMixin implements CustomCollarColorAccess {
    @Unique
    private int daffodil$customCollarColor = -1;

    @Override
    public int daffodil$getCustomCollarColor() {
        return daffodil$customCollarColor;
    }

    @Override
    public void daffodil$setCustomCollarColor(int color) {
        daffodil$customCollarColor = color;
    }
}