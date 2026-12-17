package com.squirrelbucket.daffodil.gametest;

import com.squirrelbucket.daffodil.client.CustomDyeColors;
import com.squirrelbucket.daffodil.core.CustomWoolColorAccess;
import com.squirrelbucket.daffodil.core.ModItems;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.BuiltinTestFunctions;
import net.minecraft.gametest.framework.FunctionGameTestInstance;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.animal.sheep.Sheep;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;

public final class SheepColorRegressionTest {
    private SheepColorRegressionTest() {}

    public static void register(RegisterGameTestsEvent event) {
        Holder<TestEnvironmentDefinition<?>> environment = event.registerEnvironment(
                Identifier.fromNamespaceAndPath("daffodil", "sheep_color_regression"));
        TestData<Holder<TestEnvironmentDefinition<?>>> testData = new TestData<>(
                environment, Identifier.withDefaultNamespace("empty"), 1, 0, true);
        event.registerTest(Identifier.fromNamespaceAndPath("daffodil", "custom_sheep_colors"),
                data -> new FunctionGameTestInstance(BuiltinTestFunctions.ALWAYS_PASS, data) {
                    @Override
                    public void run(GameTestHelper helper) {
                        Sheep sheep = helper.spawn(EntityTypes.SHEEP, 1, 1, 1);
                        Player player = helper.makeMockPlayer(GameType.SURVIVAL);

                        ItemStack burgundyDye = new ItemStack(ModItems.BURGUNDY_DYE.get());
                        helper.assertTrue(interact(player, sheep, burgundyDye)
                                        == InteractionResult.SUCCESS,
                                "Burgundy dye should apply to a sheep");
                        helper.assertTrue(sheep.getColor() == DyeColor.BROWN
                                        && ((CustomWoolColorAccess) sheep).daffodil$getCustomWoolColor()
                                        == CustomDyeColors.BURGUNDY.getRgb(),
                                "Custom wool color should be synced alongside its vanilla carrier");

                        ItemStack brownDye = new ItemStack(
                                BuiltInRegistries.ITEM.getValue(Identifier.withDefaultNamespace("brown_dye")));
                        helper.assertTrue(interact(player, sheep, brownDye)
                                        == InteractionResult.SUCCESS,
                                "Vanilla brown dye should replace Burgundy even though it shares the carrier color");
                        helper.assertTrue(((CustomWoolColorAccess) sheep).daffodil$getCustomWoolColor() == -1
                                        && sheep.getColor() == DyeColor.BROWN && brownDye.isEmpty(),
                                "Vanilla brown dye should clear the custom color and be consumed");

                        ItemStack burgundyDyeAgain = new ItemStack(ModItems.BURGUNDY_DYE.get());
                        interact(player, sheep, burgundyDyeAgain);
                        ItemStack greenDye = new ItemStack(
                                BuiltInRegistries.ITEM.getValue(Identifier.withDefaultNamespace("green_dye")));
                        interact(player, sheep, greenDye);
                        helper.assertTrue(sheep.getColor() == DyeColor.GREEN
                                        && ((CustomWoolColorAccess) sheep).daffodil$getCustomWoolColor() == -1,
                                "Other vanilla dyes should replace custom wool colors");

                        ItemStack daffodilDye = new ItemStack(ModItems.DAFFODIL_DYE.get());
                        ItemStack scarletDye = new ItemStack(ModItems.SCARLET_DYE.get());
                        interact(player, sheep, daffodilDye);
                        interact(player, sheep, scarletDye);
                        helper.assertTrue(((CustomWoolColorAccess) sheep).daffodil$getCustomWoolColor()
                                        == CustomDyeColors.SCARLET.getRgb(),
                                "A second custom dye should replace the first custom color");

                        Sheep plumSheep = helper.spawn(EntityTypes.SHEEP, 4, 1, 1);
                        ItemStack plumDye = new ItemStack(ModItems.PLUM_DYE.get());
                        helper.assertTrue(interact(player, plumSheep, plumDye)
                                        == InteractionResult.SUCCESS
                                        && plumSheep.getColor() == DyeColor.PURPLE
                                        && ((CustomWoolColorAccess) plumSheep).daffodil$getCustomWoolColor()
                                        == CustomDyeColors.PLUM.getRgb(),
                                "Plum dye should retain its custom RGB alongside the Purple carrier");
                        helper.assertTrue(com.squirrelbucket.daffodil.core.CustomSheepWool.getWoolItem(
                                        CustomDyeColors.PLUM.getRgb()) == ModItems.PLUM_WOOL_ITEM.get(),
                                "A Plum sheep should map to Plum wool");
                        plumSheep.shear(helper.getLevel(), SoundSource.PLAYERS, ItemStack.EMPTY);
                        int plumWool = countDrops(helper, plumSheep, ModItems.PLUM_WOOL_ITEM.get());
                        helper.assertTrue(plumSheep.isSheared() && plumWool >= 1 && plumWool <= 3,
                                "A Plum sheep should shear one to three Plum wool");

                        Sheep mintGreenSheep = helper.spawn(EntityTypes.SHEEP, 5, 1, 1);
                        ItemStack mintGreenDye = new ItemStack(ModItems.MINT_GREEN_DYE.get());
                        helper.assertTrue(interact(player, mintGreenSheep, mintGreenDye)
                                        == InteractionResult.SUCCESS
                                        && mintGreenSheep.getColor() == DyeColor.LIME
                                        && ((CustomWoolColorAccess) mintGreenSheep).daffodil$getCustomWoolColor()
                                        == CustomDyeColors.MINT_GREEN.getRgb(),
                                "Mint Green dye should set the custom RGB and Lime carrier on sheep");
                        helper.assertTrue(com.squirrelbucket.daffodil.core.CustomSheepWool.getWoolItem(
                                        CustomDyeColors.MINT_GREEN.getRgb()) == ModItems.MINT_GREEN_WOOL_ITEM.get(),
                                "A Mint Green sheep should map to Mint Green wool");
                        ItemStack limeDye = new ItemStack(
                                BuiltInRegistries.ITEM.getValue(Identifier.withDefaultNamespace("lime_dye")));
                        helper.assertTrue(interact(player, mintGreenSheep, limeDye)
                                        == InteractionResult.SUCCESS
                                        && mintGreenSheep.getColor() == DyeColor.LIME
                                        && ((CustomWoolColorAccess) mintGreenSheep).daffodil$getCustomWoolColor() == -1
                                        && limeDye.isEmpty(),
                                "Vanilla Lime dye should replace Mint Green even though it shares the carrier color");
                        interact(player, mintGreenSheep, new ItemStack(ModItems.MINT_GREEN_DYE.get()));
                        mintGreenSheep.shear(helper.getLevel(), SoundSource.PLAYERS, ItemStack.EMPTY);
                        int mintGreenWool = countDrops(helper, mintGreenSheep, ModItems.MINT_GREEN_WOOL_ITEM.get());
                        helper.assertTrue(mintGreenSheep.isSheared() && mintGreenWool >= 1 && mintGreenWool <= 3,
                                "A Mint Green sheep should shear one to three Mint Green wool");

                        Sheep coralSheep = helper.spawn(EntityTypes.SHEEP, 6, 1, 1);
                        ItemStack coralDye = new ItemStack(ModItems.CORAL_DYE.get());
                        helper.assertTrue(interact(player, coralSheep, coralDye) == InteractionResult.SUCCESS
                                        && coralSheep.getColor() == DyeColor.ORANGE
                                        && ((CustomWoolColorAccess) coralSheep).daffodil$getCustomWoolColor()
                                        == CustomDyeColors.CORAL.getRgb(),
                                "Coral dye should set the custom RGB and Orange carrier on sheep");
                        helper.assertTrue(com.squirrelbucket.daffodil.core.CustomSheepWool.getWoolItem(
                                        CustomDyeColors.CORAL.getRgb()) == ModItems.CORAL_WOOL_ITEM.get(),
                                "A Coral sheep should map to Coral wool");
                        ItemStack orangeDye = new ItemStack(
                                BuiltInRegistries.ITEM.getValue(Identifier.withDefaultNamespace("orange_dye")));
                        helper.assertTrue(interact(player, coralSheep, orangeDye) == InteractionResult.SUCCESS
                                        && coralSheep.getColor() == DyeColor.ORANGE
                                        && ((CustomWoolColorAccess) coralSheep).daffodil$getCustomWoolColor() == -1
                                        && orangeDye.isEmpty(),
                                "Vanilla Orange dye should replace Coral despite sharing its carrier color");
                        interact(player, coralSheep, new ItemStack(ModItems.CORAL_DYE.get()));
                        coralSheep.shear(helper.getLevel(), SoundSource.PLAYERS, ItemStack.EMPTY);
                        int coralWool = countDrops(helper, coralSheep, ModItems.CORAL_WOOL_ITEM.get());
                        helper.assertTrue(coralSheep.isSheared() && coralWool >= 1 && coralWool <= 3,
                                "A Coral sheep should shear one to three Coral wool");

                        sheep.shear(helper.getLevel(), SoundSource.PLAYERS, ItemStack.EMPTY);
                        helper.assertTrue(sheep.isSheared(), "Shearing should leave the sheep sheared");
                        helper.assertTrue(((CustomWoolColorAccess) sheep).daffodil$getCustomWoolColor()
                                        == CustomDyeColors.SCARLET.getRgb(),
                                "Shearing should preserve the sheep's color for regrowth");
                        int shearedWool = countDrops(helper, sheep, ModItems.SCARLET_WOOL_ITEM.get());
                        helper.assertTrue(shearedWool >= 1 && shearedWool <= 3,
                                "A Scarlet sheep should shear one to three Scarlet wool");

                        AABB dropBounds = sheep.getBoundingBox().inflate(3.0);
                        sheep.setSheared(false);
                        sheep.hurtServer(helper.getLevel(), helper.getLevel().damageSources().generic(), 100.0F);
                        int afterDeath = countDrops(helper, dropBounds, ModItems.SCARLET_WOOL_ITEM.get());
                        helper.assertTrue(!sheep.isAlive(), "The test sheep should die");
                        helper.assertTrue(afterDeath == shearedWool + 1,
                                "An unsheared Scarlet sheep should drop one Scarlet wool when slain");
                        helper.succeed();
                    }
                }, testData);
    }

    private static int countDrops(GameTestHelper helper, Sheep sheep, Item item) {
        return countDrops(helper, sheep.getBoundingBox().inflate(3.0), item);
    }

    private static InteractionResult interact(Player player, Sheep sheep, ItemStack itemStack) {
        player.setItemInHand(InteractionHand.MAIN_HAND, itemStack);
        InteractionResult itemResult = itemStack.interactLivingEntity(player, sheep, InteractionHand.MAIN_HAND);
        return itemResult.consumesAction() ? itemResult : sheep.mobInteract(player, InteractionHand.MAIN_HAND);
    }

    private static int countDrops(GameTestHelper helper, AABB bounds, Item item) {
        return helper.getLevel().getEntitiesOfClass(ItemEntity.class, bounds).stream()
                .filter(drop -> drop.getItem().is(item))
                .mapToInt(drop -> drop.getItem().getCount())
                .sum();
    }
}