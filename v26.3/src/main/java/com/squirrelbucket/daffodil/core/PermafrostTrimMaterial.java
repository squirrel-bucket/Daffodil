package com.squirrelbucket.daffodil.core;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.equipment.trim.ArmorTrim;
import net.minecraft.world.item.equipment.trim.TrimMaterial;
import org.jspecify.annotations.Nullable;

public final class PermafrostTrimMaterial {
    private PermafrostTrimMaterial() {}

    public static boolean isPermafrost(@Nullable ArmorTrim trim) {
        return trim != null && trim.material().unwrapKey()
                .map(PermafrostTrimMaterial::isPermafrost)
                .orElse(false);
    }

    public static boolean isPermafrost(ResourceKey<TrimMaterial> material) {
        return ModItems.PERMAFROST.equals(material);
    }
}