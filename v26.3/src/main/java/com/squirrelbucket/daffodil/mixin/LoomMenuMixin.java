package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.client.CustomDyeColors;
import com.squirrelbucket.daffodil.core.CustomBannerPatternColors;
import com.squirrelbucket.daffodil.core.CustomDyeItem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.inventory.LoomMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LoomMenu.class)
public abstract class LoomMenuMixin {
    @Inject(method = "setupResultSlot", at = @At("TAIL"))
    private void daffodil$storeCustomPatternColor(CallbackInfo callbackInfo) {
        LoomMenu menu = (LoomMenu) (Object) this;
        ItemStack bannerStack = menu.getBannerSlot().getItem();
        ItemStack resultStack = menu.getResultSlot().getItem();
        if (bannerStack.isEmpty() || resultStack.isEmpty()) {
            return;
        }

        ItemStack dyeStack = menu.getDyeSlot().getItem();
        CustomDyeColors customColor = dyeStack.getItem() instanceof CustomDyeItem customDye
                ? customDye.getCustomColor()
                : null;
        BannerPatternLayers patterns = resultStack.getOrDefault(
                DataComponents.BANNER_PATTERNS, BannerPatternLayers.EMPTY);
        CustomBannerPatternColors.updateLoomResult(bannerStack, resultStack, patterns, customColor);
    }
}