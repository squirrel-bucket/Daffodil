package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.client.particle.BlackenedConduitEyeParticle;
import com.squirrelbucket.daffodil.core.ModParticles;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleResources;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ParticleResources.class)
public abstract class BlackenedConduitParticleRegistrationMixin {
    @Shadow
    private static <T extends ParticleOptions> void register(WritableRegistry<ParticleProvider<?>> registry,
                                                              ParticleType<T> type,
                                                              ParticleResources.SpriteParticleRegistration<T> provider) {
        throw new AssertionError();
    }

    @Inject(method = "bootstrap", at = @At("TAIL"))
    private static void daffodil$registerEyeParticles(WritableRegistry<ParticleProvider<?>> registry,
                                                       CallbackInfo callbackInfo) {
        register(registry, ModParticles.BLACKENED_CONDUIT_OPEN_EYE_TYPE, BlackenedConduitEyeParticle.Provider::new);
        register(registry, ModParticles.BLACKENED_CONDUIT_CLOSED_EYE_TYPE, BlackenedConduitEyeParticle.Provider::new);
    }

    @Redirect(
            method = "particleTypeKey(Lnet/minecraft/core/particles/ParticleType;)Lnet/minecraft/resources/ResourceKey;",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/core/Registry;getKey(Ljava/lang/Object;)Lnet/minecraft/resources/Identifier;"
            )
    )
    private static Identifier daffodil$useCustomParticleKeys(Registry<ParticleType<?>> registry, Object type) {
        if (type == ModParticles.BLACKENED_CONDUIT_OPEN_EYE_TYPE) {
            return Identifier.fromNamespaceAndPath("daffodil", "blackened_conduit_open_eye");
        }
        if (type == ModParticles.BLACKENED_CONDUIT_CLOSED_EYE_TYPE) {
            return Identifier.fromNamespaceAndPath("daffodil", "blackened_conduit_closed_eye");
        }
        return registry.getKey((ParticleType<?>) type);
    }
}