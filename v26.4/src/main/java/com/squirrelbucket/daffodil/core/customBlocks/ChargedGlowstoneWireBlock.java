package com.squirrelbucket.daffodil.core.customBlocks;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.RedstoneWireBlock;
import net.minecraft.world.level.block.state.BlockState;

public class ChargedGlowstoneWireBlock extends RedstoneWireBlock {
    public static final int PARTICLE_COLOR_RGB = 0xFFA100;
    public static final int TINT_COLOR_POWERED_ARGB = 0xFFFFA100;
    public static final int TINT_COLOR_UNPOWERED_ARGB = 0xFF684302;

    public static int getTintColor(int power) {
        int clampedPower = Math.max(0, Math.min(15, power));
        float strength = clampedPower / 15.0F;
        int red = interpolateChannel(TINT_COLOR_UNPOWERED_ARGB >> 16 & 0xFF,
                TINT_COLOR_POWERED_ARGB >> 16 & 0xFF, strength);
        int green = interpolateChannel(TINT_COLOR_UNPOWERED_ARGB >> 8 & 0xFF,
                TINT_COLOR_POWERED_ARGB >> 8 & 0xFF, strength);
        int blue = interpolateChannel(TINT_COLOR_UNPOWERED_ARGB & 0xFF,
                TINT_COLOR_POWERED_ARGB & 0xFF, strength);
        return 0xFF000000 | red << 16 | green << 8 | blue;
    }

    private static int interpolateChannel(int from, int to, float strength) {
        return Math.round(from + (to - from) * strength);
    }

    public ChargedGlowstoneWireBlock(Properties properties) {
        super(properties);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (state.getValue(POWER) == 0 || random.nextInt(10) != 0) {
            return;
        }

        double x = pos.getX() + 0.25 + random.nextDouble() * 0.5;
        double y = pos.getY() + 0.0625;
        double z = pos.getZ() + 0.25 + random.nextDouble() * 0.5;
        double xSpeed = (random.nextDouble() - 0.5) * 0.1;
        double zSpeed = (random.nextDouble() - 0.5) * 0.1;
        level.addParticle(new DustParticleOptions(PARTICLE_COLOR_RGB, 1.0F), x, y, z, xSpeed, 0.0, zSpeed);
    }
}