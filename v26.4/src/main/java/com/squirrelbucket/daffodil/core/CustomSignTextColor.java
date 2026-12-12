package com.squirrelbucket.daffodil.core;

import com.squirrelbucket.daffodil.client.CustomDyeColors;
import net.minecraft.world.level.block.entity.SignText;

public final class CustomSignTextColor {
    private CustomSignTextColor() {}

    public static SignText withColor(SignText text, CustomDyeColors customColor) {
        int rgb = customColor.getRgb() & 0x00FFFFFF;
        return text.asMutable()
                .setColor(customColor.getVanillaCarrier())
                .modifyLines(line -> line.copy().withStyle(style -> style.withColor(rgb)))
                .asImmutable();
    }
}