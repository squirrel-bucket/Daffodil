package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.client.ClientRegistryEvents;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BuiltInClientRegistries.class)
public abstract class ClientRendererRegistryMixin {
    @Inject(method = "bootStrap", at = @At("HEAD"))
    private static void daffodil$registerClientRenderers(CallbackInfo callbackInfo) {
        ClientRegistryEvents.registerClientRegistries();
    }
}