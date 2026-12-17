package com.squirrelbucket.daffodil.core;

import com.squirrelbucket.daffodil.entity.CustomCushionEntity;
import com.squirrelbucket.daffodil.entity.NetherTropicalFishEntity;
import com.squirrelbucket.daffodil.entity.PlumBoat;
import com.squirrelbucket.daffodil.entity.PlumChestBoat;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(Registries.ENTITY_TYPE, ModBlocks.MODID);

    public static final DeferredHolder<EntityType<?>, EntityType<PlumBoat>> PLUM_BOAT = ENTITY_TYPES.register("plum_boat",
            () -> EntityType.Builder.of(PlumBoat::new, MobCategory.MISC)
                    .sized(1.375F, 0.5625F).clientTrackingRange(10).updateInterval(3)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(ModBlocks.MODID, "plum_boat"))));

    public static final DeferredHolder<EntityType<?>, EntityType<PlumChestBoat>> PLUM_CHEST_BOAT = ENTITY_TYPES.register("plum_chest_boat",
            () -> EntityType.Builder.of(PlumChestBoat::new, MobCategory.MISC)
                    .sized(1.375F, 0.5625F).clientTrackingRange(10).updateInterval(3)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(ModBlocks.MODID, "plum_chest_boat"))));

    public static final DeferredHolder<EntityType<?>, EntityType<CustomCushionEntity>> CUSTOM_CUSHION = ENTITY_TYPES.register("custom_cushion",
            () -> EntityType.Builder.of(CustomCushionEntity::new, MobCategory.MISC)
                    .sized(1.0F, 0.25F).clientTrackingRange(10).updateInterval(3)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(ModBlocks.MODID, "custom_cushion"))));

    public static final DeferredHolder<EntityType<?>, EntityType<NetherTropicalFishEntity>>
            NETHER_TROPICAL_FISH = ENTITY_TYPES.register("nether_tropical_fish", () ->
            EntityType.Builder.<NetherTropicalFishEntity>of(NetherTropicalFishEntity::new, MobCategory.WATER_AMBIENT)
                    .sized(0.5F, 0.5F)
                    .clientTrackingRange(4)
                    .fireImmune()
                    .build(ResourceKey.create(Registries.ENTITY_TYPE,
                            Identifier.fromNamespaceAndPath(ModBlocks.MODID, "nether_tropical_fish"))));

    private ModEntities() {}
}