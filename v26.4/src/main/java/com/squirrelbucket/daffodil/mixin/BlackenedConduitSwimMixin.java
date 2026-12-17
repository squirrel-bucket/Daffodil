package com.squirrelbucket.daffodil.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.squirrelbucket.daffodil.core.BlackenedConduitPowerEffect;
import com.squirrelbucket.daffodil.core.ModEffects;
import java.util.List;
import net.minecraft.core.Holder;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.common.extensions.ILivingEntityExtension;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(value = ILivingEntityExtension.class, remap = false)
public interface BlackenedConduitSwimMixin {
    @ModifyVariable(method = "jumpInLiquid", at = @At("HEAD"), argsOnly = true, ordinal = 1, remap = false)
    private double daffodil$boostBlackenedConduitLavaSwimUpwardAcceleration(
            double acceleration, @Local(argsOnly = true) List<Holder<Fluid>> fluidTypes) {
        LivingEntity livingEntity = ((ILivingEntityExtension) (Object) this).self();
        boolean inLava = fluidTypes.stream().anyMatch(fluid -> fluid.is(FluidTags.LAVA));
        return BlackenedConduitPowerEffect.boostLavaSwimSpeed(
                acceleration, livingEntity.hasEffect(ModEffects.BLACKENED_CONDUIT_POWER), inLava);
    }

    @ModifyVariable(method = "goDownInLiquid", at = @At("STORE"), ordinal = 0, remap = false)
    private double daffodil$boostBlackenedConduitLavaSwimDownwardAcceleration(
            double multiplier, @Local(argsOnly = true) Fluid fluid) {
        LivingEntity livingEntity = ((ILivingEntityExtension) (Object) this).self();
        boolean inLava = fluid.builtInRegistryHolder().is(FluidTags.LAVA);
        return BlackenedConduitPowerEffect.boostLavaSwimSpeed(
                multiplier, livingEntity.hasEffect(ModEffects.BLACKENED_CONDUIT_POWER), inLava);
    }
}