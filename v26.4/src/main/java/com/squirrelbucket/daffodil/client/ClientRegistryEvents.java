package com.squirrelbucket.daffodil.client;

import com.squirrelbucket.daffodil.client.renderer.BlackenedConduitItemRenderer;
import com.squirrelbucket.daffodil.client.renderer.CustomBannerItemRenderer;
import com.squirrelbucket.daffodil.client.renderer.CustomBannerRenderer;
import com.squirrelbucket.daffodil.client.renderer.CustomCushionRenderer;
import com.squirrelbucket.daffodil.client.renderer.CustomShulkerBoxRenderer;
import com.squirrelbucket.daffodil.client.renderer.PlumBoatRenderer;
import com.squirrelbucket.daffodil.entity.NetherTropicalFishEntity;
import com.squirrelbucket.daffodil.entity.NetherTropicalFishRenderer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.HangingSignRenderer;
import net.minecraft.client.renderer.blockentity.StandingSignRenderer;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.entity.BlockEntity;

public final class ClientRegistryEvents {
    private ClientRegistryEvents() {}

    public static void registerClientRegistries() {
        registerBlockEntityRenderer("custom_banner", CustomBannerRenderer::new);
        registerBlockEntityRenderer("custom_shulker_box", CustomShulkerBoxRenderer::new);
        registerBlockEntityRenderer("plum_sign", StandingSignRenderer::new);
        registerBlockEntityRenderer("plum_hanging_sign", HangingSignRenderer::new);

        registerEntityRenderer("plum_boat", context -> new PlumBoatRenderer(context, false));
        registerEntityRenderer("plum_chest_boat", context -> new PlumBoatRenderer(context, true));
        registerEntityRenderer("custom_cushion", CustomCushionRenderer::new);
        registerEntityRenderer("nether_tropical_fish", NetherTropicalFishRenderer::new);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE,
                Identifier.fromNamespaceAndPath("daffodil", "custom_banner"),
                CustomBannerItemRenderer.Unbaked.MAP_CODEC);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE,
                Identifier.fromNamespaceAndPath("daffodil", "blackened_conduit"),
                BlackenedConduitItemRenderer.Unbaked.MAP_CODEC);
    }

    private static <T extends BlockEntity, S extends BlockEntityRenderState> void registerBlockEntityRenderer(
            String name, BlockEntityRendererProvider<T, S> renderer) {
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER,
                Identifier.fromNamespaceAndPath("daffodil", name), renderer);
    }

    private static <T extends Entity> void registerEntityRenderer(String name, EntityRendererProvider<T> renderer) {
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER,
                Identifier.fromNamespaceAndPath("daffodil", name), renderer);
    }
}