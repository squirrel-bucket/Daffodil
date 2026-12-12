package com.squirrelbucket.daffodil.customBlockEntities;

import com.squirrelbucket.daffodil.core.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class CustomShulkerBoxBlockEntity extends ShulkerBoxBlockEntity {
    public CustomShulkerBoxBlockEntity(BlockPos position, BlockState state) {
        super(((ShulkerBoxBlock) state.getBlock()).getColor(), position, state);
    }

    @Override
    public BlockEntityType<?> getType() {
        return ModBlockEntities.CUSTOM_SHULKER_BOX.get();
    }
}