package com.squirrelbucket.daffodil.core;

import com.squirrelbucket.daffodil.client.CustomDyeColors;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.ARGB;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.DyedItemColor;
import net.minecraft.world.item.crafting.CraftingInput;

public final class CustomLeatherArmorDyeing {
    private CustomLeatherArmorDyeing() {}

    public static void applyCustomDyes(ItemStack result, CraftingInput input) {
        if (!isLeatherArmor(result)) {
            return;
        }

        ItemStack targetStack = ItemStack.EMPTY;
        for (int slot = 0; slot < input.size(); slot++) {
            ItemStack ingredient = input.getItem(slot);
            if (ingredient.getItem() == result.getItem()) {
                targetStack = ingredient;
                break;
            }
        }
        if (targetStack.isEmpty()) {
            return;
        }

        int redTotal = 0;
        int greenTotal = 0;
        int blueTotal = 0;
        int intensityTotal = 0;
        int colorCount = 0;
        DyedItemColor currentColor = targetStack.get(DataComponents.DYED_COLOR);
        if (currentColor != null) {
            int color = currentColor.rgb();
            int red = ARGB.red(color);
            int green = ARGB.green(color);
            int blue = ARGB.blue(color);
            redTotal += red;
            greenTotal += green;
            blueTotal += blue;
            intensityTotal += Math.max(red, Math.max(green, blue));
            colorCount++;
        }

        boolean hasCustomDye = false;
        for (int slot = 0; slot < input.size(); slot++) {
            ItemStack ingredient = input.getItem(slot);
            DyeColor dye = ingredient.get(DataComponents.DYE);
            if (dye == null) {
                continue;
            }

            int color;
            if (ingredient.getItem() instanceof CustomDyeItem customDye) {
                CustomDyeColors customColor = customDye.getCustomColor();
                color = customColor.getRgb();
                hasCustomDye = true;
            } else {
                color = VanillaDyeColors.textureDiffuseColor(dye);
            }

            int red = ARGB.red(color);
            int green = ARGB.green(color);
            int blue = ARGB.blue(color);
            redTotal += red;
            greenTotal += green;
            blueTotal += blue;
            intensityTotal += Math.max(red, Math.max(green, blue));
            colorCount++;
        }

        if (!hasCustomDye || colorCount == 0) {
            return;
        }

        int red = redTotal / colorCount;
        int green = greenTotal / colorCount;
        int blue = blueTotal / colorCount;
        float averageIntensity = (float) intensityTotal / colorCount;
        int resultIntensity = Math.max(red, Math.max(green, blue));
        if (resultIntensity != 0) {
            red = (int) (red * averageIntensity / resultIntensity);
            green = (int) (green * averageIntensity / resultIntensity);
            blue = (int) (blue * averageIntensity / resultIntensity);
        }

        result.set(DataComponents.DYED_COLOR, new DyedItemColor(ARGB.color(0, red, green, blue)));
    }

    private static boolean isLeatherArmor(ItemStack stack) {
        return stack.is(Items.LEATHER_HELMET)
                || stack.is(Items.LEATHER_CHESTPLATE)
                || stack.is(Items.LEATHER_LEGGINGS)
                || stack.is(Items.LEATHER_BOOTS)
                || stack.is(Items.LEATHER_HORSE_ARMOR);
    }
}