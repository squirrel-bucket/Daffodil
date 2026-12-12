package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.client.renderer.CustomBannerRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.HashMap;
import java.util.Map;

@Mixin(BlockEntityRenderers.class)
public abstract class BannerRendererMixin {
    @Inject(method = "createEntityRenderers", at = @At("RETURN"), cancellable = true)
    private static void daffodil$useCustomBannerRenderer(BlockEntityRendererProvider.Context context,
            CallbackInfoReturnable<Map<BlockEntityType<?>, BlockEntityRenderer<?, ?>>> callbackInfo) {
        Map<BlockEntityType<?>, BlockEntityRenderer<?, ?>> renderers = new HashMap<>(callbackInfo.getReturnValue());
        renderers.put(BlockEntityTypes.BANNER, new CustomBannerRenderer(context));
        callbackInfo.setReturnValue(Map.copyOf(renderers));
    }
}