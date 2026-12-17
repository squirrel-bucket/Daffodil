package com.squirrelbucket.daffodil.gametest;

import com.squirrelbucket.daffodil.client.CustomDyeColors;
import com.squirrelbucket.daffodil.core.CustomShulkerColorAccess;
import com.squirrelbucket.daffodil.core.ModBlockEntities;
import com.squirrelbucket.daffodil.core.ModBlocks;
import com.squirrelbucket.daffodil.core.ModItems;
import com.squirrelbucket.daffodil.customBlockEntities.CustomShulkerBoxBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.cauldron.CauldronInteraction;
import net.minecraft.core.cauldron.CauldronInteractions;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.component.DataComponents;
import net.minecraft.gametest.framework.BuiltinTestFunctions;
import net.minecraft.gametest.framework.FunctionGameTestInstance;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.monster.Shulker;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;

import java.util.List;
import java.util.Optional;

public final class ShulkerFunctionalityRegressionTest {
    private ShulkerFunctionalityRegressionTest() {}

    public static void register(RegisterGameTestsEvent event) {
        Holder<TestEnvironmentDefinition<?>> environment = event.registerEnvironment(
                Identifier.fromNamespaceAndPath("daffodil", "shulker_functionality_regression"));
        TestData<Holder<TestEnvironmentDefinition<?>>> testData = new TestData<>(
                environment, Identifier.withDefaultNamespace("empty"), 1, 0, true);
        event.registerTest(Identifier.fromNamespaceAndPath("daffodil", "custom_shulkers"),
                data -> new FunctionGameTestInstance(BuiltinTestFunctions.ALWAYS_PASS, data) {
                    @Override
                    public void run(GameTestHelper helper) {
                        assertShulkerBox(helper, ModBlocks.DAFFODIL_SHULKER_BOX.get(), ModItems.DAFFODIL_SHULKER_BOX.get(), CustomDyeColors.DAFFODIL);
                        assertShulkerBox(helper, ModBlocks.BURGUNDY_SHULKER_BOX.get(), ModItems.BURGUNDY_SHULKER_BOX.get(), CustomDyeColors.BURGUNDY);
                        assertShulkerBox(helper, ModBlocks.SCARLET_SHULKER_BOX.get(), ModItems.SCARLET_SHULKER_BOX.get(), CustomDyeColors.SCARLET);
                        assertShulkerBox(helper, ModBlocks.PLUM_SHULKER_BOX.get(), ModItems.PLUM_SHULKER_BOX.get(), CustomDyeColors.PLUM);
                        assertShulkerBox(helper, ModBlocks.MINT_GREEN_SHULKER_BOX.get(), ModItems.MINT_GREEN_SHULKER_BOX.get(), CustomDyeColors.MINT_GREEN);
                        assertShulkerBox(helper, ModBlocks.CORAL_SHULKER_BOX.get(), ModItems.CORAL_SHULKER_BOX.get(), CustomDyeColors.CORAL);
                        assertShulkerBoxRecoloring(helper);
                        assertShulkerBoxCauldronWashing(helper);
                        assertLivingShulkerDyeing(helper);
                        helper.succeed();
                    }
                }, testData);
    }

    private static void assertShulkerBox(GameTestHelper helper, Block block,
                                          net.minecraft.world.item.Item item, CustomDyeColors color) {
        ShulkerBoxBlock shulkerBoxBlock = (ShulkerBoxBlock) block;
        BlockState state = shulkerBoxBlock.defaultBlockState();
        BlockEntity blockEntity = shulkerBoxBlock.newBlockEntity(BlockPos.ZERO, state);
        ItemStack itemStack = new ItemStack(item);
        helper.assertTrue(blockEntity instanceof CustomShulkerBoxBlockEntity
                        && blockEntity.getType() == ModBlockEntities.CUSTOM_SHULKER_BOX.get(),
                color.getSerializedName() + " shulker boxes should use the registered custom container entity");
        helper.assertTrue(shulkerBoxBlock.getColor() == color.getVanillaCarrier()
                        && itemStack.get(DataComponents.SHULKER_COLOR) == color.getVanillaCarrier(),
                color.getSerializedName() + " shulker boxes should retain their vanilla carrier color");
        helper.assertTrue(BuiltInRegistries.BLOCK.getKey(block) != null,
                color.getSerializedName() + " shulker box should have a registered block state");
    }

    private static void assertLivingShulkerDyeing(GameTestHelper helper) {
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        Shulker shulker = helper.spawn(EntityTypes.SHULKER, 2, 1, 1);
        assertCustomDye(helper, player, shulker, ModItems.BURGUNDY_DYE.get(), CustomDyeColors.BURGUNDY);

        ItemStack brownDye = new ItemStack(BuiltInRegistries.ITEM.getValue(Identifier.withDefaultNamespace("brown_dye")));
        player.setItemInHand(InteractionHand.MAIN_HAND, brownDye);
        helper.assertTrue(player.interactOn(shulker, InteractionHand.MAIN_HAND, shulker.position()) == InteractionResult.SUCCESS
                        && shulker.getColor() == DyeColor.BROWN
                        && ((CustomShulkerColorAccess) shulker).daffodil$getCustomShulkerColor() == -1
                        && brownDye.isEmpty(),
                "Vanilla dye should replace a custom color that shares its carrier");

        assertCustomDye(helper, player, shulker, ModItems.DAFFODIL_DYE.get(), CustomDyeColors.DAFFODIL);
        assertCustomDye(helper, player, shulker, ModItems.SCARLET_DYE.get(), CustomDyeColors.SCARLET);
        assertCustomDye(helper, player, shulker, ModItems.PLUM_DYE.get(), CustomDyeColors.PLUM);
        assertCustomDye(helper, player, shulker, ModItems.MINT_GREEN_DYE.get(), CustomDyeColors.MINT_GREEN);
        assertCustomDye(helper, player, shulker, ModItems.CORAL_DYE.get(), CustomDyeColors.CORAL);
    }

