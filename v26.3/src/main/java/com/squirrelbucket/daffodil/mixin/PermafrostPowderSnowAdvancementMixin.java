package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.core.PermafrostPowderSnowAdvancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.server.PlayerAdvancements;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerAdvancements.class)
public abstract class PermafrostPowderSnowAdvancementMixin {
    @Inject(method = "award", at = @At("HEAD"), cancellable = true)
    private void daffodil$blockVanillaPowderSnowAdvancement(
            AdvancementHolder advancement, String criterion, CallbackInfoReturnable<Boolean> callbackInfo) {
        if (PermafrostPowderSnowAdvancement.shouldBlockAward(advancement.id())) {
            callbackInfo.setReturnValue(false);
        }
    }
}