package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.client.CustomDyeColors;
import com.squirrelbucket.daffodil.core.CustomShulkerColorAccess;
import com.squirrelbucket.daffodil.core.ModAttachments;
import com.squirrelbucket.daffodil.core.ShulkerVariantAccess;
import net.minecraft.world.entity.monster.Shulker;
import net.minecraft.world.item.DyeColor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.gen.Invoker;

import java.util.Optional;

@Mixin(Shulker.class)
public abstract class ShulkerMixin implements CustomShulkerColorAccess, ShulkerVariantAccess {
    @Override
    @Invoker("setVariant")
    public abstract void daffodil$setShulkerVariant(Optional<DyeColor> color);
    @Override
    public int daffodil$getCustomShulkerColor() {
        Shulker shulker = (Shulker) (Object) this;
        return shulker.hasData(ModAttachments.CUSTOM_SHULKER_COLOR)
                ? shulker.getData(ModAttachments.CUSTOM_SHULKER_COLOR)
                : -1;
    }

    @Override
    public void daffodil$setCustomShulkerColor(int color) {
        if (color != -1 && !daffodil$isCustomDyeColor(color)) {
            color = -1;
        }
        Shulker shulker = (Shulker) (Object) this;
        if (color == -1) {
            shulker.removeData(ModAttachments.CUSTOM_SHULKER_COLOR);
        } else {
            shulker.setData(ModAttachments.CUSTOM_SHULKER_COLOR, color);
        }
    }

    @Unique
    private static boolean daffodil$isCustomDyeColor(int rgb) {
        for (CustomDyeColors color : CustomDyeColors.values()) {
            if (color.getRgb() == rgb) {
                return true;
            }
        }
        return false;
    }
}