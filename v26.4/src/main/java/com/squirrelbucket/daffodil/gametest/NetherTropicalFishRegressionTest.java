package com.squirrelbucket.daffodil.gametest;

import com.squirrelbucket.daffodil.core.CustomMultiSpawnEggItem;
import com.squirrelbucket.daffodil.core.ModEntities;
import com.squirrelbucket.daffodil.core.ModItems;
import com.squirrelbucket.daffodil.entity.NetherTropicalFishBucketItem;
import com.squirrelbucket.daffodil.entity.NetherTropicalFishEntity;
import com.squirrelbucket.daffodil.entity.NetherTropicalFishNavigation;
import com.squirrelbucket.daffodil.entity.NetherTropicalFishEntity.Species;
import com.squirrelbucket.daffodil.entity.NetherTropicalFishEntity.Variant;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.gametest.framework.BuiltinTestFunctions;
import net.minecraft.gametest.framework.FunctionGameTestInstance;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Bucketable;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.level.storage.loot.providers.number.ints.ResolvableInt;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;

import java.util.EnumSet;
import java.util.List;
import java.util.Optional;

public final class NetherTropicalFishRegressionTest {
    private NetherTropicalFishRegressionTest() {}

    public static void register(RegisterGameTestsEvent event) {
        Holder<TestEnvironmentDefinition<?>> environment = event.registerEnvironment(
                Identifier.fromNamespaceAndPath("daffodil", "nether_tropical_fish_regression"));
        TestData<Holder<TestEnvironmentDefinition<?>>> testData = new TestData<>(
                environment, Identifier.withDefaultNamespace("empty"), 40, 0, true);
        event.registerTest(Identifier.fromNamespaceAndPath("daffodil", "nether_tropical_fish_variants"),
                data -> new FunctionGameTestInstance(BuiltinTestFunctions.ALWAYS_PASS, data) {
                    @Override
                    public void run(GameTestHelper helper) {
                        assertVariant(helper, Variant.CINDERFISH, Species.CINDERFISH, 1);
                        assertVariant(helper, Variant.ASHY_CINDERFISH, Species.CINDERFISH, 3);
                        assertVariant(helper, Variant.RED_FLAMEFIN, Species.FLAMEFIN, 5);
                        assertVariant(helper, Variant.ORANGE_FLAMEFIN, Species.FLAMEFIN, 7);
                        assertVariant(helper, Variant.YELLOW_FLAMEFIN, Species.FLAMEFIN, 9);

                        assertBucketRoundTrip(helper, Variant.CINDERFISH, 2);
                        assertBucketRoundTrip(helper, Variant.ASHY_CINDERFISH, 4);
                        assertBucketRoundTrip(helper, Variant.RED_FLAMEFIN, 6);
                        assertBucketRoundTrip(helper, Variant.ORANGE_FLAMEFIN, 8);
                        assertBucketRoundTrip(helper, Variant.YELLOW_FLAMEFIN, 10);

                        ItemStack untaggedBucket = new ItemStack(ModItems.NETHER_TROPICAL_FISH_BUCKET.get());
                        var cookingFuel = untaggedBucket.get(DataComponents.COOKING_FUEL);
                        helper.assertTrue(cookingFuel != null
                                        && cookingFuel.burnTime().equals(new ResolvableInt.Constant(20_000)),
                                "Bucket of Nether Tropical Fish should burn for 20,000 ticks");
                        EnumSet<Variant> untaggedVariants = EnumSet.noneOf(Variant.class);
                        RandomSource random = RandomSource.create(1234L);
                        for (int i = 0; i < 100; i++) {
                            untaggedVariants.add(NetherTropicalFishBucketItem.getVariant(untaggedBucket, random));
                        }
                        helper.assertTrue(untaggedVariants.size() == Variant.values().length,
                                "an untagged Nether Tropical Fish Bucket should allow every fish variant");

                        CustomMultiSpawnEggItem spawnEgg = (CustomMultiSpawnEggItem) ModItems.NETHER_TROPICAL_FISH_SPAWN_EGG.get();
                        List<? extends EntityType<? extends Mob>> spawnTypes = spawnEgg.getEntityTypes();
                        helper.assertTrue(spawnTypes.size() == 1
                                        && spawnTypes.contains(ModEntities.NETHER_TROPICAL_FISH.get()),
                                "The group spawn egg should spawn the single Nether Tropical Fish entity type");
                        helper.assertTrue(Variant.values().length == 5,
                                "The shared Nether Tropical Fish entity should support all five registered variants");
                        helper.succeed();
                    }
                }, testData);
        event.registerTest(Identifier.fromNamespaceAndPath("daffodil", "nether_tropical_fish_lava_swimming"),
                data -> new FunctionGameTestInstance(BuiltinTestFunctions.ALWAYS_PASS, data) {
                    @Override
                    public void run(GameTestHelper helper) {
                        fillFluidPool(helper, Blocks.LAVA, 6, 4, 6);
                        BlockPos fluidPos = helper.absolutePos(new BlockPos(2, 1, 2));
                        helper.assertTrue(helper.getLevel().getFluidState(fluidPos).is(FluidTags.LAVA),
                                "The lava test fixture should contain lava at the fish spawn position");
                        NetherTropicalFishEntity fish = helper.spawn(ModEntities.NETHER_TROPICAL_FISH.get(), 2, 1, 2);
                        fish.setNoAi(true);
                        helper.runAfterDelay(2, () -> {
                            helper.assertTrue(helper.getLevel().getFluidState(fish.blockPosition()).is(FluidTags.LAVA),
                                    "The fish test position should remain inside the lava pool");
                            helper.assertTrue(fish.isInLava(), "Nether Tropical Fish should detect lava immersion");
                            helper.assertTrue(!fish.isEyeInFluid(FluidTags.WATER),
                                    "Lava immersion should not be mistaken for water at the fish's eyes");
                            helper.assertTrue(fish.getNavigation() instanceof NetherTropicalFishNavigation,
                                    "Nether Tropical Fish should use lava-aware navigation");

                            BlockPos openDestination = helper.absolutePos(new BlockPos(2, 1, 4));
                            for (Variant variant : Variant.values()) {
                                fish.setVariant(variant);
                                Path path = fish.getNavigation().createPath(openDestination, 0);
                                helper.assertTrue(path != null && path.canReach(),
                                        "Nether Tropical Fish should find paths through lava for " + variant);
                            }

                            fish.setDeltaMovement(Vec3.ZERO);
                            fish.setOnGround(true);
                            fish.verticalCollision = true;
                            fish.aiStep();
                            helper.assertTrue(fish.getDeltaMovement().y < 0.1,
                                    "Nether Tropical Fish should not flop when grounded in lava");
                            fish.setOnGround(false);
                            fish.verticalCollision = false;

                            fish.setDeltaMovement(Vec3.ZERO);
                            fish.setYRot(0.0F);
                            fish.travel(new Vec3(0.0, 0.0, 1.0));
                            helper.assertTrue(fish.getDeltaMovement().lengthSqr() > 0.0,
                                    "Nether Tropical Fish should move using its swimming controller in lava");

                            fish.setAirSupply(100);
                            float health = fish.getHealth();
                            helper.assertTrue(fish.fireImmune(), "Nether Tropical Fish should be fire immune in lava");
                            fish.baseTick();
                            helper.assertTrue(fish.getAirSupply() == fish.getMaxAirSupply(),
                                    "Nether Tropical Fish should recover air while in lava");
                            helper.assertTrue(fish.getHealth() == health,
                                    "Nether Tropical Fish should not take damage while fire immune in lava");

                            for (int y = 1; y <= 4; y++) {
                                for (int z = 1; z < 6; z++) {
                                    helper.setBlock(new BlockPos(3, y, z), Blocks.BASALT);
                                }
                            }
                            fish.setNoAi(false);
                            BlockPos start = helper.absolutePos(new BlockPos(2, 2, 2));
                            fish.setPos(start.getX() + 0.5, start.getY(), start.getZ() + 0.5);
                            fish.setDeltaMovement(Vec3.ZERO);
                            fish.getNavigation().stop();
                            Vec3 startPosition = fish.position();
                            helper.runAfterDelay(15, () -> {
                                helper.assertTrue(fish.position().distanceToSqr(startPosition) > 0.001,
                                        "Nether Tropical Fish should autonomously swim in lava beside solid terrain; pos="
                                                + fish.position() + ", navigationDone=" + fish.getNavigation().isDone()
                                                + ", inLava=" + fish.isInLava());
                                fish.getNavigation().stop();
                                fish.setPos(start.getX() + 0.5, start.getY(), start.getZ() + 0.5);
                                fish.setDeltaMovement(Vec3.ZERO);
                                BlockPos destination = helper.absolutePos(new BlockPos(5, 2, 2));
                                Path obstaclePath = fish.getNavigation().createPath(destination, 0);
                                helper.assertTrue(obstaclePath != null && obstaclePath.canReach(),
                                        "Nether Tropical Fish should find a route through lava around solid terrain");
                                helper.assertTrue(fish.getNavigation().moveTo(obstaclePath, 1.0),
                                        "Nether Tropical Fish should start navigating around solid terrain");
                                Vec3 obstacleStart = fish.position();
                                helper.runAfterDelay(8, () -> {
                                    helper.assertTrue(fish.position().distanceToSqr(obstacleStart) > 0.001,
                                            "Nether Tropical Fish should continue moving in lava beside solid terrain");
                                    helper.succeed();
                                });
                            });
                        });
                    }
                }, testData);
        event.registerTest(Identifier.fromNamespaceAndPath("daffodil", "nether_tropical_fish_drowns_in_water"),
                data -> new FunctionGameTestInstance(BuiltinTestFunctions.ALWAYS_PASS, data) {
                    @Override
                    public void run(GameTestHelper helper) {
                        fillFluidPool(helper, Blocks.WATER, 4, 3, 4);
                        BlockPos fluidPos = helper.absolutePos(new BlockPos(2, 1, 2));
                        helper.assertTrue(helper.getLevel().getFluidState(fluidPos).is(FluidTags.WATER),
                                "The water test fixture should contain water at the fish spawn position");
                        NetherTropicalFishEntity fish = helper.spawn(ModEntities.NETHER_TROPICAL_FISH.get(), 2, 1, 2);
                        fish.setNoAi(true);
                        helper.runAfterDelay(2, () -> {
                            helper.assertTrue(fish.isInWater(), "Nether Tropical Fish should detect water immersion at "
                                    + fish.blockPosition() + " with fluid "
                                    + helper.getLevel().getFluidState(fish.blockPosition()));
                            helper.assertTrue(!fish.isInLava(), "Water should not be treated as lava");

                            fish.setAirSupply(-19);
                            float health = fish.getHealth();
                            fish.baseTick();
                            helper.assertTrue(fish.getHealth() < health,
                                    "Nether Tropical Fish should take drowning damage in water");
                            helper.succeed();
                        });
                    }
                }, testData);
    }

