package com.squirrelbucket.daffodil.core;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

@EventBusSubscriber(modid = "daffodil")
public class BlackenedConduitPowerEffect extends MobEffect {
    public BlackenedConduitPowerEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
        if (entity.isOnFire()) {
            entity.clearFire();
        }
        return true;
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return true;
    }

    @SubscribeEvent
    public static void onLivingIncomingDamage(LivingIncomingDamageEvent event) {
        if (event.getEntity().hasEffect(ModEffects.BLACKENED_CONDUIT_POWER)
                && event.getSource().is(DamageTypeTags.IS_FIRE)) {
            event.setCanceled(true);
        }
    }

    public static float boostLavaMovementSpeed(float movementSpeed, boolean inLava, int amplifier) {
        return inLava ? movementSpeed * (4.5F + amplifier * 0.375F) : movementSpeed;
    }

    public static double boostLavaSwimSpeed(double speed, boolean hasEffect, boolean inLava) {
        return hasEffect && inLava && speed != 0.0D ? speed * 2.0D : speed;
    }

    public static boolean shouldRenderFireOverlay(boolean hasEffect) {
        return !hasEffect;
    }
}