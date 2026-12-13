package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.core.ChargedGlowstoneWorldgen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.RandomNeighborSpreadFeature;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(RandomNeighborSpreadFeature.class)
public abstract class ChargedGlowstoneClusterMixin {
    @Shadow
    @Final
    private Holder<BlockStateProvider> block;

    @Inject(method = "place", at = @At("RETURN"))
    private void daffodil$replaceClusterCenterWithChargedGlowstone(
            WorldGenLevel level,
            ChunkGenerator chunkGenerator,
            RandomSource random,
            BlockPos origin,
            CallbackInfoReturnable<Boolean> callbackInfo) {
        if (!callbackInfo.getReturnValueZ()
                || !this.block.value().getState(level, RandomSource.create(0L), origin).is(Blocks.GLOWSTONE)
                || !random.nextBoolean()) {
            return;
        }

        int count = random.nextInt(7);
        ChargedGlowstoneWorldgen.replaceCentralGlowstone(
                level,
                ChargedGlowstoneWorldgen.findGlowstoneCluster(level, origin),
                count,
                random);
    }
}