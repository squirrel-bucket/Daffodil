package com.squirrelbucket.daffodil.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.squirrelbucket.daffodil.core.customBlocks.BlackenedConduitLogic;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.ConduitBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ConduitBlockEntity.class)
public abstract class BlackenedConduitEffectMixin {
    @Redirect(
            method = "applyEffects",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/player/Player;isInWaterOrRain()Z"
            )
    )
    private static boolean daffodil$requireLavaForBlackenedConduitEffect(
            Player player,
            @Local(argsOnly = true) Level level,
            @Local(argsOnly = true) BlockPos conduitPos) {
        return BlackenedConduitLogic.shouldAffectPlayer(level.getBlockState(conduitPos),
                player.isInWaterOrRain(), player.isInLava());
    }

    @ModifyArg(
            method = "applyEffects",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/effect/MobEffectInstance;<init>(Lnet/minecraft/core/Holder;IIZZ)V"
            ),
            index = 0
    )
    private static Holder<MobEffect> daffodil$applyBlackenedConduitEffect(
            Holder<MobEffect> vanillaEffect,
            @Local(argsOnly = true) Level level,
            @Local(argsOnly = true) BlockPos conduitPos) {
        return BlackenedConduitLogic.effectFor(level.getBlockState(conduitPos));
    }
}