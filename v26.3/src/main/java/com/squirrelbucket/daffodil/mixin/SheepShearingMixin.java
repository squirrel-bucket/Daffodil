package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.core.CustomSheepWool;
import com.squirrelbucket.daffodil.core.CustomWoolColorAccess;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.animal.sheep.Sheep;
import net.minecraft.world.level.storage.loot.LootTable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(Sheep.class)
public abstract class SheepShearingMixin {
    @ModifyArg(
            method = "shear",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/animal/sheep/Sheep;dropFromShearingLootTable(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/world/item/ItemInstance;Ljava/util/function/BiConsumer;)V"
            ),
            index = 1
    )
    private ResourceKey<LootTable> daffodil$useCustomShearingLootTable(ResourceKey<LootTable> vanillaLootTable) {
        int customColor = ((CustomWoolColorAccess) this).daffodil$getCustomWoolColor();
        return CustomSheepWool.getShearingLootTable(customColor, vanillaLootTable);
    }
}