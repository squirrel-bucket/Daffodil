package com.squirrelbucket.daffodil.client;

import com.squirrelbucket.daffodil.client.screen.CustomLoomScreen;
import com.squirrelbucket.daffodil.core.ModEffects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.LoomScreen;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.inventory.LoomMenu;
import net.minecraft.world.level.material.FogType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.neoforge.client.event.ViewportEvent;

@EventBusSubscriber(modid = "daffodil", value = Dist.CLIENT)
public final class ClientModEvents {
    private ClientModEvents() {}

    @SubscribeEvent
    public static void renderLoomPreview(ScreenEvent.Render.Foreground event) {
        if (!(event.getScreen() instanceof LoomScreen screen)) {
            return;
        }

        LoomMenu menu = screen.getMenu();
        int leftPos = (Minecraft.getInstance().getWindow().getGuiScaledWidth() - 176) / 2;
        int topPos = (Minecraft.getInstance().getWindow().getGuiScaledHeight() - 166) / 2;
        CustomLoomScreen.drawPreview(event.getGuiGraphics(), menu, leftPos, topPos);
    }

    @SubscribeEvent
    public static void onRenderFog(ViewportEvent.RenderFog event) {
        if (event.getType() == FogType.LAVA) {
            Entity entity = event.getCamera().entity();
            if (entity instanceof LivingEntity living && living.hasEffect(ModEffects.BLACKENED_CONDUIT_POWER)) {
                FogData fogData = event.getFogData();
                fogData.environmentalStart = 0.0f;
                fogData.environmentalEnd = 32.0f;
                fogData.renderDistanceStart = 0.0f;
                fogData.renderDistanceEnd = 32.0f;
            }
        }
    }

}
