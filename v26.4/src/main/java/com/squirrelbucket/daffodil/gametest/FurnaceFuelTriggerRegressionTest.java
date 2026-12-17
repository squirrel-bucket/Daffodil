package com.squirrelbucket.daffodil.gametest;

import com.squirrelbucket.daffodil.core.FurnaceFuelTracking;
import com.squirrelbucket.daffodil.core.ModItems;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.gametest.framework.BuiltinTestFunctions;
import net.minecraft.gametest.framework.FunctionGameTestInstance;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;

public final class FurnaceFuelTriggerRegressionTest {
    private static final Identifier ADVANCEMENT_ID = Identifier.fromNamespaceAndPath(
            "daffodil", "adventure/bucket_of_nether_tropical_fish_in_furnace");

    private FurnaceFuelTriggerRegressionTest() {}

    public static void register(RegisterGameTestsEvent event) {
        Holder<TestEnvironmentDefinition<?>> environment = event.registerEnvironment(
                Identifier.fromNamespaceAndPath("daffodil", "furnace_fuel_trigger_regression"));
        TestData<Holder<TestEnvironmentDefinition<?>>> testData = new TestData<>(
                environment, Identifier.withDefaultNamespace("empty"), 1, 0, true);
        event.registerTest(Identifier.fromNamespaceAndPath("daffodil", "furnace_fuel_trigger_on_cook_start"),
                data -> new FunctionGameTestInstance(BuiltinTestFunctions.ALWAYS_PASS, data) {
                    @Override
                    public void run(GameTestHelper helper) {
                        BlockPos localPos = new BlockPos(2, 1, 2);
                        helper.setBlock(localPos, Blocks.FURNACE);
                        BlockPos pos = helper.absolutePos(localPos);
                        AbstractFurnaceBlockEntity furnace = (AbstractFurnaceBlockEntity)
                                helper.getLevel().getBlockEntity(pos);
                        @SuppressWarnings("removal")
                        ServerPlayer player = helper.makeMockServerPlayerInLevel();
                        AdvancementHolder advancement = helper.getLevel().getServer().getAdvancements().get(ADVANCEMENT_ID);
                        helper.assertTrue(advancement != null, "The furnace fuel advancement must be loaded");

                        ItemStack fishBucket = new ItemStack(ModItems.NETHER_TROPICAL_FISH_BUCKET.get());
                        furnace.setItem(1, fishBucket.copy());
                        ((FurnaceFuelTracking) furnace).daffodil$trackFuelUser(player, fishBucket);

                        AbstractFurnaceBlockEntity.serverTick(
                                helper.getLevel(), pos, helper.getLevel().getBlockState(pos), furnace);
                        helper.assertTrue(!player.getAdvancements().getOrStartProgress(advancement).isDone(),
                                "Fuel insertion without a cooking ingredient must not award the advancement");
                        helper.assertTrue(furnace.getItem(1).is(ModItems.NETHER_TROPICAL_FISH_BUCKET.get()),
                                "The fish bucket must remain in the fuel slot until cooking can start");

                        furnace.setItem(0, new ItemStack(Items.RAW_IRON));
                        AbstractFurnaceBlockEntity.serverTick(
                                helper.getLevel(), pos, helper.getLevel().getBlockState(pos), furnace);
                        helper.assertTrue(furnace.getItem(1).is(Items.BUCKET),
                                "Starting smelting must leave an empty bucket in the fuel slot");
                        helper.assertTrue(player.getAdvancements().getOrStartProgress(advancement).isDone(),
                                "The advancement should be awarded when cooking consumes the fish bucket");
                        helper.succeed();
                    }
                }, testData);
    }
}