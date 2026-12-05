package com.squirrelbucket.daffodil.client;

import com.squirrelbucket.daffodil.client.renderer.CustomBannerItemRenderer;
import com.squirrelbucket.daffodil.client.renderer.CustomBannerRenderer;
import com.squirrelbucket.daffodil.client.renderer.CustomCushionRenderer;
import com.squirrelbucket.daffodil.client.renderer.CustomShulkerBoxRenderer;
import com.squirrelbucket.daffodil.client.renderer.PlumBoatRenderer;
import com.squirrelbucket.daffodil.client.screen.CustomLoomScreen;
import com.squirrelbucket.daffodil.core.ModBlockEntities;
import com.squirrelbucket.daffodil.core.ModEntities;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.LoomScreen;
import net.minecraft.client.renderer.blockentity.HangingSignRenderer;
import net.minecraft.client.renderer.blockentity.StandingSignRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.LoomMenu;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterSpecialModelRendererEvent;
import net.neoforged.neoforge.client.event.ScreenEvent;

@EventBusSubscriber(modid = "daffodil", value = Dist.CLIENT)
public final class ClientModEvents {
    private ClientModEvents() {}

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(ModBlockEntities.CUSTOM_BANNER.get(), CustomBannerRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.CUSTOM_SHULKER_BOX.get(), CustomShulkerBoxRenderer::new);
        event.registerBlockEntityRenderer(BlockEntityTypes.BANNER, CustomBannerRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.PLUM_SIGN.get(), StandingSignRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.PLUM_HANGING_SIGN.get(), HangingSignRenderer::new);
        event.registerEntityRenderer(ModEntities.PLUM_BOAT.get(), context -> new PlumBoatRenderer(context, false));
        event.registerEntityRenderer(ModEntities.PLUM_CHEST_BOAT.get(), context -> new PlumBoatRenderer(context, true));
        event.registerEntityRenderer(ModEntities.CUSTOM_CUSHION.get(), CustomCushionRenderer::new);
    }

    @SubscribeEvent
    public static void registerSpecialModelRenderers(RegisterSpecialModelRendererEvent event) {
        event.register(Identifier.fromNamespaceAndPath("daffodil", "custom_banner"),
                CustomBannerItemRenderer.Unbaked.MAP_CODEC);
    }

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
