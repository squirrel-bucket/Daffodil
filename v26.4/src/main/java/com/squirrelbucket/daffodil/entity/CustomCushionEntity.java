package com.squirrelbucket.daffodil.entity;

import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.decoration.Cushion;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.sounds.SoundEvents;

public class CustomCushionEntity extends Cushion {
    private static final EntityDataAccessor<Integer> COLOR_VARIANT = SynchedEntityData.defineId(
            CustomCushionEntity.class, EntityDataSerializers.INT);

    public CustomCushionEntity(EntityType<CustomCushionEntity> type, Level level) {
        super(castType(type), level);
    }

    @SuppressWarnings("unchecked")
    private static EntityType<Cushion> castType(EntityType<CustomCushionEntity> type) {
        return (EntityType<Cushion>) (EntityType<?>) type;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(COLOR_VARIANT, CushionColorVariant.DAFFODIL.ordinal());
    }

    public CushionColorVariant getColorVariant() {
        return CushionColorVariant.byId(this.entityData.get(COLOR_VARIANT));
    }

    public void setColorVariant(CushionColorVariant colorVariant) {
        this.entityData.set(COLOR_VARIANT, colorVariant.ordinal());
        this.setColor(colorVariant.getCarrierColor());
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.putInt("DaffodilCushionColor", this.entityData.get(COLOR_VARIANT));
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        this.setColorVariant(CushionColorVariant.byId(input.getIntOr("DaffodilCushionColor", 0)));
    }

    @Override
    public ItemStack getPickResult() {
        return this.getCushionItemStack();
    }

    @Override
    public void dropItem(ServerLevel level, Entity causedBy) {
        this.playSound(SoundEvents.CUSHION_BREAK, 1.0F, 1.0F);
        this.showBreakingParticles(level);
        if (level.getGameRules().get(GameRules.ENTITY_DROPS)
                && !(causedBy instanceof Player player && player.hasInfiniteMaterials())) {
            ItemEntity itemEntity = this.spawnAtLocation(level, this.getCushionItemStack());
            if (itemEntity != null && causedBy instanceof LightningBolt) {
                itemEntity.setInvulnerableTime(20);
            }
        }
    }

    private void showBreakingParticles(ServerLevel level) {
        level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK,
                        this.getColorVariant().getWoolBlock().defaultBlockState()),
                this.getX(), this.getY(2.0 / 3.0), this.getZ(), 10,
                this.getBbWidth() / 4.0F, this.getBbHeight() / 4.0F, this.getBbWidth() / 4.0F, 0.05);
    }

    private ItemStack getCushionItemStack() {
        ItemStack itemStack = new ItemStack(this.getColorVariant().getItem());
        itemStack.set(DataComponents.CUSTOM_NAME, this.getCustomName());
        return itemStack;
    }
}