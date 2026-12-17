package com.squirrelbucket.daffodil.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.squirrelbucket.daffodil.core.ModBlocks;
import com.squirrelbucket.daffodil.core.ModParticles;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.ConduitBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(ConduitBlockEntity.class)
public abstract class BlackenedConduitParticleMixin {
    @ModifyArg(
            method = "animationTick",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/Level;addParticle(Lnet/minecraft/core/particles/ParticleOptions;DDDDDD)V"
            ),
            index = 0
    )
    private static ParticleOptions daffodil$useBlackenedEyeParticles(
            ParticleOptions particle,
            @Local(argsOnly = true) Level level,
            @Local(argsOnly = true) BlockPos conduitPos) {
        if (particle != ParticleTypes.NAUTILUS
                || !level.getBlockState(conduitPos).is(ModBlocks.BLACKENED_CONDUIT.get())) {
            return particle;
        }

        if (level.getBlockEntity(conduitPos) instanceof ConduitBlockEntity conduit && conduit.isHunting()) {
            return ModParticles.BLACKENED_CONDUIT_OPEN_EYE_TYPE;
        }
        return ModParticles.BLACKENED_CONDUIT_CLOSED_EYE_TYPE;
    }
}