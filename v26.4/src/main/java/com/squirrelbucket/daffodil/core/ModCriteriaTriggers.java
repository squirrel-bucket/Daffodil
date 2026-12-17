package com.squirrelbucket.daffodil.core;

import com.squirrelbucket.daffodil.Daffodil;
import net.minecraft.advancements.triggers.CriterionTrigger;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModCriteriaTriggers {
    private static final DeferredRegister<CriterionTrigger<?>> TRIGGER_TYPES =
            DeferredRegister.create(Registries.TRIGGER_TYPE, Daffodil.MODID);

    public static final DeferredHolder<CriterionTrigger<?>, FurnaceFuelTrigger> FURNACE_FUEL =
            TRIGGER_TYPES.register("furnace_fuel", FurnaceFuelTrigger::new);

    private ModCriteriaTriggers() {}

    public static void register(IEventBus eventBus) {
        TRIGGER_TYPES.register(eventBus);
    }
}