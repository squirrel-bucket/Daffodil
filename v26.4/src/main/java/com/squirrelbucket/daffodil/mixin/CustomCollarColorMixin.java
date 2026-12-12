package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.client.CustomDyeColors;
import com.squirrelbucket.daffodil.core.CustomCollarEntityAccess;
import com.squirrelbucket.daffodil.core.ModAttachments;
import net.minecraft.world.entity.animal.feline.Cat;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.item.DyeColor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({Wolf.class, Cat.class})
public abstract class CustomCollarColorMixin implements CustomCollarEntityAccess {
    @Invoker("setCollarColor")
    public abstract void daffodil$setVanillaCollarColor(DyeColor color);

    @Override
    public int daffodil$getCustomCollarColor() {
        net.minecraft.world.entity.Entity animal = (net.minecraft.world.entity.Entity) (Object) this;
        return animal.hasData(ModAttachments.CUSTOM_COLLAR_COLOR)
                ? animal.getData(ModAttachments.CUSTOM_COLLAR_COLOR)
                : -1;
    }

    @Override
    public void daffodil$setCustomCollarColor(int color) {
        if (color != -1 && !daffodil$isCustomDyeColor(color)) {
            color = -1;
        }
        net.minecraft.world.entity.Entity animal = (net.minecraft.world.entity.Entity) (Object) this;
        if (color == -1) {
            animal.removeData(ModAttachments.CUSTOM_COLLAR_COLOR);
        } else {
            animal.setData(ModAttachments.CUSTOM_COLLAR_COLOR, color);
        }
    }

    private static boolean daffodil$isCustomDyeColor(int rgb) {
        for (CustomDyeColors color : CustomDyeColors.values()) {
            if (color.getRgb() == rgb) {
                return true;
            }
        }
        return false;
    }
}