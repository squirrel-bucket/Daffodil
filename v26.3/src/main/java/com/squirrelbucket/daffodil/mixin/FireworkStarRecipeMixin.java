package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.core.CustomFireworkColors;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.FireworkStarRecipe;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FireworkStarRecipe.class)
public abstract class FireworkStarRecipeMixin {
    @Inject(method = "assemble", at = @At("RETURN"))
    private void daffodil$applyCustomColors(CraftingInput input, CallbackInfoReturnable<ItemStack> callbackInfo) {
        CustomFireworkColors.applyBaseColors(callbackInfo.getReturnValue(), input);
    }
}