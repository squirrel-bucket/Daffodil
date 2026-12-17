package com.squirrelbucket.daffodil.core;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS = DeferredRegister.create(Registries.MOB_EFFECT, "daffodil");

    public static final DeferredHolder<MobEffect, MobEffect> BLACKENED_CONDUIT_POWER =
            MOB_EFFECTS.register("blackened_conduit_power", () -> new BlackenedConduitPowerEffect(MobEffectCategory.BENEFICIAL, 0xFF5500));
}

