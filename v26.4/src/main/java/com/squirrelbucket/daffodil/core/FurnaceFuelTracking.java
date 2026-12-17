package com.squirrelbucket.daffodil.core;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;

public interface FurnaceFuelTracking {
    void daffodil$trackFuelUser(ServerPlayer player, ItemStack fuel);

    boolean daffodil$matchesTrackedFuel(ItemStack fuel);

    ServerPlayer daffodil$getFuelUser();

    void daffodil$clearFuelUser();
}