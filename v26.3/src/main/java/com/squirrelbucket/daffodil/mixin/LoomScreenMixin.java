package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.core.CustomBannerPatternColors;
import com.squirrelbucket.daffodil.core.CustomDyeItem;
import net.minecraft.client.gui.screens.inventory.LoomScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(LoomScreen.class)
public abstract class LoomScreenMixin {
    @ModifyArg(
            method = "extractBackground",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;setTooltipForNextFrame(Lnet/minecraft/network/chat/Component;II)V"),
            index = 0
    )
    private Component daffodil$useCustomDyeName(Component tooltip) {
        LoomScreen screen = (LoomScreen) (Object) this;
        ItemStack dyeStack = screen.getMenu().getDyeSlot().getItem();
        if (dyeStack.getItem() instanceof CustomDyeItem customDye) {
            return CustomBannerPatternColors.describeLoomPattern(tooltip,
                    customDye.getCustomColor().getVanillaCarrier(), customDye.getCustomColor());
        }
        return tooltip;
    }
}