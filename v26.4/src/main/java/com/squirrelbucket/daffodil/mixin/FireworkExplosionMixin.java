package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.client.CustomDyeColors;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.component.FireworkExplosion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FireworkExplosion.class)
public abstract class FireworkExplosionMixin {
    @Inject(method = "getColorName", at = @At("HEAD"), cancellable = true)
    private static void daffodil$useCustomColorName(int rgb, CallbackInfoReturnable<Component> callbackInfo) {
        for (CustomDyeColors customColor : CustomDyeColors.values()) {
            if ((customColor.getRgb() & 0x00FFFFFF) == (rgb & 0x00FFFFFF)) {
                callbackInfo.setReturnValue(
                        Component.translatable("color.daffodil." + customColor.getSerializedName()));
                return;
            }
        }
    }
}