package com.squirrelbucket.daffodil.client;

import com.squirrelbucket.daffodil.core.ModBlocks;
import com.squirrelbucket.daffodil.core.customBlocks.LayeredDustWireBlock;
import com.squirrelbucket.daffodil.core.customBlocks.ChargedGlowstoneWireBlock;
import net.minecraft.world.level.block.RedstoneWireBlock;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

import java.util.List;

@EventBusSubscriber(modid = "daffodil", value = Dist.CLIENT)
public final class ChargedGlowstoneClientEvents {
    private ChargedGlowstoneClientEvents() {}

    @SubscribeEvent
    public static void registerChargedGlowstoneTint(RegisterColorHandlersEvent.BlockTintSources event) {
        event.register(List.of(state -> ChargedGlowstoneWireBlock.getTintColor(state.getValue(
                        ChargedGlowstoneWireBlock.POWER))),
                ModBlocks.CHARGED_GLOWSTONE_WIRE.get());
        event.register(List.of(
                        state -> RedstoneWireBlock.getColorForPower(state.getValue(
                                LayeredDustWireBlock.REDSTONE_POWER)),
                        state -> ChargedGlowstoneWireBlock.getTintColor(state.getValue(
                                LayeredDustWireBlock.CHARGED_POWER))),
                ModBlocks.LAYERED_DUST_WIRE.get());
    }
}