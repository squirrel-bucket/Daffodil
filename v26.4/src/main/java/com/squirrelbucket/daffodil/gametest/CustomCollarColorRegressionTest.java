package com.squirrelbucket.daffodil.gametest;

import com.squirrelbucket.daffodil.client.CustomDyeColors;
import com.squirrelbucket.daffodil.core.CustomCollarColorAccess;
import com.squirrelbucket.daffodil.core.ModItems;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.BuiltinTestFunctions;
import net.minecraft.gametest.framework.FunctionGameTestInstance;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.animal.feline.Cat;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;

public final class CustomCollarColorRegressionTest {
    private CustomCollarColorRegressionTest() {}

    public static void register(RegisterGameTestsEvent event) {
        Holder<TestEnvironmentDefinition<?>> environment = event.registerEnvironment(
                Identifier.fromNamespaceAndPath("daffodil", "custom_collar_color_regression"));
        TestData<Holder<TestEnvironmentDefinition<?>>> testData = new TestData<>(
                environment, Identifier.withDefaultNamespace("empty"), 1, 0, true);
        event.registerTest(Identifier.fromNamespaceAndPath("daffodil", "custom_collar_colors"),
                data -> new FunctionGameTestInstance(BuiltinTestFunctions.ALWAYS_PASS, data) {
                    @Override
                    public void run(GameTestHelper helper) {
                        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
                        Wolf wolf = helper.spawn(EntityTypes.WOLF, 1, 1, 1);
                        wolf.setTame(true, false);
                        wolf.setOwner(player);

                        ItemStack burgundyDye = new ItemStack(ModItems.BURGUNDY_DYE.get());
                        player.setItemInHand(InteractionHand.MAIN_HAND, burgundyDye);
                        helper.assertTrue(wolf.mobInteract(player, InteractionHand.MAIN_HAND)
                                        == InteractionResult.SUCCESS,
                                "The owner should be able to dye a wolf collar Burgundy");
                        helper.assertTrue(wolf.getCollarColor() == DyeColor.BROWN
                                        && ((CustomCollarColorAccess) wolf).daffodil$getCustomCollarColor()
                                        == CustomDyeColors.BURGUNDY.getRgb()
                                        && burgundyDye.isEmpty(),
                                "A Burgundy wolf collar should keep custom RGB and consume its dye");

                        ItemStack brownDye = new ItemStack(
                                BuiltInRegistries.ITEM.getValue(Identifier.withDefaultNamespace("brown_dye")));
                        player.setItemInHand(InteractionHand.MAIN_HAND, brownDye);
                        helper.assertTrue(wolf.mobInteract(player, InteractionHand.MAIN_HAND)
                                        == InteractionResult.SUCCESS
                                        && wolf.getCollarColor() == DyeColor.BROWN
                                        && ((CustomCollarColorAccess) wolf).daffodil$getCustomCollarColor() == -1
                                        && brownDye.isEmpty(),
                                "Vanilla brown dye should replace Burgundy despite sharing its carrier color");

                        Cat cat = helper.spawn(EntityTypes.CAT, 2, 1, 1);
                        cat.setTame(true, false);
                        cat.setOwner(player);
                        ItemStack scarletDye = new ItemStack(ModItems.SCARLET_DYE.get());
                        player.setItemInHand(InteractionHand.MAIN_HAND, scarletDye);
                        helper.assertTrue(cat.mobInteract(player, InteractionHand.MAIN_HAND)
                                        == InteractionResult.SUCCESS,
                                "The owner should be able to dye a cat collar Scarlet");
                        helper.assertTrue(cat.getCollarColor() == DyeColor.RED
                                        && ((CustomCollarColorAccess) cat).daffodil$getCustomCollarColor()
                                        == CustomDyeColors.SCARLET.getRgb()
                                        && scarletDye.isEmpty(),
                                "A Scarlet cat collar should keep custom RGB and consume its dye");

                        ItemStack mintGreenDye = new ItemStack(ModItems.MINT_GREEN_DYE.get());
                        player.setItemInHand(InteractionHand.MAIN_HAND, mintGreenDye);
                        helper.assertTrue(cat.mobInteract(player, InteractionHand.MAIN_HAND) == InteractionResult.SUCCESS
                                        && cat.getCollarColor() == DyeColor.LIME
                                        && ((CustomCollarColorAccess) cat).daffodil$getCustomCollarColor()
                                        == CustomDyeColors.MINT_GREEN.getRgb()
                                        && mintGreenDye.isEmpty(),
                                "Mint Green should dye a cat collar and store its custom RGB");
                        ItemStack limeDye = new ItemStack(
                                BuiltInRegistries.ITEM.getValue(Identifier.withDefaultNamespace("lime_dye")));
                        player.setItemInHand(InteractionHand.MAIN_HAND, limeDye);
                        helper.assertTrue(cat.mobInteract(player, InteractionHand.MAIN_HAND) == InteractionResult.SUCCESS
                                        && cat.getCollarColor() == DyeColor.LIME
                                        && ((CustomCollarColorAccess) cat).daffodil$getCustomCollarColor() == -1
                                        && limeDye.isEmpty(),
                                "Vanilla Lime should replace the Mint Green custom collar color");

                        ItemStack coralDye = new ItemStack(ModItems.CORAL_DYE.get());
                        player.setItemInHand(InteractionHand.MAIN_HAND, coralDye);
                        helper.assertTrue(cat.mobInteract(player, InteractionHand.MAIN_HAND) == InteractionResult.SUCCESS
                                        && cat.getCollarColor() == DyeColor.ORANGE
                                        && ((CustomCollarColorAccess) cat).daffodil$getCustomCollarColor()
                                        == CustomDyeColors.CORAL.getRgb()
                                        && coralDye.isEmpty(),
                                "Coral should dye a cat collar and store its custom RGB");
                        ItemStack orangeDye = new ItemStack(
                                BuiltInRegistries.ITEM.getValue(Identifier.withDefaultNamespace("orange_dye")));
                        player.setItemInHand(InteractionHand.MAIN_HAND, orangeDye);
                        helper.assertTrue(cat.mobInteract(player, InteractionHand.MAIN_HAND) == InteractionResult.SUCCESS
                                        && cat.getCollarColor() == DyeColor.ORANGE
                                        && ((CustomCollarColorAccess) cat).daffodil$getCustomCollarColor() == -1
                                        && orangeDye.isEmpty(),
                                "Vanilla Orange should replace the Coral custom collar color");
                        helper.succeed();
                    }
                }, testData);
    }
}