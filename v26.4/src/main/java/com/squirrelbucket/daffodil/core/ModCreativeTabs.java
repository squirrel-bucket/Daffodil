package com.squirrelbucket.daffodil.core;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModCreativeTabs {
    public static final String MODID = "daffodil";

    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);
    public static final ResourceKey<CreativeModeTab> DAFFODIL_TAB_KEY = ResourceKey.create(
            Registries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath(MODID, "daffodil_tab"));

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> DAFFODIL_TAB =
            TABS.register("daffodil_tab",
                    () -> CreativeModeTab.builder()
                            .title(Component.translatable("itemGroup.daffodil.daffodil_tab"))
                            .icon(() -> ModItems.DAFFODIL_WOOL_ITEM.get().getDefaultInstance())
                            .build());

    public static void register(IEventBus eventBus) {
        TABS.register(eventBus);
    }
}