    private static void fillFluidPool(GameTestHelper helper, Block fluid, int width, int height, int depth) {
        for (int x = 0; x <= width + 1; x++) {
            for (int y = 0; y <= height + 1; y++) {
                for (int z = 0; z <= depth + 1; z++) {
                    boolean wall = x == 0 || x == width + 1 || y == 0 || y == height + 1 || z == 0 || z == depth + 1;
                    helper.setBlock(new BlockPos(x, y, z), wall ? Blocks.BASALT : fluid);
                }
            }
        }
    }

    private static void assertVariant(
            GameTestHelper helper,
            Variant expectedVariant,
            Species expectedSpecies,
            int x) {
        NetherTropicalFishEntity fish = helper.spawn(ModEntities.NETHER_TROPICAL_FISH.get(), x, 1, 1);
        fish.setVariant(expectedVariant);
        helper.assertTrue(fish.getVariant() == expectedVariant,
                expectedVariant.id() + " should be stored as the shared entity's variant");
        helper.assertTrue(Math.abs(fish.getBbWidth() - expectedVariant.width()) < 0.001F
                        && Math.abs(fish.getBbHeight() - expectedVariant.height()) < 0.001F,
                expectedVariant.id() + " should use its variant-specific dimensions");
        helper.assertTrue(fish.getSpecies() == expectedSpecies,
                expectedVariant.id() + " should use the expected species model group");
    }

