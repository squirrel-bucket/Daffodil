package com.squirrelbucket.daffodil.core;

import net.minecraft.util.CommonColors;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.component.FireworkExplosion;

public final class VanillaDyeColors {
    private VanillaDyeColors() {}

    public static int textureDiffuseColor(DyeColor color) {
        return CommonColors.TEXTURE_TINT_COLORS.pick(color);
    }

    public static int fireworkColor(DyeColor color) {
        return FireworkExplosion.defaultFireworkTint(color);
    }
}