    private static void assertCustomDye(GameTestHelper helper, Player player, Shulker shulker,
                                        Item dye, CustomDyeColors color) {
        ItemStack dyeStack = new ItemStack(dye);
        player.setItemInHand(InteractionHand.MAIN_HAND, dyeStack);
        helper.assertTrue(player.interactOn(shulker, InteractionHand.MAIN_HAND, shulker.position())
                        == InteractionResult.SUCCESS
                        && shulker.getColor() == color.getVanillaCarrier()
                        && ((CustomShulkerColorAccess) shulker).daffodil$getCustomShulkerColor() == color.getRgb()
                        && dyeStack.isEmpty(),
                color.getSerializedName() + " dye should set the matching carrier and custom RGB and be consumed");
    }

    private static void assertShulkerBoxRecoloring(GameTestHelper helper) {
        Item[] boxes = {
                ModItems.DAFFODIL_SHULKER_BOX.get(),
                ModItems.BURGUNDY_SHULKER_BOX.get(),
                ModItems.SCARLET_SHULKER_BOX.get(),
                ModItems.PLUM_SHULKER_BOX.get(),
                ModItems.MINT_GREEN_SHULKER_BOX.get(),
                ModItems.CORAL_SHULKER_BOX.get()
        };
        Item[] dyes = {
                ModItems.DAFFODIL_DYE.get(),
                ModItems.BURGUNDY_DYE.get(),
                ModItems.SCARLET_DYE.get(),
                ModItems.PLUM_DYE.get(),
                ModItems.MINT_GREEN_DYE.get(),
                ModItems.CORAL_DYE.get()
        };
        Component name = Component.literal("Stored cargo");
        ItemStack current = new ItemStack(Items.SHULKER_BOX);
        current.set(DataComponents.CUSTOM_NAME, name);
        for (int i = 0; i < boxes.length; i++) {
            current = craftShulkerBox(helper, current, dyes[i]);
            helper.assertTrue(current.is(boxes[i]), "matching custom dye should recolor any shulker box");
            helper.assertTrue(name.equals(current.get(DataComponents.CUSTOM_NAME)),
                    "shulker recoloring should preserve the box's custom name and data");
        }
    }

    private static ItemStack craftShulkerBox(GameTestHelper helper, ItemStack box, Item dye) {
        CraftingInput input = CraftingInput.of(2, 2,
                List.of(box, new ItemStack(dye), ItemStack.EMPTY, ItemStack.EMPTY));
        Optional<RecipeHolder<CraftingRecipe>> recipe = helper.getLevel().recipeAccess()
                .getRecipeFor(RecipeType.CRAFTING, input, helper.getLevel());
        helper.assertTrue(recipe.isPresent(), "expected a matching custom shulker transmute recipe");
        return recipe.map(holder -> holder.value().assemble(input)).orElse(ItemStack.EMPTY);
    }

    private static void assertShulkerBoxCauldronWashing(GameTestHelper helper) {
        List<Item> boxes = List.of(
                ModItems.DAFFODIL_SHULKER_BOX.get(),
                ModItems.BURGUNDY_SHULKER_BOX.get(),
                ModItems.SCARLET_SHULKER_BOX.get(),
                ModItems.PLUM_SHULKER_BOX.get(),
                ModItems.MINT_GREEN_SHULKER_BOX.get(),
                ModItems.CORAL_SHULKER_BOX.get());
        for (Item box : boxes) {
            helper.assertTrue(CauldronInteractions.WATER.get(new ItemStack(box)) != CauldronInteraction.DEFAULT,
                    box.getDescriptionId() + " should be washable in water cauldrons");
        }

        BlockPos cauldronPos = new BlockPos(1, 1, 3);
        BlockPos absoluteCauldronPos = helper.absolutePos(cauldronPos);
        BlockState fullWaterCauldron = Blocks.WATER_CAULDRON.defaultBlockState()
                .setValue(LayeredCauldronBlock.LEVEL, 3);
        helper.setBlock(cauldronPos, fullWaterCauldron);
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        ItemStack dyedBox = new ItemStack(ModItems.CORAL_SHULKER_BOX.get());
        Component name = Component.literal("Washed cargo");
        dyedBox.set(DataComponents.CUSTOM_NAME, name);
        player.setItemInHand(InteractionHand.MAIN_HAND, dyedBox);

        CauldronInteraction interaction = CauldronInteractions.WATER.get(dyedBox);
        InteractionResult result = interaction.interact(fullWaterCauldron, helper.getLevel(), absoluteCauldronPos,
                player, InteractionHand.MAIN_HAND, dyedBox);
        ItemStack washedBox = player.getItemInHand(InteractionHand.MAIN_HAND);
        helper.assertTrue(result == InteractionResult.SUCCESS && washedBox.is(Items.SHULKER_BOX),
                "washing a custom shulker box should return the uncolored vanilla box");
        helper.assertTrue(name.equals(washedBox.get(DataComponents.CUSTOM_NAME)),
                "washing a shulker box should preserve its custom name and data");
        helper.assertTrue(helper.getBlockState(cauldronPos).getValue(LayeredCauldronBlock.LEVEL) == 2,
                "washing a shulker box should lower water-cauldron level by one");
    }
}