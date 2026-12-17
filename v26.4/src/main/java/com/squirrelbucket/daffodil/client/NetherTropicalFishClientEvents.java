package com.squirrelbucket.daffodil.client;

import com.squirrelbucket.daffodil.entity.NetherTropicalFish;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = "daffodil", value = Dist.CLIENT)
public final class NetherTropicalFishClientEvents {
    private NetherTropicalFishClientEvents() {}

    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(NetherTropicalFish.layerLocation(), NetherTropicalFish::createBodyLayer);
    }
}