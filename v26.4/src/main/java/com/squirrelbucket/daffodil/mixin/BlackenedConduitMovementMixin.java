package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.core.BlackenedConduitPowerEffect;
import com.squirrelbucket.daffodil.core.ModEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(Entity.class)
public abstract class BlackenedConduitMovementMixin {
    @ModifyVariable(method = "moveRelative", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private float daffodil$boostBlackenedConduitLavaMovement(float movementSpeed) {
        Entity entity = (Entity) (Object) this;
        if (entity instanceof LivingEntity livingEntity && livingEntity.hasEffect(ModEffects.BLACKENED_CONDUIT_POWER)) {
            int amplifier = livingEntity.getEffect(ModEffects.BLACKENED_CONDUIT_POWER).getAmplifier();
            return BlackenedConduitPowerEffect.boostLavaMovementSpeed(
                    movementSpeed, livingEntity.isInLava(), amplifier);
        }
        return movementSpeed;
    }
}