package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.core.CustomFireworkColors;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.FireworkStarFadeRecipe;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FireworkStarFadeRecipe.class)
public abstract class FireworkStarFadeRecipeMixin {
    @Inject(method = "assemble", at = @At("RETURN"))
    private void daffodil$applyCustomFadeColors(CraftingInput input, CallbackInfoReturnable<ItemStack> callbackInfo) {
        CustomFireworkColors.applyFadeColors(callbackInfo.getReturnValue(), input);
    }
}