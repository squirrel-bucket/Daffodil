package com.squirrelbucket.daffodil.core;

import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.component.TypedEntityData;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

import java.util.List;
import java.util.function.Supplier;

public final class CustomMultiSpawnEggItem extends SpawnEggItem {
    private final List<Supplier<? extends EntityType<? extends Mob>>> entityTypes;

    public CustomMultiSpawnEggItem(
            List<Supplier<? extends EntityType<? extends Mob>>> entityTypes,
            Item.Properties properties) {
        super(properties);
        if (entityTypes.isEmpty()) {
            throw new IllegalArgumentException("A group spawn egg must have at least one entity type");
        }
        this.entityTypes = List.copyOf(entityTypes);
    }

    public List<? extends EntityType<? extends Mob>> getEntityTypes() {
        return this.entityTypes.stream().map(Supplier::get).toList();
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        return this.withRandomEntity(context.getItemInHand(), () -> super.useOn(context));
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        return this.withRandomEntity(player.getItemInHand(hand), () -> super.use(level, player, hand));
    }

    private <T> T withRandomEntity(ItemStack stack, Supplier<T> action) {
        TypedEntityData<EntityType<?>> originalEntityData = stack.get(DataComponents.ENTITY_DATA);
        EntityType<? extends Mob> entityType = this.entityTypes
                .get(RandomSource.create().nextInt(this.entityTypes.size()))
                .get();
        stack.set(DataComponents.ENTITY_DATA, TypedEntityData.of(entityType, new CompoundTag()));
        try {
            return action.get();
        } finally {
            if (!stack.isEmpty()) {
                if (originalEntityData == null) {
                    stack.remove(DataComponents.ENTITY_DATA);
                } else {
                    stack.set(DataComponents.ENTITY_DATA, originalEntityData);
                }
            }
        }
    }
}

