package com.squirrelbucket.daffodil.client;

import com.squirrelbucket.daffodil.client.screen.CustomLoomScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.LoomScreen;
import net.minecraft.world.inventory.LoomMenu;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ScreenEvent;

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
}
