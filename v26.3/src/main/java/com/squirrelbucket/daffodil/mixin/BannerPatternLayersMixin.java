package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.core.CustomBannerPatternColors;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.Consumer;

@Mixin(BannerPatternLayers.class)
public abstract class BannerPatternLayersMixin {
    @Inject(method = "addToTooltip", at = @At("HEAD"), cancellable = true)
    private void daffodil$useCustomColorNames(Item.TooltipContext context, Consumer<Component> consumer,
                                              TooltipFlag flag, DataComponentGetter components,
                                              CallbackInfo callbackInfo) {
        BannerPatternLayers patterns = (BannerPatternLayers) (Object) this;
        boolean hasCustomColor = false;
        for (int i = 0; i < Math.min(patterns.layers().size(), 6); i++) {
            if (CustomBannerPatternColors.getCustomDyeColor(
                    CustomBannerPatternColors.getColor(components, i)) != null) {
                hasCustomColor = true;
                break;
            }
        }
        if (!hasCustomColor) {
            return;
        }

        for (int i = 0; i < Math.min(patterns.layers().size(), 6); i++) {
            BannerPatternLayers.Layer layer = patterns.layers().get(i);
            MutableComponent description = CustomBannerPatternColors.describeLayer(
                    layer, CustomBannerPatternColors.getColor(components, i));
            consumer.accept(description.withStyle(ChatFormatting.GRAY));
        }
        callbackInfo.cancel();
    }
}