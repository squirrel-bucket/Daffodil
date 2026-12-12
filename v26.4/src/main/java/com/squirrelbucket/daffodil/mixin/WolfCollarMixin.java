package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.core.CustomCollarDyeing;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Wolf.class)
public abstract class WolfCollarMixin {
    @Inject(method = "mobInteract", at = @At("HEAD"), cancellable = true)
    private void daffodil$dyeCollar(Player player, InteractionHand hand,
                                    CallbackInfoReturnable<InteractionResult> callbackInfo) {
        ItemStack itemStack = player.getItemInHand(hand);
        if (CustomCollarDyeing.tryDye((Wolf) (Object) this, player, itemStack)) {
            callbackInfo.setReturnValue(InteractionResult.SUCCESS);
        }
    }
}