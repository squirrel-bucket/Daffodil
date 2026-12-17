package com.squirrelbucket.daffodil.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.squirrelbucket.daffodil.core.ModBlocks;
import net.minecraft.client.renderer.blockentity.ConduitRenderer;
import net.minecraft.client.renderer.blockentity.state.ConduitRenderState;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(ConduitRenderer.class)
public abstract class BlackenedConduitRendererMixin {
    private static final SpriteId DAFFODIL$BLACKENED_BASE = texture("base");
    private static final SpriteId DAFFODIL$BLACKENED_CAGE = texture("cage");
    private static final SpriteId DAFFODIL$BLACKENED_WIND = texture("wind");
    private static final SpriteId DAFFODIL$BLACKENED_VERTICAL_WIND = texture("wind_vertical");
    private static final SpriteId DAFFODIL$BLACKENED_OPEN_EYE = texture("open_eye");
    private static final SpriteId DAFFODIL$BLACKENED_CLOSED_EYE = texture("closed_eye");

    @ModifyArg(
            method = "submit",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/resources/model/sprite/SpriteGetter;get(Lnet/minecraft/client/resources/model/sprite/SpriteId;)Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;",
                    ordinal = 0
            ),
            index = 0
    )
    private SpriteId daffodil$useBlackenedInactiveShell(SpriteId vanillaTexture,
                                                         @Local(argsOnly = true) ConduitRenderState state) {
        return isBlackenedConduit(state) ? DAFFODIL$BLACKENED_BASE : vanillaTexture;
    }

    @ModifyArg(
            method = "submit",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/resources/model/sprite/SpriteGetter;get(Lnet/minecraft/client/resources/model/sprite/SpriteId;)Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;",
                    ordinal = 1
            ),
            index = 0
    )
    private SpriteId daffodil$useBlackenedActiveCage(SpriteId vanillaTexture,
                                                      @Local(argsOnly = true) ConduitRenderState state) {
        return isBlackenedConduit(state) ? DAFFODIL$BLACKENED_CAGE : vanillaTexture;
    }

    @ModifyArg(
            method = "submit",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/resources/model/sprite/SpriteGetter;get(Lnet/minecraft/client/resources/model/sprite/SpriteId;)Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;",
                    ordinal = 2
            ),
            index = 0
    )
    private SpriteId daffodil$useBlackenedWind(SpriteId vanillaTexture,
                                                @Local(argsOnly = true) ConduitRenderState state) {
        if (!isBlackenedConduit(state)) {
            return vanillaTexture;
        }
        return state.animationPhase == 1 ? DAFFODIL$BLACKENED_VERTICAL_WIND : DAFFODIL$BLACKENED_WIND;
    }

    @ModifyArg(
            method = "submit",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/resources/model/sprite/SpriteGetter;get(Lnet/minecraft/client/resources/model/sprite/SpriteId;)Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;",
                    ordinal = 3
            ),
            index = 0
    )
    private SpriteId daffodil$useBlackenedEye(SpriteId vanillaTexture,
                                               @Local(argsOnly = true) ConduitRenderState state) {
        return isBlackenedConduit(state)
                ? (state.isHunting ? DAFFODIL$BLACKENED_OPEN_EYE : DAFFODIL$BLACKENED_CLOSED_EYE)
                : vanillaTexture;
    }

    private static boolean isBlackenedConduit(ConduitRenderState state) {
        BlockState blockState = ((BlackenedConduitRenderStateAccessor) state).daffodil$getBlockState();
        return blockState.is(ModBlocks.BLACKENED_CONDUIT.get());
    }

    private static SpriteId texture(String name) {
        return new SpriteId(TextureAtlas.LOCATION_BLOCKS,
                Identifier.fromNamespaceAndPath("daffodil", "entity/blackened_conduit/" + name));
    }
}