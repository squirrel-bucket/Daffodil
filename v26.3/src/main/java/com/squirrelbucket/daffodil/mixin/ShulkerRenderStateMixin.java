package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.core.CustomShulkerColorAccess;
import net.minecraft.client.renderer.entity.state.ShulkerRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(ShulkerRenderState.class)
public abstract class ShulkerRenderStateMixin implements CustomShulkerColorAccess {
    @Unique
    private int daffodil$customShulkerColor = -1;

    @Override
    public int daffodil$getCustomShulkerColor() {
        return daffodil$customShulkerColor;
    }

    @Override
    public void daffodil$setCustomShulkerColor(int color) {
        daffodil$customShulkerColor = color;
    }
}