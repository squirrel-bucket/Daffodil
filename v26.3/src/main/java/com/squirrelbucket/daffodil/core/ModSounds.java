package com.squirrelbucket.daffodil.core;

import com.squirrelbucket.daffodil.Daffodil;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModSounds {
    private static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(Registries.SOUND_EVENT, Daffodil.MODID);

    public static final DeferredHolder<SoundEvent, SoundEvent> MUSIC_DISC_BOREALIS = SOUND_EVENTS.register("music_disc.borealis",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Daffodil.MODID, "music_disc.borealis")));

    private ModSounds() {}

    public static void register(IEventBus eventBus) {
        SOUND_EVENTS.register(eventBus);
    }
}