    private static void assertBucketRoundTrip(
            GameTestHelper helper,
            Variant expectedVariant,
            int x) {
        NetherTropicalFishEntity fish = helper.spawn(ModEntities.NETHER_TROPICAL_FISH.get(), x, 1, 1);
        fish.setVariant(expectedVariant);
        helper.assertTrue(fish.canBePickedUpWithBucket(new ItemStack(Items.LAVA_BUCKET)),
                "Nether Tropical Fish should be capturable with a lava bucket");
        helper.assertTrue(!fish.canBePickedUpWithBucket(new ItemStack(Items.BUCKET)),
                "Nether Tropical Fish should not be capturable with an empty bucket");
        helper.assertTrue(!fish.canBePickedUpWithBucket(new ItemStack(Items.WATER_BUCKET)),
                "Nether Tropical Fish should not be capturable with a water bucket");

        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.LAVA_BUCKET));
        Optional<InteractionResult> pickupResult = Bucketable.bucketMobPickup(
                player, InteractionHand.MAIN_HAND, fish);
        helper.assertTrue(pickupResult.isPresent() && pickupResult.get().consumesAction(),
                "using a lava bucket on Nether Tropical Fish should capture it");
        ItemStack bucket = player.getItemInHand(InteractionHand.MAIN_HAND);
        helper.assertTrue(bucket.is(ModItems.NETHER_TROPICAL_FISH_BUCKET.get()),
                "capturing a Nether Tropical Fish should return the shared fish bucket");
        CustomData bucketData = bucket.getOrDefault(DataComponents.BUCKET_ENTITY_DATA, CustomData.EMPTY);
        helper.assertTrue(NetherTropicalFishBucketItem.getVariant(bucket) == expectedVariant,
                "the bucket should preserve the captured " + expectedVariant.id() + " variant");

        BlockPos floorPos = new BlockPos(x, 1, 5);
        helper.setBlock(floorPos, Blocks.BASALT);
        BlockPos absoluteFloorPos = helper.absolutePos(floorPos);
        BlockPos releasePos = absoluteFloorPos.above();
        player.setPos(absoluteFloorPos.getX() + 0.5, absoluteFloorPos.getY() + 3.0,
                absoluteFloorPos.getZ() + 0.5);
        player.setYRot(0.0F);
        player.setXRot(90.0F);
        InteractionResult releaseResult = ((NetherTropicalFishBucketItem) bucket.getItem())
                .use(helper.getLevel(), player, InteractionHand.MAIN_HAND);
        helper.assertTrue(releaseResult.consumesAction(),
                "using the fish bucket should release the captured fish");
        boolean releasedMatchingVariant = helper.getLevel()
                .getEntitiesOfClass(NetherTropicalFishEntity.class, new AABB(player.getX() - 6, player.getY() - 6,
                        player.getZ() - 6, player.getX() + 6, player.getY() + 2, player.getZ() + 6))
                .stream()
                .anyMatch(releasedFish -> releasedFish.getVariant() == expectedVariant);
        helper.assertTrue(releasedMatchingVariant,
                "releasing the bucket should spawn the captured " + expectedVariant.id() + " near " + releasePos);
        helper.assertTrue(releaseResult instanceof InteractionResult.Success success
                        && success.heldItemTransformedTo() != null
                        && success.heldItemTransformedTo().is(Items.LAVA_BUCKET),
                "releasing a Nether Tropical Fish should leave the player with a lava bucket");
        helper.assertTrue(bucketData.copyTag().getStringOr(NetherTropicalFishBucketItem.VARIANT_TAG, "")
                        .equals(expectedVariant.id()),
                "the bucket entity data should store the captured variant ID");
    }
}