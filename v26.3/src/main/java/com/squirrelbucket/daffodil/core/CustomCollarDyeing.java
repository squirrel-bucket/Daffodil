package com.squirrelbucket.daffodil.core;

import com.squirrelbucket.daffodil.client.CustomDyeColors;
import net.minecraft.core.component.DataComponents;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.ItemStack;

public final class CustomCollarDyeing {
    private CustomCollarDyeing() {}

    public static boolean tryDye(TamableAnimal animal, Player player, ItemStack itemStack) {
        if (!(itemStack.getItem() instanceof DyeItem)) {
            return false;
        }

        CustomCollarEntityAccess colorAccess = (CustomCollarEntityAccess) animal;
        int currentCustomColor = colorAccess.daffodil$getCustomCollarColor();
        CustomDyeColors customColor = itemStack.getItem() instanceof CustomDyeItem customDye
                ? customDye.getCustomColor()
                : null;
        if (customColor == null && currentCustomColor == -1) {
            return false;
        }
        if (!animal.isTame() || !animal.isOwnedBy(player)) {
            return false;
        }

        DyeColor dyeColor = customColor == null
                ? itemStack.get(DataComponents.DYE)
                : customColor.getVanillaCarrier();
        if (dyeColor == null || customColor != null && customColor.getRgb() == currentCustomColor) {
            return false;
        }

        animal.level().playSound(player, animal, SoundEvents.DYE_USE, SoundSource.PLAYERS, 1.0F, 1.0F);
        if (!player.level().isClientSide()) {
            colorAccess.daffodil$setVanillaCollarColor(dyeColor);
            colorAccess.daffodil$setCustomCollarColor(customColor == null ? -1 : customColor.getRgb());
            itemStack.shrink(1);
        }
        return true;
    }
}