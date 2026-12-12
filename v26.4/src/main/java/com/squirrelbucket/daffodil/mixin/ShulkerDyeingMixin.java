package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.core.CustomShulkerDyeing;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Shulker;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Mob.class)
public abstract class ShulkerDyeingMixin {
    @Inject(method = "mobInteract", at = @At("HEAD"), cancellable = true)
    private void daffodil$dyeShulker(Player player, InteractionHand hand,
                                    CallbackInfoReturnable<InteractionResult> callbackInfo) {
        if ((Object) this instanceof Shulker shulker) {
            ItemStack itemStack = player.getItemInHand(hand);
            if (CustomShulkerDyeing.tryDye(shulker, player, itemStack)) {
                callbackInfo.setReturnValue(InteractionResult.SUCCESS);
            }
        }
    }
}