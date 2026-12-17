package com.squirrelbucket.daffodil.entity;

import com.squirrelbucket.daffodil.core.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Bucketable;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.fish.AbstractFish;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

public class NetherTropicalFishEntity extends AbstractFish {
    public static final String VARIANT_TAG = "NetherTropicalFishVariant";
    private static final EntityDataAccessor<Integer> VARIANT = SynchedEntityData.defineId(
            NetherTropicalFishEntity.class, EntityDataSerializers.INT);
    public enum Species {
        CINDERFISH("cinderfish"),
        FLAMEFIN("flamefin");

        private final String id;

        Species(String id) {
            this.id = id;
        }

        public String id() {
            return this.id;
        }
    }

    public enum Variant {
        CINDERFISH(Species.CINDERFISH, "cinderfish", "cinderfish.png", 0.5F, 0.3F),
        ASHY_CINDERFISH(Species.CINDERFISH, "ashy_cinderfish", "ashy_cinderfish.png", 0.5F, 0.3F),
        RED_FLAMEFIN(Species.FLAMEFIN, "red_flamefin", "red_flamefin.png", 0.45F, 0.5F),
        ORANGE_FLAMEFIN(Species.FLAMEFIN, "orange_flamefin", "orange_flamefin.png", 0.45F, 0.5F),
        YELLOW_FLAMEFIN(Species.FLAMEFIN, "yellow_flamefin", "yellow_flamefin.png", 0.45F, 0.5F);

        private final Species species;
        private final String id;
        private final String texture;
        private final float width;
        private final float height;

        Variant(Species species, String id, String texture, float width, float height) {
            this.species = species;
            this.id = id;
            this.texture = texture;
            this.width = width;
            this.height = height;
        }

        public Species species() {
            return this.species;
        }

        public String id() {
            return this.id;
        }

        public String texture() {
            return "textures/entity/nether_tropical_fish/" + this.texture;
        }

        public float width() {
            return this.width;
        }

        public float height() {
            return this.height;
        }

        public static Variant byId(String id) {
            for (Variant variant : values()) {
                if (variant.id.equals(id)) {
                    return variant;
                }
            }
            return CINDERFISH;
        }

        private static Variant byIndex(int index) {
            Variant[] variants = values();
            return index >= 0 && index < variants.length ? variants[index] : CINDERFISH;
        }
    }

    public NetherTropicalFishEntity(EntityType<? extends NetherTropicalFishEntity> type, Level level) {
        super(type, level);
        this.setVariant(Variant.values()[this.random.nextInt(Variant.values().length)]);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(3, new LavaSwimGoal(this));
    }

    private static final class LavaSwimGoal extends Goal {
        private static final int TARGET_ATTEMPTS = 24;
        private final NetherTropicalFishEntity fish;
        private Path path;
        private int retryDelay;

