package com.squirrelbucket.daffodil.core;

import java.util.Optional;

import com.squirrelbucket.daffodil.client.CustomDyeColors;
import net.minecraft.core.component.DataComponents;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.monster.Shulker;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.ItemStack;

public final class CustomShulkerDyeing {
    private CustomShulkerDyeing() {}

    public static boolean tryDye(Shulker shulker, Player player, ItemStack itemStack) {
        if (!(itemStack.getItem() instanceof DyeItem)) {
            return false;
        }

        CustomShulkerColorAccess colorAccess = (CustomShulkerColorAccess) shulker;
        int currentCustomColor = colorAccess.daffodil$getCustomShulkerColor();
        CustomDyeColors customColor = itemStack.getItem() instanceof CustomDyeItem customDye
                ? customDye.getCustomColor()
                : null;
        DyeColor targetColor = customColor == null
                ? itemStack.get(DataComponents.DYE)
                : customColor.getVanillaCarrier();
        if (targetColor == null
                || (customColor == null && currentCustomColor == -1 && shulker.getColor() == targetColor)
                || (customColor != null && customColor.getRgb() == currentCustomColor)) {
            return false;
        }

        shulker.level().playSound(player, shulker, SoundEvents.DYE_USE, SoundSource.PLAYERS, 1.0F, 1.0F);
        if (!player.level().isClientSide()) {
            ((ShulkerVariantAccess) shulker).daffodil$setShulkerVariant(Optional.of(targetColor));
            colorAccess.daffodil$setCustomShulkerColor(customColor == null ? -1 : customColor.getRgb());
            itemStack.shrink(1);
        }
        return true;
    }
}