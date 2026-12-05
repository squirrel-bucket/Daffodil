package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.client.CustomDyeColors;
import com.squirrelbucket.daffodil.core.CustomDyeItem;
import com.squirrelbucket.daffodil.core.CustomWoolColorAccess;
import net.minecraft.core.component.DataComponents;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.sheep.Sheep;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(DyeItem.class)
public abstract class DyeItemMixin {
    @Inject(method = "interactLivingEntity", at = @At("HEAD"), cancellable = true)
    private void daffodil$dyeCustomSheep(ItemStack itemStack, Player player, LivingEntity target,
                                         InteractionHand hand,
                                         CallbackInfoReturnable<InteractionResult> callbackInfo) {
        if (!(target instanceof Sheep sheep) || !sheep.isAlive() || sheep.isSheared()) {
            return;
        }

        CustomDyeColors customColor = itemStack.getItem() instanceof CustomDyeItem customDye
                ? customDye.getCustomColor()
                : null;
        DyeColor dyeColor = customColor == null
                ? itemStack.get(DataComponents.DYE)
                : customColor.getVanillaCarrier();
        if (dyeColor == null) {
            return;
        }

        CustomWoolColorAccess colorAccess = (CustomWoolColorAccess) sheep;
        int currentCustomColor = colorAccess.daffodil$getCustomWoolColor();
        int newCustomColor = customColor == null ? -1 : customColor.getRgb();
        if (customColor == null && currentCustomColor == -1) {
            return;
        }
        if (newCustomColor == currentCustomColor) {
            callbackInfo.setReturnValue(InteractionResult.PASS);
            return;
        }

        sheep.level().playSound(player, sheep, SoundEvents.DYE_USE, SoundSource.PLAYERS, 1.0F, 1.0F);
        if (!player.level().isClientSide()) {
            sheep.setColor(dyeColor);
            colorAccess.daffodil$setCustomWoolColor(newCustomColor);
            itemStack.shrink(1);
        }
        callbackInfo.setReturnValue(InteractionResult.SUCCESS);
    }
}