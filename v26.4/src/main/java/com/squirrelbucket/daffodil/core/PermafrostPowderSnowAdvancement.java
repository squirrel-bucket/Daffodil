package com.squirrelbucket.daffodil.core;

import net.minecraft.resources.Identifier;

public final class PermafrostPowderSnowAdvancement {
    public static final Identifier VANILLA_ADVANCEMENT_ID = Identifier.fromNamespaceAndPath(
            "minecraft", "adventure/walk_on_powder_snow_with_leather_boots");
    public static final Identifier CUSTOM_ADVANCEMENT_ID = Identifier.fromNamespaceAndPath(
            "daffodil", "adventure/permafrost_leather_boots_on_powder_snow");

    private PermafrostPowderSnowAdvancement() {}

    public static boolean shouldBlockAward(Identifier advancementId) {
        return VANILLA_ADVANCEMENT_ID.equals(advancementId);
    }
}