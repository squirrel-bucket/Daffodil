package com.squirrelbucket.daffodil.core;

import com.squirrelbucket.daffodil.Daffodil;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModParticles {
    private static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES =
            DeferredRegister.create(Registries.PARTICLE_TYPE, Daffodil.MODID);

    public static final SimpleParticleType BLACKENED_CONDUIT_OPEN_EYE_TYPE = new SimpleParticleType(false);
    public static final SimpleParticleType BLACKENED_CONDUIT_CLOSED_EYE_TYPE = new SimpleParticleType(false);

    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> BLACKENED_CONDUIT_OPEN_EYE =
            PARTICLE_TYPES.register("blackened_conduit_open_eye", () -> BLACKENED_CONDUIT_OPEN_EYE_TYPE);
    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> BLACKENED_CONDUIT_CLOSED_EYE =
            PARTICLE_TYPES.register("blackened_conduit_closed_eye", () -> BLACKENED_CONDUIT_CLOSED_EYE_TYPE);

    private ModParticles() {}

    public static void register(IEventBus eventBus) {
        PARTICLE_TYPES.register(eventBus);
    }
}