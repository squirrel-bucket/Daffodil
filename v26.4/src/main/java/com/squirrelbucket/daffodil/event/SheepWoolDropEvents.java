package com.squirrelbucket.daffodil.event;

import com.squirrelbucket.daffodil.core.CustomSheepWool;
import com.squirrelbucket.daffodil.core.CustomWoolColorAccess;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.animal.sheep.Sheep;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDropsEvent;

@EventBusSubscriber(modid = "daffodil")
public final class SheepWoolDropEvents {
    private SheepWoolDropEvents() {}

    @SubscribeEvent
    public static void onSheepDrops(LivingDropsEvent event) {
        if (!(event.getEntity() instanceof Sheep sheep)) {
            return;
        }

        Item customWool = CustomSheepWool.getWoolItem(
                ((CustomWoolColorAccess) sheep).daffodil$getCustomWoolColor());
        if (customWool == null) {
            return;
        }

        for (ItemEntity drop : event.getDrops()) {
            ItemStack stack = drop.getItem();
            if (stack.is(ItemTags.WOOL)) {
                drop.setItem(new ItemStack(customWool, stack.getCount()));
            }
        }
    }
}