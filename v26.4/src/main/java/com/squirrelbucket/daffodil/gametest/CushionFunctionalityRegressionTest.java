package com.squirrelbucket.daffodil.gametest;

import com.squirrelbucket.daffodil.core.ModItems;
import com.squirrelbucket.daffodil.entity.CushionColorVariant;
import com.squirrelbucket.daffodil.entity.CustomCushionEntity;
import com.squirrelbucket.daffodil.entity.CustomCushionItem;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.BuiltinTestFunctions;
import net.minecraft.gametest.framework.FunctionGameTestInstance;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;

import java.util.List;

public final class CushionFunctionalityRegressionTest {
    private CushionFunctionalityRegressionTest() {}

    public static void register(RegisterGameTestsEvent event) {
        Holder<TestEnvironmentDefinition<?>> environment = event.registerEnvironment(
                Identifier.fromNamespaceAndPath("daffodil", "cushion_functionality_regression"));
        TestData<Holder<TestEnvironmentDefinition<?>>> testData = new TestData<>(
                environment, Identifier.withDefaultNamespace("empty"), 1, 0, true);
        event.registerTest(Identifier.fromNamespaceAndPath("daffodil", "custom_cushions"),
                data -> new FunctionGameTestInstance(BuiltinTestFunctions.ALWAYS_PASS, data) {
                    @Override
                    public void run(GameTestHelper helper) {
                        BlockPos localSupportPos = new BlockPos(1, 1, 1);
                        helper.setBlock(localSupportPos, Blocks.STONE);
                        BlockPos supportPos = helper.absolutePos(localSupportPos);
                        Player player = helper.makeMockPlayer(GameType.SURVIVAL);

                        for (CushionColorVariant variant : CushionColorVariant.values()) {
                            ItemStack stack = new ItemStack(variant.getItem());
                            helper.assertTrue(stack.get(DataComponents.CUSHION_COLOR) == variant.getCarrierColor(),
                                    variant.getName() + " cushion should use its vanilla carrier color");
                            helper.assertTrue(variant.getItem() instanceof CustomCushionItem,
                                    variant.getName() + " should use the vanilla cushion item behavior");

                            player.setItemInHand(InteractionHand.MAIN_HAND, stack);
                            InteractionResult result = variant.getItem().useOn(createTopHit(player, supportPos));
                            helper.assertTrue(result == InteractionResult.SUCCESS,
                                    variant.getName() + " placement returned " + result);
                            helper.assertTrue(stack.isEmpty(), variant.getName() + " left stack count " + stack.getCount());

                            CustomCushionEntity cushion = findCushion(helper, supportPos);
                            helper.assertTrue(cushion != null, variant.getName() + " cushion entity should be placed");
                            if (cushion == null) {
                                return;
                            }
                            helper.assertTrue(cushion.getColorVariant() == variant
                                            && cushion.getColor() == variant.getCarrierColor(),
                                    variant.getName() + " color should survive placement");

                            if (variant == CushionColorVariant.DAFFODIL) {
                                InteractionResult sitResult = cushion.interact(
                                        player, InteractionHand.MAIN_HAND, cushion.position());
                                helper.assertTrue(sitResult.consumesAction(),
                                        "Cushion sitting returned " + sitResult);
                                helper.assertTrue(player.getVehicle() == cushion,
                                        "Players should be able to sit on a custom cushion");
                                player.stopRiding();
                            }

                            cushion.dropItem((net.minecraft.server.level.ServerLevel) helper.getLevel(), null);
                            List<ItemEntity> drops = helper.getLevel().getEntitiesOfClass(ItemEntity.class,
                                    new AABB(supportPos.getX() - 1.0, supportPos.getY(), supportPos.getZ() - 1.0,
                                            supportPos.getX() + 2.0, supportPos.getY() + 2.0, supportPos.getZ() + 2.0));
                            helper.assertTrue(drops.stream().anyMatch(drop -> drop.getItem().is(variant.getItem())),
                                    variant.getName() + " cushion should drop its matching custom item");
                            drops.forEach(ItemEntity::discard);

                            cushion.discard();
                        }

                        ItemStack rejectedStack = new ItemStack(ModItems.DAFFODIL_CUSHION.get());
                        player.setItemInHand(InteractionHand.MAIN_HAND, rejectedStack);
                        BlockHitResult sideHit = new BlockHitResult(new Vec3(1.0, 1.5, 1.5), Direction.WEST,
                                supportPos, false);
                        helper.assertTrue(ModItems.DAFFODIL_CUSHION.get().useOn(
                                        new UseOnContext(player, InteractionHand.MAIN_HAND, sideHit)) == InteractionResult.FAIL
                                        && !rejectedStack.isEmpty(),
                                "Cushions should retain vanilla's top-surface-only placement rule");
                        helper.succeed();
                    }
                }, testData);
    }

    private static UseOnContext createTopHit(Player player, BlockPos supportPos) {
        BlockHitResult hit = new BlockHitResult(new Vec3(supportPos.getX() + 0.5, supportPos.getY() + 1.0,
                supportPos.getZ() + 0.5), Direction.UP, supportPos, false);
        return new UseOnContext(player, InteractionHand.MAIN_HAND, hit);
    }

    private static CustomCushionEntity findCushion(GameTestHelper helper, BlockPos supportPos) {
        AABB area = new AABB(supportPos.getX() - 1.0, supportPos.getY(), supportPos.getZ() - 1.0,
                supportPos.getX() + 2.0, supportPos.getY() + 2.0, supportPos.getZ() + 2.0);
        List<CustomCushionEntity> cushions = helper.getLevel().getEntitiesOfClass(CustomCushionEntity.class, area);
        return cushions.isEmpty() ? null : cushions.getFirst();
    }
}