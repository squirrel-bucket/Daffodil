package com.squirrelbucket.daffodil.core;

import com.squirrelbucket.daffodil.client.CustomDyeColors;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.LootTable;

public final class CustomSheepWool {
    private CustomSheepWool() {}

    public static Item getWoolItem(int rgb) {
        CustomDyeColors color = getColor(rgb);
        if (color == null) {
            return null;
        }

        return switch (color) {
            case DAFFODIL -> ModItems.DAFFODIL_WOOL_ITEM.get();
            case BURGUNDY -> ModItems.BURGUNDY_WOOL_ITEM.get();
            case SCARLET -> ModItems.SCARLET_WOOL_ITEM.get();
            case PLUM -> ModItems.PLUM_WOOL_ITEM.get();
            case MINT_GREEN -> ModItems.MINT_GREEN_WOOL_ITEM.get();
            case CORAL -> ModItems.CORAL_WOOL_ITEM.get();
        };
    }

    public static ResourceKey<LootTable> getShearingLootTable(int rgb, ResourceKey<LootTable> fallback) {
        CustomDyeColors color = getColor(rgb);
        if (color == null) {
            return fallback;
        }

        return ResourceKey.create(Registries.LOOT_TABLE,
                Identifier.fromNamespaceAndPath("daffodil", "shearing/sheep/" + color.getSerializedName()));
    }

    private static CustomDyeColors getColor(int rgb) {
        for (CustomDyeColors color : CustomDyeColors.values()) {
            if (color.getRgb() == rgb) {
                return color;
            }
        }
        return null;
    }
}