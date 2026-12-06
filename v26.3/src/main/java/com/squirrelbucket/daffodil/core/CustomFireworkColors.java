package com.squirrelbucket.daffodil.core;

import com.squirrelbucket.daffodil.client.CustomDyeColors;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.FireworkExplosion;
import net.minecraft.world.item.crafting.CraftingInput;

public final class CustomFireworkColors {
    private CustomFireworkColors() {}

    public static void applyBaseColors(ItemStack result, CraftingInput input) {
        applyColors(result, input, false);
    }

    public static void applyFadeColors(ItemStack result, CraftingInput input) {
        applyColors(result, input, true);
    }

    private static void applyColors(ItemStack result, CraftingInput input, boolean fadeColors) {
        FireworkExplosion explosion = result.get(DataComponents.FIREWORK_EXPLOSION);
        if (explosion == null) {
            return;
        }

        IntList colors = new IntArrayList(fadeColors ? explosion.fadeColors() : explosion.colors());
        boolean changed = false;
        int dyeIndex = 0;
        for (int slot = 0; slot < input.size(); slot++) {
            ItemStack ingredient = input.getItem(slot);
            if (!ingredient.has(DataComponents.DYE)) {
                continue;
            }

            if (ingredient.getItem() instanceof CustomDyeItem customDye && dyeIndex < colors.size()) {
                CustomDyeColors customColor = customDye.getCustomColor();
                colors.set(dyeIndex, customColor.getRgb() & 0x00FFFFFF);
                changed = true;
            }
            dyeIndex++;
        }

        if (changed) {
            result.set(DataComponents.FIREWORK_EXPLOSION, fadeColors
                    ? new FireworkExplosion(explosion.shape(), explosion.colors(), colors,
                            explosion.hasTrail(), explosion.hasTwinkle())
                    : new FireworkExplosion(explosion.shape(), colors, explosion.fadeColors(),
                            explosion.hasTrail(), explosion.hasTwinkle()));
        }
    }
}