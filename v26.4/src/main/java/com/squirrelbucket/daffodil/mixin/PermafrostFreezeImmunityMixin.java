package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.core.PermafrostTrimMaterial;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class PermafrostFreezeImmunityMixin {

        @Inject(method = "canFreeze", at = @At("RETURN"), cancellable = true)
        private void daffodil$preventFreezingWithPermafrostTrim(
                CallbackInfoReturnable<Boolean> callbackInfo) {
            if (!callbackInfo.getReturnValueZ()) {
                return;
            }

            LivingEntity livingEntity = (LivingEntity) (Object) this;

            for(EquipmentSlot slot : EquipmentSlotGroup.ARMOR){
                if(PermafrostTrimMaterial.isPermafrost(livingEntity.getItemBySlot(slot).get(DataComponents.TRIM)))
                {
                    callbackInfo.setReturnValue(false);
                    return;
                }
        }
    }
}
