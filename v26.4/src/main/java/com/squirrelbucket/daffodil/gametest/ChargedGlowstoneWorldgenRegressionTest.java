package com.squirrelbucket.daffodil.gametest;

import com.squirrelbucket.daffodil.core.ChargedGlowstoneWorldgen;
import com.squirrelbucket.daffodil.core.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.gametest.framework.BuiltinTestFunctions;
import net.minecraft.gametest.framework.FunctionGameTestInstance;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.resources.Identifier;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;

import java.util.ArrayList;
import java.util.List;

public final class ChargedGlowstoneWorldgenRegressionTest {
    private ChargedGlowstoneWorldgenRegressionTest() {}

    public static void register(RegisterGameTestsEvent event) {
        Holder<TestEnvironmentDefinition<?>> environment = event.registerEnvironment(
                Identifier.fromNamespaceAndPath("daffodil", "charged_glowstone_worldgen_regression"));
        TestData<Holder<TestEnvironmentDefinition<?>>> testData = new TestData<>(
                environment, Identifier.withDefaultNamespace("empty"), 10, 0, true);
        event.registerTest(Identifier.fromNamespaceAndPath("daffodil", "charged_glowstone_cluster_replacement"),
                data -> new FunctionGameTestInstance(BuiltinTestFunctions.ALWAYS_PASS, data) {
                    @Override
                    public void run(GameTestHelper helper) {
                        BlockPos origin = new BlockPos(4, 3, 4);
                        BlockPos center = origin.below();
                        List<BlockPos> cluster = new ArrayList<>();
                        for (int x = -1; x <= 1; x++) {
                            for (int y = -2; y <= 0; y++) {
                                for (int z = -1; z <= 1; z++) {
                                    BlockPos relativePos = origin.offset(x, y, z);
                                    helper.setBlock(relativePos, Blocks.GLOWSTONE);
                                    cluster.add(helper.absolutePos(relativePos));
                                }
                            }
                        }

                        List<BlockPos> foundCluster = ChargedGlowstoneWorldgen.findGlowstoneCluster(
                                helper.getLevel(), helper.absolutePos(origin));
                        helper.assertTrue(foundCluster.size() == cluster.size(),
                                "cluster detection should find the connected Glowstone component around its origin");
                        int replaced = ChargedGlowstoneWorldgen.replaceCentralGlowstone(
                                helper.getLevel(), foundCluster, 8, RandomSource.create(42L));
                        helper.assertTrue(replaced == 6,
                                "cluster replacement should cap the requested amount at six");
                        helper.assertTrue(helper.getBlockState(center).is(ModBlocks.CHARGED_GLOWSTONE.get()),
                                "the cluster's central Glowstone should be replaced first");

                        int glowstoneCount = 0;
                        int chargedGlowstoneCount = 0;
                        for (BlockPos pos : cluster) {
                            if (helper.getLevel().getBlockState(pos).is(Blocks.GLOWSTONE)) {
                                glowstoneCount++;
                            } else if (helper.getLevel().getBlockState(pos).is(ModBlocks.CHARGED_GLOWSTONE.get())) {
                                chargedGlowstoneCount++;
                            }
                        }
                        helper.assertTrue(glowstoneCount + chargedGlowstoneCount == cluster.size(),
                                "replacement must not add or remove blocks from the cluster");
                        helper.assertTrue(chargedGlowstoneCount == 6,
                                "a cluster should contain no more than six replacements");
                        helper.succeed();
                    }
                }, testData);
    }
}