package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.core.PermafrostTrimMaterial;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.PowderSnowBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PowderSnowBlock.class)
public class PermafrostBootsMixin {
    @Inject(method = "canEntityWalkOnPowderSnow", at = @At("RETURN"), cancellable = true)
    private static void daffodil$allowPermafrostTrimmedBoots(
            Entity entity, CallbackInfoReturnable<Boolean> callbackInfo) {
        if (callbackInfo.getReturnValueZ()) {
            return;
        }
        if (!(entity instanceof LivingEntity livingEntity)) {
            return;
        }
        ItemStack boots = livingEntity.getItemBySlot(EquipmentSlot.FEET);
        if (PermafrostTrimMaterial.isPermafrost(boots.get(DataComponents.TRIM))) {
            callbackInfo.setReturnValue(true);
        }
    }
}
