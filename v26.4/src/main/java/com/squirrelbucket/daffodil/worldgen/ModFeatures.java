package com.squirrelbucket.daffodil.worldgen;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModFeatures {
    public static final DeferredRegister<MapCodec<? extends Feature>> FEATURE_TYPES =
            DeferredRegister.create(BuiltInRegistries.FEATURE_TYPE, "daffodil");

    public static final ResourceKey<Feature> LAVA_CORAL_REEF = ResourceKey.create(
            Registries.FEATURE,
            Identifier.fromNamespaceAndPath("daffodil", "lava_coral_reef")
    );

    public static final ResourceKey<PlacedFeature> LAVA_CORAL_REEF_PLACED = ResourceKey.create(
            Registries.PLACED_FEATURE,
            Identifier.fromNamespaceAndPath("daffodil", "lava_coral_reef")
    );

    public static final java.util.function.Supplier<MapCodec<LavaCoralReefFeature>> LAVA_CORAL_REEF_TYPE =
            FEATURE_TYPES.register("lava_coral_reef", () -> LavaCoralReefFeature.CODEC);

    public static final ResourceKey<Feature> PLUM_TREE = ResourceKey.create(
            Registries.FEATURE,
            Identifier.fromNamespaceAndPath("daffodil", "plum_tree")
    );

    public static void register(IEventBus eventBus) {
        FEATURE_TYPES.register(eventBus);
    }

    private ModFeatures() {
    }
}
