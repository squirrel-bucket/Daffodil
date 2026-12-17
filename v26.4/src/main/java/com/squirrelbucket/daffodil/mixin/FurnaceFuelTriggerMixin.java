package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.core.ModCriteriaTriggers;
import com.squirrelbucket.daffodil.core.FurnaceFuelTracking;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.AbstractFurnaceMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractContainerMenu.class)
public abstract class FurnaceFuelTriggerMixin {
    @Unique
    private ItemStack daffodil$fuelBeforeClick = ItemStack.EMPTY;

    @Inject(method = "clicked", at = @At("HEAD"))
    private void daffodil$captureFuelBeforeClick(
            int slotId, int button, ContainerInput input, Player player, CallbackInfo callbackInfo) {
        if ((Object) this instanceof AbstractFurnaceMenu menu) {
            this.daffodil$fuelBeforeClick = menu.getSlot(1).getItem().copy();
        } else {
            this.daffodil$fuelBeforeClick = ItemStack.EMPTY;
        }
    }

    @Inject(method = "clicked", at = @At("RETURN"))
    private void daffodil$triggerForInsertedFuel(
            int slotId, int button, ContainerInput input, Player player, CallbackInfo callbackInfo) {
        ItemStack previousFuel = this.daffodil$fuelBeforeClick;
        this.daffodil$fuelBeforeClick = ItemStack.EMPTY;

        if (!(player instanceof ServerPlayer serverPlayer)
                || !((Object) this instanceof AbstractFurnaceMenu menu)) {
            return;
        }

        var fuelSlot = menu.getSlot(1);
        ItemStack fuel = fuelSlot.getItem();
        if (!(fuelSlot.container instanceof AbstractFurnaceBlockEntity furnace)
                || !(furnace instanceof FurnaceFuelTracking tracking)) {
            return;
        }

        if (fuel.isEmpty()) {
            tracking.daffodil$clearFuelUser();
            return;
        }
        if (!fuelSlot.mayPlace(fuel)) {
            return;
        }

        boolean fuelWasAdded = previousFuel.isEmpty()
                || !ItemStack.isSameItemSameComponents(previousFuel, fuel)
                || fuel.getCount() > previousFuel.getCount();
        if (fuelWasAdded) {
            tracking.daffodil$trackFuelUser(serverPlayer, fuel);
        }
    }
}