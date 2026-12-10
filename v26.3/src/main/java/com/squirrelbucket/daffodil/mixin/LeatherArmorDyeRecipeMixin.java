package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.core.CustomLeatherArmorDyeing;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.DyeRecipe;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(DyeRecipe.class)
public abstract class LeatherArmorDyeRecipeMixin {
    @Inject(method = "assemble", at = @At("RETURN"))
    private void daffodil$applyCustomLeatherArmorDyes(
            CraftingInput input, CallbackInfoReturnable<ItemStack> callbackInfo) {
        CustomLeatherArmorDyeing.applyCustomDyes(callbackInfo.getReturnValue(), input);
    }
}