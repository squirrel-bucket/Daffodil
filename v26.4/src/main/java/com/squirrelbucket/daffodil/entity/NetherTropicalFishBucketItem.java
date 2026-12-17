package com.squirrelbucket.daffodil.entity;

import com.squirrelbucket.daffodil.core.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MobBucketItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.Fluids;

public final class NetherTropicalFishBucketItem extends MobBucketItem {
    public static final String VARIANT_TAG = NetherTropicalFishEntity.VARIANT_TAG;

    public NetherTropicalFishBucketItem(Item.Properties properties) {
        super(ModEntities.NETHER_TROPICAL_FISH.get(), Fluids.LAVA, SoundEvents.BUCKET_EMPTY_FISH, properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        boolean usingFishBucket = player.getItemInHand(hand).is(this);
        InteractionResult result = super.use(level, player, hand);
        if (result instanceof InteractionResult.Success success
                && usingFishBucket
                && !player.hasInfiniteMaterials()
        ) {
            return success.heldItemTransformedTo(new ItemStack(Items.LAVA_BUCKET));
        }
        return result;
    }

    @Override
    public void checkExtraContent(LivingEntity user, Level level, ItemStack bucket, BlockPos pos) {
        if (!(level instanceof ServerLevel serverLevel)) {
            return;
        }

        NetherTropicalFishEntity.Variant variant = getVariant(bucket, serverLevel.getRandom());
        NetherTropicalFishEntity fish = ModEntities.NETHER_TROPICAL_FISH.get().create(
                serverLevel,
                EntityType.createDefaultStackConfig(serverLevel, bucket, user),
                pos,
                EntitySpawnReason.BUCKET,
                true,
                false
        );
        if (fish == null) {
            return;
        }

        CustomData entityData = bucket.getOrDefault(DataComponents.BUCKET_ENTITY_DATA, CustomData.EMPTY);
        fish.loadFromBucketTag(entityData.copyTag());
        fish.setVariant(variant);
        fish.setFromBucket(true);
        serverLevel.addFreshEntityWithPassengers(fish);
        fish.playAmbientSound();
        serverLevel.gameEvent(user, GameEvent.ENTITY_PLACE, pos);
    }

    public static NetherTropicalFishEntity.Variant getVariant(ItemStack bucket) {
        return getVariant(bucket, RandomSource.create());
    }

    public static NetherTropicalFishEntity.Variant getVariant(ItemStack bucket, RandomSource random) {
        CompoundTag tag = bucket.getOrDefault(DataComponents.BUCKET_ENTITY_DATA, CustomData.EMPTY).copyTag();
        String variantId = tag.getStringOr(VARIANT_TAG, "");
        return variantId.isEmpty()
                ? NetherTropicalFishEntity.Variant.values()[random.nextInt(NetherTropicalFishEntity.Variant.values().length)]
                : NetherTropicalFishEntity.Variant.byId(variantId);
    }

}