        private LavaSwimGoal(NetherTropicalFishEntity fish) {
            this.fish = fish;
            this.setFlags(EnumSet.of(Goal.Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            if (!this.fish.isInLava() || !this.fish.getNavigation().isDone()) {
                return false;
            }
            if (this.retryDelay > 0) {
                this.retryDelay--;
                return false;
            }

            this.retryDelay = 5;
            for (int attempt = 0; attempt < TARGET_ATTEMPTS; attempt++) {
                int offsetX = this.fish.getRandom().nextInt(13) - 6;
                int offsetY = this.fish.getRandom().nextInt(7) - 3;
                int offsetZ = this.fish.getRandom().nextInt(13) - 6;
                if (offsetX * offsetX + offsetY * offsetY + offsetZ * offsetZ < 4) {
                    continue;
                }

                BlockPos target = BlockPos.containing(
                        this.fish.getX() + offsetX,
                        this.fish.getY() + offsetY,
                        this.fish.getZ() + offsetZ);
                if (!this.fish.level().getFluidState(target).is(FluidTags.LAVA)) {
                    continue;
                }

                Path candidate = this.fish.getNavigation().createPath(target, 0);
                if (candidate != null && candidate.canReach()) {
                    this.path = candidate;
                    return true;
                }
            }

            return false;
        }

        @Override
        public boolean canContinueToUse() {
            return this.path != null && this.fish.isInLava() && !this.fish.getNavigation().isDone();
        }

        @Override
        public void start() {
            this.fish.getNavigation().moveTo(this.path, 1.0);
        }

        @Override
        public void stop() {
            this.path = null;
            this.retryDelay = Math.max(this.retryDelay, 5);
            if (!this.fish.isInLava()) {
                this.fish.getNavigation().stop();
            }
        }
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(VARIANT, Variant.CINDERFISH.ordinal());
    }

    public Variant getVariant() {
        return Variant.byIndex(this.entityData.get(VARIANT));
    }

    public void setVariant(Variant variant) {
        this.entityData.set(VARIANT, variant.ordinal());
        this.refreshDimensions();
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> accessor) {
        super.onSyncedDataUpdated(accessor);
        if (VARIANT.equals(accessor)) {
            this.refreshDimensions();
        }
    }

    public Species getSpecies() {
        return this.getVariant().species();
    }

    @Override
    protected EntityDimensions getDefaultDimensions(Pose pose) {
        Variant variant = this.getVariant();
        return EntityDimensions.scalable(variant.width(), variant.height());
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.putString(VARIANT_TAG, this.getVariant().id());
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        this.setVariant(Variant.byId(input.getStringOr(VARIANT_TAG, this.getVariant().id())));
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        return new NetherTropicalFishNavigation(this, level);
    }

    @Override
    public boolean isInWater() {
        return super.isInWater() || isInFluidVolume(FluidTags.WATER) || isInLava();
    }

    @Override
    public boolean isInLava() {
        return super.isInLava() || isInFluidVolume(FluidTags.LAVA);
    }

    @Override
    public boolean isEyeInFluid(TagKey<Fluid> fluid) {
        BlockPos eyePos = BlockPos.containing(this.getX(), this.getEyeY(), this.getZ());
        if (fluid.equals(FluidTags.WATER) || fluid.equals(FluidTags.LAVA)) {
            FluidState fluidState = this.level().getFluidState(eyePos);
            return fluidState.is(fluid)
                    && this.getEyeY() < eyePos.getY() + fluidState.getHeight(this.level(), eyePos);
        }

        return super.isEyeInFluid(fluid);
    }

    private boolean isInFluidVolume(TagKey<Fluid> fluid) {
        AABB box = this.getBoundingBox().deflate(0.001);
        BlockPos min = BlockPos.containing(box.minX, box.minY, box.minZ);
        BlockPos max = BlockPos.containing(box.maxX, box.maxY, box.maxZ);
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        for (int x = min.getX(); x <= max.getX(); x++) {
            for (int y = min.getY(); y <= max.getY(); y++) {
                for (int z = min.getZ(); z <= max.getZ(); z++) {
                    pos.set(x, y, z);
                    FluidState fluidState = this.level().getFluidState(pos);
                    if (fluidState.is(fluid) && y + fluidState.getHeight(this.level(), pos) > box.minY) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    @Override
    protected void travelInFluid(Vec3 input) {
        if (this.isInLava()) {
            this.travelInWater(input, 0.0, false, this.getY());
        } else {
            super.travelInFluid(input);
        }
    }

    @Override
    protected void handleAirSupply(ServerLevel level, int preTickAirSupply) {
        if (this.isInLava()) {
            this.setAirSupply(this.getMaxAirSupply());
        } else if (this.isInWater()) {
            return;
        } else if (this.isAlive()) {
            this.setAirSupply(preTickAirSupply - 1);
            if (this.shouldTakeDrowningDamage()) {
                this.setAirSupply(0);
                this.hurtServer(level, this.damageSources().drown(), 2.0F);
            }
        }
    }

    @Override
    public boolean canBreatheUnderFluid(Fluid fluid) {
        return fluid.defaultFluidState().is(FluidTags.LAVA);
    }

    @Override
    @SuppressWarnings("removal")
    public boolean canBreatheUnderwater() {
        return false;
    }

    @Override
    public void aiStep() {
        if (this.isInLava()) {
            this.addDeltaMovement(0.0, 0.005, 0.0);
        }
        super.aiStep();
    }

    @Override
    public ItemStack getBucketItemStack() {
        return new ItemStack(ModItems.NETHER_TROPICAL_FISH_BUCKET.get());
    }

    @Override
    public void saveToBucketTag(ItemStack bucket) {
        Bucketable.saveDefaultDataToBucketTag(this, bucket);
        CustomData.update(DataComponents.BUCKET_ENTITY_DATA, bucket,
                tag -> tag.putString(VARIANT_TAG, this.getVariant().id()));
    }

    @Override
    public boolean canBePickedUpWithBucket(ItemStack itemStack) {
        return itemStack.is(Items.LAVA_BUCKET);
    }

    @Override
    protected SoundEvent getFlopSound() {
        return SoundEvents.COD_FLOP;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.COD_AMBIENT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.COD_DEATH;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource damageSource) {
        return SoundEvents.COD_HURT;
    }
}