package com.squirrelbucket.daffodil.entity;

import com.squirrelbucket.daffodil.core.ModEntities;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;

public class ModEntitySpawnPlacement {

    public static void registerSpawnPlacements(
            RegisterSpawnPlacementsEvent event) {

        registerLavaFish(event, ModEntities.NETHER_TROPICAL_FISH.get());
    }

    private static void registerLavaFish(
            RegisterSpawnPlacementsEvent event,
            EntityType<NetherTropicalFishEntity> entity) {

        event.register(
                entity,
                SpawnPlacementTypes.IN_LAVA,
                Heightmap.Types.MOTION_BLOCKING,
                (type, level, reason, pos, random) ->
                        level.getFluidState(pos).is(FluidTags.LAVA),
                RegisterSpawnPlacementsEvent.Operation.REPLACE
        );
    }

    private ModEntitySpawnPlacement() {}
}
