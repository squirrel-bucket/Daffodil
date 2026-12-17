package com.squirrelbucket.daffodil.core.customBlocks;

import com.squirrelbucket.daffodil.core.ModBlocks;
import com.squirrelbucket.daffodil.core.ModEffects;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;

public final class BlackenedConduitLogic {
    private BlackenedConduitLogic() {}

    public static boolean isBlackenedConduit(BlockState conduitState) {
        return conduitState.is(ModBlocks.BLACKENED_CONDUIT.get());
    }

    public static boolean isLavaActivationPosition(FluidState fluidState) {
        return fluidState.is(FluidTags.LAVA);
    }

    public static Holder<MobEffect> effectFor(BlockState conduitState) {
        return isBlackenedConduit(conduitState) ? ModEffects.BLACKENED_CONDUIT_POWER : MobEffects.CONDUIT_POWER;
    }

    public static boolean isBlackstoneFrame(BlockState frameState) {
        return frameState.is(Blocks.BLACKSTONE)
                || frameState.is(Blocks.GILDED_BLACKSTONE)
                || frameState.is(Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS)
                || frameState.is(Blocks.POLISHED_BLACKSTONE_BRICKS)
                || frameState.is(Blocks.POLISHED_BLACKSTONE)
                || frameState.is(Blocks.CHISELED_POLISHED_BLACKSTONE);
    }

    public static boolean shouldAffectPlayer(BlockState conduitState, boolean inWaterOrRain, boolean inLava) {
        return isBlackenedConduit(conduitState) ? inLava : inWaterOrRain;
    }
}