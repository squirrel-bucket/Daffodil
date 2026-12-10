package com.squirrelbucket.daffodil.core;

import com.squirrelbucket.daffodil.client.CustomDyeColors;
import net.minecraft.core.component.DataComponents;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.entity.SignTextSlot;

public class CustomDyeItem extends DyeItem {
    private final CustomDyeColors customColor;

    public CustomDyeItem(CustomDyeColors customColor, Properties properties) {
        super(properties.component(DataComponents.DYE, customColor.getVanillaCarrier()));
        this.customColor = customColor;
    }

    public CustomDyeColors getCustomColor() { return customColor; }

    @Override
    public boolean tryApplyToSign(Level level, SignBlockEntity sign, SignTextSlot slot,
                                  ItemStack item, Player player) {
        if (sign.updateText(text -> CustomSignTextColor.withColor(text, customColor), slot)) {
            level.playSound(null, sign.getBlockPos(), SoundEvents.DYE_USE, SoundSource.BLOCKS, 1.0F, 1.0F);
            return true;
        }

        return false;
    }
}
