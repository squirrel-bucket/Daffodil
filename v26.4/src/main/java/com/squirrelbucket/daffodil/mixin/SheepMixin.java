package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.client.CustomDyeColors;
import com.squirrelbucket.daffodil.core.ModAttachments;
import com.squirrelbucket.daffodil.core.CustomWoolColorAccess;
import net.minecraft.world.entity.animal.sheep.Sheep;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(Sheep.class)
public abstract class SheepMixin implements CustomWoolColorAccess {
    @Override
    public int daffodil$getCustomWoolColor() {
        Sheep sheep = (Sheep) (Object) this;
        return sheep.hasData(ModAttachments.CUSTOM_SHEEP_WOOL_COLOR)
                ? sheep.getData(ModAttachments.CUSTOM_SHEEP_WOOL_COLOR)
                : -1;
    }

    @Override
    public void daffodil$setCustomWoolColor(int color) {
        if (color != -1 && !daffodil$isCustomDyeColor(color)) {
            color = -1;
        }
        Sheep sheep = (Sheep) (Object) this;
        if (color == -1) {
            sheep.removeData(ModAttachments.CUSTOM_SHEEP_WOOL_COLOR);
        } else {
            sheep.setData(ModAttachments.CUSTOM_SHEEP_WOOL_COLOR, color);
        }
    }

    @Unique
    private static boolean daffodil$isCustomDyeColor(int rgb) {
        for (CustomDyeColors color : CustomDyeColors.values()) {
            if (color.getRgb() == rgb) {
                return true;
            }
        }
        return false;
    }
}