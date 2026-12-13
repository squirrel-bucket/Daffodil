package com.squirrelbucket.daffodil.mixin;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.Set;

@Mixin(BlockEntityType.class)
public interface ChargedGlowstoneComparatorMixin {
    @Accessor("validBlocks")
    Set<Block> daffodil$getValidBlocks();

    @Mutable
    @Accessor("validBlocks")
    void daffodil$setValidBlocks(Set<Block> validBlocks);
}