package com.squirrelbucket.daffodil.gametest;

import com.squirrelbucket.daffodil.core.ModItems;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.gametest.framework.BuiltinTestFunctions;
import net.minecraft.gametest.framework.FunctionGameTestInstance;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.DiscFragmentItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.JukeboxPlayable;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;

public final class MusicDiscFunctionalityRegressionTest {
    private MusicDiscFunctionalityRegressionTest() {}

    public static void register(RegisterGameTestsEvent event) {
        Holder<TestEnvironmentDefinition<?>> environment = event.registerEnvironment(
                Identifier.fromNamespaceAndPath("daffodil", "music_disc_functionality_regression"));
        TestData<Holder<TestEnvironmentDefinition<?>>> testData = new TestData<>(
                environment, Identifier.withDefaultNamespace("empty"), 1, 0, true);
        event.registerTest(Identifier.fromNamespaceAndPath("daffodil", "borealis_music_disc"),
                data -> new FunctionGameTestInstance(BuiltinTestFunctions.ALWAYS_PASS, data) {
                    @Override
                    public void run(GameTestHelper helper) {
                        ItemStack disc = new ItemStack(ModItems.MUSIC_DISC_BOREALIS.get());
                        JukeboxPlayable playable = disc.get(DataComponents.JUKEBOX_PLAYABLE);
                        helper.assertTrue(playable != null, "Borealis disc should be jukebox playable");
                        helper.assertTrue(playable.song().unwrapKey().map(ModItems.BOREALIS_SONG::equals).orElse(false),
                                "Borealis disc should point to the Borealis jukebox song");
                        helper.assertTrue(ModItems.DISC_FRAGMENT_BOREALIS.get() instanceof DiscFragmentItem,
                                "Borealis fragment should use vanilla disc-fragment behavior");
                        helper.succeed();
                    }
                }, testData);
    }
}