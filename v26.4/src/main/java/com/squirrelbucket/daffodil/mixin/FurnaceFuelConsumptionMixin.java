package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.core.FurnaceFuelTracking;
import com.squirrelbucket.daffodil.core.ModCriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractFurnaceBlockEntity.class)
public abstract class FurnaceFuelConsumptionMixin implements FurnaceFuelTracking {
    @Unique
    private ServerPlayer daffodil$fuelUser;

    @Unique
    private ItemStack daffodil$trackedFuel = ItemStack.EMPTY;

    @Override
    public void daffodil$trackFuelUser(ServerPlayer player, ItemStack fuel) {
        this.daffodil$fuelUser = player;
        this.daffodil$trackedFuel = fuel.copy();
    }

    @Override
    public boolean daffodil$matchesTrackedFuel(ItemStack fuel) {
        return !this.daffodil$trackedFuel.isEmpty()
                && ItemStack.isSameItemSameComponents(this.daffodil$trackedFuel, fuel);
    }

    @Override
    public ServerPlayer daffodil$getFuelUser() {
        return this.daffodil$fuelUser;
    }

    @Override
    public void daffodil$clearFuelUser() {
        this.daffodil$fuelUser = null;
        this.daffodil$trackedFuel = ItemStack.EMPTY;
    }

    @Inject(
            method = "serverTick",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/block/entity/AbstractFurnaceBlockEntity;consumeFuel(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/NonNullList;Lnet/minecraft/world/item/ItemStack;)V",
                    shift = At.Shift.BEFORE))
    private static void daffodil$awardWhenCookingConsumesFuel(
            ServerLevel level, BlockPos pos, BlockState state, AbstractFurnaceBlockEntity furnace, CallbackInfo callbackInfo) {
        FurnaceFuelTracking tracking = (FurnaceFuelTracking) furnace;
        ItemStack fuel = furnace.getItem(1).copy();
        ServerPlayer player = tracking.daffodil$getFuelUser();
        if (player != null && tracking.daffodil$matchesTrackedFuel(fuel)) {
            ModCriteriaTriggers.FURNACE_FUEL.get().trigger(player, fuel);
        }
        tracking.daffodil$clearFuelUser();
    }
}