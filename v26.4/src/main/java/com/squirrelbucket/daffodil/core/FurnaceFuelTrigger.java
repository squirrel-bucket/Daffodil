package com.squirrelbucket.daffodil.core;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.triggers.SimpleCriterionTrigger;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import java.util.Optional;

public class FurnaceFuelTrigger extends SimpleCriterionTrigger<FurnaceFuelTrigger.TriggerInstance> {

    @Override
    public Codec<TriggerInstance> codec() {
        return TriggerInstance.CODEC;
    }

    public void trigger(ServerPlayer player, ItemStack fuelStack) {
        this.trigger(player, instance -> instance.matches(fuelStack));
    }

    public record TriggerInstance(
            Optional<Holder<LootItemCondition>> player,
            Optional<ItemPredicate> fuel
    ) implements SimpleCriterionTrigger.SimpleInstance {

        public static final Codec<TriggerInstance> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                LootItemCondition.CODEC.optionalFieldOf("player").forGetter(TriggerInstance::player),
                ItemPredicate.CODEC.optionalFieldOf("fuel").forGetter(TriggerInstance::fuel)
        ).apply(instance, TriggerInstance::new));

        public boolean matches(ItemStack fuelStack) {
            return this.fuel.isEmpty() || this.fuel.get().test(fuelStack);
        }
    }
}