package com.squirrelbucket.daffodil.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.squirrelbucket.daffodil.core.BlackenedConduitPowerEffect;
import com.squirrelbucket.daffodil.core.ModEffects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ScreenEffectRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ScreenEffectRenderer.class)
public abstract class BlackenedConduitFireOverlayMixin {
    @Inject(method = "submitFire", at = @At("HEAD"), cancellable = true)
    private static void daffodil$hideFireOverlayWithEffect(PoseStack poseStack, SubmitNodeCollector submitNodeCollector,
                                                           TextureAtlasSprite sprite, CallbackInfo callbackInfo) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player != null && !BlackenedConduitPowerEffect.shouldRenderFireOverlay(
                minecraft.player.hasEffect(ModEffects.BLACKENED_CONDUIT_POWER))) {
            callbackInfo.cancel();
        }
    }
}