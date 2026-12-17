package com.squirrelbucket.daffodil.gametest;

import com.squirrelbucket.daffodil.core.ModBlocks;
import com.squirrelbucket.daffodil.core.ModItems;
import com.squirrelbucket.daffodil.core.customBlocks.ChargedGlowstoneLampBlock;
import com.squirrelbucket.daffodil.core.customBlocks.ChargedGlowstoneSignals;
import com.squirrelbucket.daffodil.core.customBlocks.ChargedGlowstoneWireBlock;
import com.squirrelbucket.daffodil.core.customBlocks.LayeredDustWireBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.BuiltinTestFunctions;
import net.minecraft.gametest.framework.FunctionGameTestInstance;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ComparatorBlock;
import net.minecraft.world.level.block.RedstoneWireBlock;
import net.minecraft.world.level.block.entity.ComparatorBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.RedstoneSide;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;

import java.util.List;
import java.util.Optional;

public final class ChargedGlowstoneRegressionTest {
    private ChargedGlowstoneRegressionTest() {}

    public static void register(RegisterGameTestsEvent event) {
        Holder<TestEnvironmentDefinition<?>> environment = event.registerEnvironment(
                Identifier.fromNamespaceAndPath("daffodil", "charged_glowstone_regression"));
        TestData<Holder<TestEnvironmentDefinition<?>>> testData = new TestData<>(
                environment, Identifier.withDefaultNamespace("empty"), 10, 0, true);
        event.registerTest(Identifier.fromNamespaceAndPath("daffodil", "charged_glowstone_components"),
                data -> new FunctionGameTestInstance(BuiltinTestFunctions.ALWAYS_PASS, data) {
                    @Override
                    public void run(GameTestHelper helper) {
                        assertCraftingRecipes(helper);

                        helper.assertTrue(ModBlocks.CHARGED_GLOWSTONE_WIRE.get() instanceof ChargedGlowstoneWireBlock,
                                "charged glowstone wire should provide its custom particle behavior");
                        helper.assertTrue(ChargedGlowstoneWireBlock.PARTICLE_COLOR_RGB == 0xFFA100,
                                "charged glowstone dust particles should use #ffa100");
                        helper.assertTrue(ChargedGlowstoneWireBlock.TINT_COLOR_UNPOWERED_ARGB == 0xFF684302,
                                "unpowered charged glowstone wire should use #684302");
                        helper.assertTrue(ChargedGlowstoneWireBlock.TINT_COLOR_POWERED_ARGB == 0xFFFFA100,
                                "powered charged glowstone wire should use #ffa100");
                        int unpoweredTint = ChargedGlowstoneWireBlock.getTintColor(0);
                        int dimTint = ChargedGlowstoneWireBlock.getTintColor(5);
                        int brightTint = ChargedGlowstoneWireBlock.getTintColor(10);
                        int poweredTint = ChargedGlowstoneWireBlock.getTintColor(15);
                        helper.assertTrue(unpoweredTint == ChargedGlowstoneWireBlock.TINT_COLOR_UNPOWERED_ARGB,
                                "unpowered wire should use its dark tint");
                        helper.assertTrue(poweredTint == ChargedGlowstoneWireBlock.TINT_COLOR_POWERED_ARGB,
                                "maximum-power wire should use its bright tint");
                        helper.assertTrue(((dimTint >> 16) & 0xFF) < ((brightTint >> 16) & 0xFF)
                                        && ((dimTint >> 8) & 0xFF) < ((brightTint >> 8) & 0xFF),
                                "wire tint should become brighter as signal power increases");
                        helper.assertTrue(ModBlocks.CHARGED_GLOWSTONE_LAMP.get() instanceof ChargedGlowstoneLampBlock,
                                "charged glowstone lamp should have charged-only power behavior");

                        BlockPos sourcePos = new BlockPos(4, 1, 1);
                        BlockPos receiverPos = sourcePos.east();
                        BlockPos absoluteSourcePos = helper.absolutePos(sourcePos);
                        BlockPos absoluteReceiverPos = helper.absolutePos(receiverPos);
                        helper.setBlock(sourcePos, ModBlocks.CHARGED_GLOWSTONE_BLOCK.get());
                        helper.setBlock(receiverPos, Blocks.REDSTONE_LAMP);
                        helper.assertTrue(helper.getLevel().getSignal(absoluteSourcePos, Direction.WEST) == 0,
                                "charged glowstone should not power a vanilla redstone lamp");
                        helper.setBlock(receiverPos, ModBlocks.CHARGED_GLOWSTONE_LAMP.get());
                        helper.assertTrue(helper.getLevel().getSignal(absoluteSourcePos, Direction.WEST) > 0,
                                "charged glowstone should power the charged glowstone lamp");
                        helper.assertTrue(ChargedGlowstoneSignals.hasChargedNeighborSignal(helper.getLevel(), absoluteReceiverPos),
                                "charged glowstone lamp should accept a charged glowstone block");

                        BlockPos conductorPos = sourcePos.east();
                        BlockPos distantReceiverPos = conductorPos.east();
                        BlockPos absoluteConductorPos = helper.absolutePos(conductorPos);
                        helper.setBlock(conductorPos, Blocks.STONE);
                        helper.setBlock(distantReceiverPos, Blocks.REDSTONE_LAMP);
                        helper.assertTrue(helper.getLevel().getSignal(absoluteConductorPos, Direction.WEST) == 0,
                                "charged glowstone should not pass through a conductor into a vanilla redstone lamp");

                        helper.setBlock(sourcePos, Blocks.REDSTONE_BLOCK);
                        helper.setBlock(receiverPos, ModBlocks.CHARGED_GLOWSTONE_LAMP.get());
                        helper.setBlock(distantReceiverPos, ModBlocks.CHARGED_GLOWSTONE_LAMP.get());
                        helper.assertTrue(helper.getLevel().getSignal(absoluteConductorPos, Direction.WEST) == 0,
                                "vanilla redstone should not pass through a conductor into a charged glowstone lamp");
                        helper.assertTrue(helper.getLevel().getSignal(absoluteSourcePos, Direction.WEST) == 0,
                                "vanilla redstone block should not power a charged glowstone lamp");
                        helper.assertTrue(!ChargedGlowstoneSignals.hasChargedNeighborSignal(helper.getLevel(), absoluteReceiverPos),
                                "charged glowstone lamp should not accept a vanilla redstone block");

                        helper.setBlock(receiverPos, ModBlocks.CHARGED_GLOWSTONE_COMPARATOR.get());
                        helper.setBlock(receiverPos.below(), Blocks.STONE);
                        helper.setBlock(sourcePos.below(), Blocks.STONE);
                        helper.setBlock(sourcePos.west(), ModBlocks.CHARGED_GLOWSTONE_BLOCK.get());
                        helper.setBlock(sourcePos, ModBlocks.CHARGED_GLOWSTONE_WIRE.get());
                        int chargedSideInput = helper.getLevel().getControlInputSignal(absoluteSourcePos, Direction.WEST, false);
                        helper.assertTrue(chargedSideInput == 15,
                                "charged comparator should accept a charged wire side input; got " + chargedSideInput
                                        + " from " + helper.getBlockState(sourcePos).getValue(RedstoneWireBlock.POWER));

                        helper.setBlock(sourcePos.west(), Blocks.REDSTONE_BLOCK);
                        helper.setBlock(sourcePos, Blocks.REDSTONE_WIRE);
                        helper.assertTrue(helper.getBlockState(sourcePos).getValue(RedstoneWireBlock.POWER) > 0,
                                "vanilla redstone block should power vanilla wire");
                        int vanillaSideInput = helper.getLevel().getControlInputSignal(absoluteSourcePos, Direction.WEST, false);
                        boolean vanillaWireSuppressed = ChargedGlowstoneSignals.shouldSuppress(
                                helper.getBlockState(sourcePos), helper.getBlockState(receiverPos));
                        helper.assertTrue(vanillaSideInput == 0,
                                "charged comparator should reject a vanilla wire side input; got " + vanillaSideInput
                                        + ", suppress=" + vanillaWireSuppressed + ", receiver=" + helper.getBlockState(receiverPos));
                        helper.setBlock(receiverPos, Blocks.COMPARATOR);
                        helper.setBlock(sourcePos.west(), ModBlocks.CHARGED_GLOWSTONE_BLOCK.get());
                        helper.setBlock(sourcePos, ModBlocks.CHARGED_GLOWSTONE_WIRE.get());
                        helper.assertTrue(helper.getBlockState(sourcePos).getValue(RedstoneWireBlock.POWER) > 0,
                                "charged glowstone block should power charged wire");
                        helper.assertTrue(helper.getLevel().getControlInputSignal(absoluteSourcePos, Direction.WEST, false) == 0,
                                "vanilla comparator should reject a charged wire side input");
                        helper.setBlock(receiverPos, ModBlocks.CHARGED_GLOWSTONE_LAMP.get());
                        helper.assertTrue(ChargedGlowstoneSignals.hasChargedNeighborSignal(helper.getLevel(), absoluteReceiverPos),
                                "charged glowstone lamp should accept a powered charged wire");

                        List<ItemStack> supportedBlockDrops = Block.getDrops(Blocks.TORCH.defaultBlockState(),
                                helper.getLevel(), new BlockPos(3, 1, 1), null, null, ItemStack.EMPTY);
                        helper.assertTrue(supportedBlockDrops.stream().noneMatch(stack ->
                                        stack.is(ModItems.PERMAFROST_SHARD.get())
                                                || stack.is(ModItems.DISC_FRAGMENT_BOREALIS.get())),
                                "supported blocks must not receive the mineshaft-only shard loot: " + supportedBlockDrops);

                        BlockPos comparatorPos = new BlockPos(1, 1, 1);
                        helper.setBlock(new BlockPos(1, 0, 1), Blocks.STONE);
                        var comparator = ModBlocks.CHARGED_GLOWSTONE_COMPARATOR.get();
                        var comparatorState = comparator.defaultBlockState();
                        helper.assertTrue(BlockEntityTypes.COMPARATOR.getValidBlocks().contains(comparator),
                                "charged glowstone comparator should be registered as a valid comparator block");
                        helper.assertTrue(BlockEntityTypes.COMPARATOR.isValid(comparatorState),
                                "vanilla comparator block entity type should accept the custom comparator state");
                        helper.assertTrue(((ComparatorBlock) comparator).newBlockEntity(comparatorPos, comparatorState)
                                        instanceof ComparatorBlockEntity,
                                "charged glowstone comparator should create a comparator block entity");
                        helper.setBlock(comparatorPos, comparatorState);

                        BlockPos repeaterPos = new BlockPos(2, 1, 1);
                        helper.setBlock(new BlockPos(2, 0, 1), Blocks.STONE);
                        helper.setBlock(repeaterPos, ModBlocks.CHARGED_GLOWSTONE_REPEATER.get());
                        helper.runAfterDelay(1, () -> {
                            helper.assertTrue(helper.getBlockState(comparatorPos).is(ModBlocks.CHARGED_GLOWSTONE_COMPARATOR.get()),
                                    "charged glowstone comparator should remain placed");
                            helper.assertTrue(helper.getBlockState(repeaterPos).is(ModBlocks.CHARGED_GLOWSTONE_REPEATER.get()),
                                    "charged glowstone repeater should be placeable");
                            helper.succeed();
                        });
                    }
                }, testData);
        event.registerTest(Identifier.fromNamespaceAndPath("daffodil", "layered_dust_wire_channels"),
                data -> new FunctionGameTestInstance(BuiltinTestFunctions.ALWAYS_PASS, data) {
                    @Override
                    public void run(GameTestHelper helper) {
                        BlockPos layeredPos = new BlockPos(4, 1, 4);
                        BlockPos redNorthPos = layeredPos.north();
                        BlockPos redSouthPos = layeredPos.south();
                        BlockPos chargedEastPos = layeredPos.east();
                        BlockPos chargedWestPos = layeredPos.west();
                        BlockPos redSourcePos = redNorthPos.north();
                        BlockPos chargedSourcePos = chargedEastPos.east();

                        for (BlockPos pos : List.of(layeredPos, redNorthPos, redSouthPos, chargedEastPos,
                                chargedWestPos, redSourcePos, chargedSourcePos)) {
                            helper.setBlock(pos.below(), Blocks.STONE);
                        }

                        helper.setBlock(layeredPos, Blocks.REDSTONE_WIRE);
                        helper.setBlock(redNorthPos, Blocks.REDSTONE_WIRE);
                        helper.setBlock(redSouthPos, Blocks.REDSTONE_WIRE);
                        helper.setBlock(redSourcePos, Blocks.REDSTONE_BLOCK);
                        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
                        ItemStack chargedDust = new ItemStack(ModItems.CHARGED_GLOWSTONE_DUST.get());
                        player.setItemInHand(InteractionHand.MAIN_HAND, chargedDust);
                        BlockPos absoluteLayeredPos = helper.absolutePos(layeredPos);
                        BlockHitResult layerHit = new BlockHitResult(Vec3.atCenterOf(absoluteLayeredPos),
                                Direction.UP, absoluteLayeredPos, false);
                        InteractionResult layerResult = helper.getBlockState(layeredPos).useItemOn(chargedDust,
                                helper.getLevel(), player, InteractionHand.MAIN_HAND, layerHit);
                        helper.assertTrue(layerResult == InteractionResult.SUCCESS,
                                "placing charged dust on redstone wire should create a layered wire");
                        helper.assertTrue(chargedDust.isEmpty(), "layering the dust should consume one charged dust");

                        BlockState layeredState = helper.getBlockState(layeredPos);
                        helper.assertTrue(layeredState.is(ModBlocks.LAYERED_DUST_WIRE.get()),
                                "stacked dust should be represented by the internal layered wire state");
                        helper.assertTrue(LayeredDustWireBlock.channelAxis(layeredState, false) == Direction.Axis.Z
                                        && LayeredDustWireBlock.channelAxis(layeredState, true) == Direction.Axis.X,
                                "the second dust must be oriented perpendicular to the original wire");
                        helper.assertTrue(!LayeredDustWireBlock.canConnectTo(layeredState,
                                        Blocks.REDSTONE_WIRE.defaultBlockState(), Direction.EAST)
                                        && !LayeredDustWireBlock.canConnectTo(layeredState,
                                        ModBlocks.CHARGED_GLOWSTONE_WIRE.get().defaultBlockState(), Direction.NORTH),
                                "each wire type must refuse connections along the other channel's axis");

                        helper.setBlock(chargedEastPos, ModBlocks.CHARGED_GLOWSTONE_WIRE.get());
                        helper.setBlock(chargedWestPos, ModBlocks.CHARGED_GLOWSTONE_WIRE.get());

                        helper.runAfterDelay(2, () -> {
                            BlockState liveLayeredState = helper.getBlockState(layeredPos);
                            helper.assertTrue(liveLayeredState.shouldRedstoneWireConnectTo(helper.getLevel(),
                                            helper.absolutePos(layeredPos), Direction.WEST),
                                    "the layered block should accept charged wire on its charged axis");
                            helper.assertTrue(helper.getBlockState(redNorthPos).getValue(RedstoneWireBlock.SOUTH).isConnected(),
                                    "redstone wire should connect to the layered redstone axis");
                            helper.assertTrue(helper.getBlockState(chargedEastPos).getValue(RedstoneWireBlock.WEST).isConnected(),
                                    "charged wire should connect to the layered charged axis; state: "
                                            + helper.getBlockState(chargedEastPos));
                            BlockState redPoweredState = helper.getBlockState(layeredPos);
                            helper.assertTrue(redPoweredState.getValue(LayeredDustWireBlock.REDSTONE_POWER) > 0,
                                    "the redstone channel should carry power through the layered wire");
                            helper.assertTrue(redPoweredState.getValue(LayeredDustWireBlock.CHARGED_POWER) == 0,
                                    "vanilla redstone must not power the charged channel");
                            helper.assertTrue(helper.getBlockState(redSouthPos).getValue(RedstoneWireBlock.POWER) > 0,
                                    "the redstone channel should power its output wire");
                            helper.assertTrue(helper.getBlockState(chargedEastPos).getValue(RedstoneWireBlock.POWER) == 0
                                            && helper.getBlockState(chargedWestPos).getValue(RedstoneWireBlock.POWER) == 0,
                                    "vanilla redstone must leave both charged wires unpowered");

                            helper.setBlock(redSourcePos, Blocks.AIR);
                            helper.setBlock(chargedSourcePos, ModBlocks.CHARGED_GLOWSTONE_BLOCK.get());
                            helper.runAfterDelay(2, () -> {
                                BlockState chargedPoweredState = helper.getBlockState(layeredPos);
                                helper.assertTrue(chargedPoweredState.getValue(
                                                LayeredDustWireBlock.CHARGED_POWER) > 0,
                                        "the charged channel should carry power through the layered wire");
                                helper.assertTrue(chargedPoweredState.getValue(
                                                LayeredDustWireBlock.REDSTONE_POWER) == 0,
                                        "charged glowstone must not power the redstone channel");
                                helper.assertTrue(helper.getBlockState(chargedWestPos)
                                                .getValue(RedstoneWireBlock.POWER) > 0,
                                        "the charged channel should power its output wire");
                                helper.assertTrue(helper.getBlockState(redNorthPos)
                                                .getValue(RedstoneWireBlock.POWER) == 0
                                                && helper.getBlockState(redSouthPos)
                                                .getValue(RedstoneWireBlock.POWER) == 0,
                                        "charged glowstone must leave both vanilla redstone wires unpowered");

                                helper.setBlock(redSourcePos, Blocks.REDSTONE_BLOCK);
                                helper.runAfterDelay(2, () -> {
                                    BlockState bothPoweredState = helper.getBlockState(layeredPos);
                                    helper.assertTrue(bothPoweredState.getValue(
                                                    LayeredDustWireBlock.REDSTONE_POWER) > 0
                                                    && bothPoweredState.getValue(
                                                    LayeredDustWireBlock.CHARGED_POWER) > 0,
                                            "both layered channels should retain their own signal simultaneously");

                                    BlockPos reverseLayeredPos = new BlockPos(7, 1, 7);
                                    helper.setBlock(reverseLayeredPos.below(), Blocks.STONE);
                                    helper.setBlock(reverseLayeredPos.east().below(), Blocks.STONE);
                                    helper.setBlock(reverseLayeredPos.west().below(), Blocks.STONE);
                                    helper.setBlock(reverseLayeredPos.east(), ModBlocks.CHARGED_GLOWSTONE_WIRE.get());
                                    helper.setBlock(reverseLayeredPos.west(), ModBlocks.CHARGED_GLOWSTONE_WIRE.get());
                                    helper.setBlock(reverseLayeredPos, ModBlocks.CHARGED_GLOWSTONE_WIRE.get());
                                    ItemStack redstoneDust = new ItemStack(Items.REDSTONE);
                                    player.setItemInHand(InteractionHand.MAIN_HAND, redstoneDust);
                                    BlockPos absoluteReversePos = helper.absolutePos(reverseLayeredPos);
                                    BlockHitResult reverseHit = new BlockHitResult(Vec3.atCenterOf(absoluteReversePos),
                                            Direction.UP, absoluteReversePos, false);
                                    InteractionResult reverseResult = helper.getBlockState(reverseLayeredPos).useItemOn(
                                            redstoneDust, helper.getLevel(), player, InteractionHand.MAIN_HAND, reverseHit);
                                    BlockState reverseState = helper.getBlockState(reverseLayeredPos);
                                    helper.assertTrue(reverseResult == InteractionResult.SUCCESS && redstoneDust.isEmpty(),
                                            "placing redstone dust on charged wire should consume one redstone dust");
                                    helper.assertTrue(reverseState.is(ModBlocks.LAYERED_DUST_WIRE.get())
                                                    && LayeredDustWireBlock.channelAxis(reverseState, false) == Direction.Axis.Z
                                                    && LayeredDustWireBlock.channelAxis(reverseState, true) == Direction.Axis.X,
                                            "redstone layered onto charged wire should receive the perpendicular axis");
                                    helper.succeed();
                                });
                            });
                        });
                    }
                }, testData);
        event.registerTest(Identifier.fromNamespaceAndPath("daffodil", "charged_glowstone_torch_placement"),
                data -> new FunctionGameTestInstance(BuiltinTestFunctions.ALWAYS_PASS, data) {
                    @Override
                    public void run(GameTestHelper helper) {
                        BlockPos floorPos = new BlockPos(4, 1, 4);
                        BlockPos torchPos = floorPos.above();
                        helper.setBlock(floorPos, Blocks.STONE);
                        for (Direction direction : Direction.Plane.HORIZONTAL) {
                            helper.setBlock(torchPos.relative(direction), Blocks.STONE);
                        }

                        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
                        player.setYRot(0.0F);
                        player.setXRot(0.0F);
                        ItemStack torchStack = new ItemStack(ModItems.CHARGED_GLOWSTONE_TORCH.get());
                        player.setItemInHand(InteractionHand.MAIN_HAND, torchStack);
                        BlockPos absoluteFloorPos = helper.absolutePos(floorPos);
                        BlockHitResult topHit = new BlockHitResult(
                                new Vec3(absoluteFloorPos.getX() + 0.5, absoluteFloorPos.getY() + 1.0,
                                        absoluteFloorPos.getZ() + 0.5),
                                Direction.UP, absoluteFloorPos, false);
                        InteractionResult result = ModItems.CHARGED_GLOWSTONE_TORCH.get().useOn(
                                new UseOnContext(player, InteractionHand.MAIN_HAND, topHit));

                        helper.assertTrue(result.consumesAction(), "charged torch top placement returned " + result);
                        helper.assertTrue(helper.getBlockState(torchPos).is(ModBlocks.CHARGED_GLOWSTONE_TORCH.get()),
                                "top-face placement should use the upright charged torch despite adjacent blocks");
                        helper.succeed();
                    }
                }, testData);
        event.registerTest(Identifier.fromNamespaceAndPath("daffodil", "charged_glowstone_wire_cross_connection"),
                data -> new FunctionGameTestInstance(BuiltinTestFunctions.ALWAYS_PASS, data) {
                    @Override
                    public void run(GameTestHelper helper) {
                        BlockPos chargedPos = new BlockPos(4, 1, 4);
                        BlockPos chargedSouthPos = chargedPos.south();
                        BlockPos vanillaPos = chargedPos.east();
                        BlockPos vanillaEastPos = vanillaPos.east();
                        BlockPos vanillaSourcePos = vanillaEastPos.east();
                        BlockPos chargedSourcePos = chargedPos.north();

                        for (BlockPos floorPos : List.of(chargedPos, chargedSouthPos, vanillaPos,
                                vanillaEastPos, vanillaSourcePos, chargedSourcePos)) {
                            helper.setBlock(floorPos.below(), Blocks.STONE);
                        }

                        helper.setBlock(chargedPos, ModBlocks.CHARGED_GLOWSTONE_WIRE.get());
                        helper.setBlock(chargedSouthPos, ModBlocks.CHARGED_GLOWSTONE_WIRE.get());
                        helper.setBlock(vanillaPos, Blocks.REDSTONE_WIRE);
                        helper.setBlock(vanillaEastPos, Blocks.REDSTONE_WIRE);

                        BlockState chargedState = helper.getBlockState(chargedPos);
                        BlockState vanillaState = helper.getBlockState(vanillaPos);
                        helper.assertTrue(chargedState.getValue(RedstoneWireBlock.EAST) == RedstoneSide.SIDE,
                                "charged wire should show a connection toward adjacent vanilla wire");
                        helper.assertTrue(chargedState.getValue(RedstoneWireBlock.WEST) == RedstoneSide.NONE,
                                "the charged wire should not add an opposite arm when its perpendicular line connects");
                        helper.assertTrue(vanillaState.getValue(RedstoneWireBlock.WEST).isConnected(),
                                "vanilla wire should show a connection toward adjacent charged wire");

                        helper.setBlock(vanillaSourcePos, Blocks.REDSTONE_BLOCK);
                        helper.runAfterDelay(2, () -> {
                            helper.assertTrue(helper.getBlockState(vanillaEastPos).getValue(RedstoneWireBlock.POWER) > 0,
                                    "vanilla source should power its own wire line");
                            helper.assertTrue(helper.getBlockState(chargedPos).getValue(RedstoneWireBlock.POWER) == 0
                                            && helper.getBlockState(chargedSouthPos).getValue(RedstoneWireBlock.POWER) == 0,
                                    "vanilla redstone power must not enter the charged wire line");

                            helper.setBlock(vanillaSourcePos, Blocks.AIR);
                            helper.setBlock(chargedSourcePos, ModBlocks.CHARGED_GLOWSTONE_BLOCK.get());
                            helper.runAfterDelay(2, () -> {
                                helper.assertTrue(helper.getBlockState(chargedPos).getValue(RedstoneWireBlock.POWER) > 0,
                                        "charged glowstone source should power its own wire line");
                                helper.assertTrue(helper.getBlockState(vanillaPos).getValue(RedstoneWireBlock.POWER) == 0
                                                && helper.getBlockState(vanillaEastPos).getValue(RedstoneWireBlock.POWER) == 0,
                                        "charged glowstone power must not enter the vanilla redstone line");
                                helper.succeed();
                            });
                        });
                    }
                }, testData);
        event.registerTest(Identifier.fromNamespaceAndPath("daffodil", "charged_glowstone_wire_stair_connection"),
                data -> new FunctionGameTestInstance(BuiltinTestFunctions.ALWAYS_PASS, data) {
                    @Override
                    public void run(GameTestHelper helper) {
                        BlockPos chargedRaisedPos = new BlockPos(2, 2, 5);
                        BlockPos vanillaRaisedPos = new BlockPos(7, 2, 5);
                        BlockPos chargedCenter = chargedRaisedPos.below();
                        BlockPos vanillaCenter = vanillaRaisedPos.below();
                        helper.setBlock(chargedCenter, Blocks.STONE);
                        helper.setBlock(vanillaCenter, Blocks.STONE);

                        for (Direction direction : Direction.Plane.HORIZONTAL) {
                            BlockPos chargedLowerPos = chargedCenter.relative(direction);
                            BlockPos vanillaLowerPos = vanillaCenter.relative(direction);
                            helper.setBlock(chargedLowerPos.below(), Blocks.STONE);
                            helper.setBlock(vanillaLowerPos.below(), Blocks.STONE);
                            boolean chargedLower = direction == Direction.SOUTH || direction == Direction.WEST;
                            helper.setBlock(chargedLowerPos, chargedLower
                                    ? ModBlocks.CHARGED_GLOWSTONE_WIRE.get() : Blocks.REDSTONE_WIRE);
                            helper.setBlock(vanillaLowerPos, chargedLower
                                    ? Blocks.REDSTONE_WIRE : ModBlocks.CHARGED_GLOWSTONE_WIRE.get());
                        }

                        helper.setBlock(chargedRaisedPos, ModBlocks.CHARGED_GLOWSTONE_WIRE.get());
                        helper.setBlock(vanillaRaisedPos, Blocks.REDSTONE_WIRE);
                        for (Direction direction : Direction.Plane.HORIZONTAL) {
                            BlockState chargedLowerState = helper.getBlockState(chargedCenter.relative(direction));
                            BlockState vanillaLowerState = helper.getBlockState(vanillaCenter.relative(direction));
                            helper.assertTrue(chargedLowerState.getValue(RedstoneWireBlock.PROPERTY_BY_DIRECTION
                                            .get(direction.getOpposite())) == RedstoneSide.UP,
                                    "lower wire should climb to the raised charged wire from " + direction);
                            helper.assertTrue(vanillaLowerState.getValue(RedstoneWireBlock.PROPERTY_BY_DIRECTION
                                            .get(direction.getOpposite())) == RedstoneSide.UP,
                                    "lower wire should climb to the raised vanilla wire from " + direction);
                            helper.assertTrue(helper.getBlockState(chargedRaisedPos)
                                            .getValue(RedstoneWireBlock.PROPERTY_BY_DIRECTION.get(direction)).isConnected(),
                                    "raised charged wire should connect to the lower arm from " + direction);
                            helper.assertTrue(helper.getBlockState(vanillaRaisedPos)
                                            .getValue(RedstoneWireBlock.PROPERTY_BY_DIRECTION.get(direction)).isConnected(),
                                    "raised vanilla wire should connect to the lower arm from " + direction);
                        }

                        BlockPos vanillaSourcePos = chargedCenter.north().north();
                        helper.setBlock(vanillaSourcePos, Blocks.REDSTONE_BLOCK);
                        helper.runAfterDelay(2, () -> {
                            helper.assertTrue(helper.getBlockState(chargedCenter.north())
                                            .getValue(RedstoneWireBlock.POWER) > 0,
                                    "vanilla source should power its lower vanilla wire");
                            helper.assertTrue(helper.getBlockState(chargedRaisedPos)
                                            .getValue(RedstoneWireBlock.POWER) == 0,
                                    "vanilla wire power must not cross the visual stair connection");

                            helper.setBlock(vanillaSourcePos, Blocks.AIR);
                            helper.setBlock(chargedRaisedPos.north(), ModBlocks.CHARGED_GLOWSTONE_BLOCK.get());
                            helper.runAfterDelay(2, () -> {
                                helper.assertTrue(helper.getBlockState(chargedRaisedPos)
                                                .getValue(RedstoneWireBlock.POWER) > 0,
                                        "charged source should power its raised charged wire");
                                helper.assertTrue(helper.getBlockState(vanillaCenter.north())
                                                .getValue(RedstoneWireBlock.POWER) == 0
                                                && helper.getBlockState(vanillaCenter.east())
                                                .getValue(RedstoneWireBlock.POWER) == 0,
                                        "charged wire power must not cross the visual stair connection");
                                helper.succeed();
                            });
                        });
                    }
                }, testData);
    }

    private static void assertCraftingRecipes(GameTestHelper helper) {
        TagKey<Item> redstoneIngredients = TagKey.create(
                Registries.ITEM, Identifier.fromNamespaceAndPath("daffodil", "redstone_ingredients"));
        helper.assertTrue(new ItemStack(Items.REDSTONE).is(redstoneIngredients)
                        && new ItemStack(ModItems.CHARGED_GLOWSTONE_DUST.get()).is(redstoneIngredients),
                "the redstone ingredient tag should include vanilla Redstone and Charged Glowstone Dust");
        assertRecipeAcceptsEitherDust(helper, "dropper", Items.DROPPER, 1, List.of(
                new ItemStack(Items.COBBLESTONE), new ItemStack(Items.COBBLESTONE), new ItemStack(Items.COBBLESTONE),
                new ItemStack(Items.COBBLESTONE), ItemStack.EMPTY, new ItemStack(Items.COBBLESTONE),
                new ItemStack(Items.COBBLESTONE), new ItemStack(Items.REDSTONE), new ItemStack(Items.COBBLESTONE)));
        assertRecipeAcceptsEitherDust(helper, "target", Items.TARGET, 1, List.of(
                ItemStack.EMPTY, new ItemStack(Items.REDSTONE), ItemStack.EMPTY,
                new ItemStack(Items.REDSTONE), new ItemStack(Items.HAY_BLOCK), new ItemStack(Items.REDSTONE),
                ItemStack.EMPTY, new ItemStack(Items.REDSTONE), ItemStack.EMPTY));
        assertRecipeAcceptsEitherDust(helper, "dispenser", Items.DISPENSER, 1, List.of(
                new ItemStack(Items.COBBLESTONE), new ItemStack(Items.COBBLESTONE), new ItemStack(Items.COBBLESTONE),
                new ItemStack(Items.COBBLESTONE), new ItemStack(Items.BOW), new ItemStack(Items.COBBLESTONE),
                new ItemStack(Items.COBBLESTONE), new ItemStack(Items.REDSTONE), new ItemStack(Items.COBBLESTONE)));
        assertRecipeAcceptsEitherDust(helper, "note block", Items.NOTE_BLOCK, 1, List.of(
                new ItemStack(Items.OAK_PLANKS), new ItemStack(Items.OAK_PLANKS), new ItemStack(Items.OAK_PLANKS),
                new ItemStack(Items.OAK_PLANKS), new ItemStack(Items.REDSTONE), new ItemStack(Items.OAK_PLANKS),
                new ItemStack(Items.OAK_PLANKS), new ItemStack(Items.OAK_PLANKS), new ItemStack(Items.OAK_PLANKS)));
        assertRecipeAcceptsEitherDust(helper, "observer", Items.OBSERVER, 1, List.of(
                new ItemStack(Items.COBBLESTONE), new ItemStack(Items.COBBLESTONE), new ItemStack(Items.COBBLESTONE),
                new ItemStack(Items.REDSTONE), new ItemStack(Items.REDSTONE), new ItemStack(Items.QUARTZ),
                new ItemStack(Items.COBBLESTONE), new ItemStack(Items.COBBLESTONE), new ItemStack(Items.COBBLESTONE)));
        assertRecipeAcceptsEitherDust(helper, "piston", Items.PISTON, 1, List.of(
                new ItemStack(Items.OAK_PLANKS), new ItemStack(Items.OAK_PLANKS), new ItemStack(Items.OAK_PLANKS),
                new ItemStack(Items.COBBLESTONE), new ItemStack(Items.IRON_INGOT), new ItemStack(Items.COBBLESTONE),
                new ItemStack(Items.COBBLESTONE), new ItemStack(Items.REDSTONE), new ItemStack(Items.COBBLESTONE)));

        String[] copperBlockIds = {
                "copper_block", "exposed_copper", "weathered_copper", "oxidized_copper",
                "waxed_copper_block", "waxed_exposed_copper", "waxed_weathered_copper", "waxed_oxidized_copper"
        };
        String[] copperBulbIds = {
                "copper_bulb", "exposed_copper_bulb", "weathered_copper_bulb", "oxidized_copper_bulb",
                "waxed_copper_bulb", "waxed_exposed_copper_bulb", "waxed_weathered_copper_bulb",
                "waxed_oxidized_copper_bulb"
        };
        String[] bulbNames = {
                "copper bulb", "exposed copper bulb", "weathered copper bulb", "oxidized copper bulb",
                "waxed copper bulb", "waxed exposed copper bulb", "waxed weathered copper bulb",
                "waxed oxidized copper bulb"
        };
        for (int i = 0; i < copperBlockIds.length; i++) {
            Item copperBlock = BuiltInRegistries.ITEM.getValue(Identifier.withDefaultNamespace(copperBlockIds[i]));
            Item copperBulb = BuiltInRegistries.ITEM.getValue(Identifier.withDefaultNamespace(copperBulbIds[i]));
            assertRecipeAcceptsEitherDust(helper, bulbNames[i], copperBulb, 4, List.of(
                    ItemStack.EMPTY, new ItemStack(copperBlock), ItemStack.EMPTY,
                    new ItemStack(copperBlock), new ItemStack(Items.BLAZE_ROD), new ItemStack(copperBlock),
                    ItemStack.EMPTY, new ItemStack(Items.REDSTONE), ItemStack.EMPTY));
        }

        CraftingInput unpackInput = CraftingInput.of(1, 1,
                List.of(new ItemStack(ModItems.CHARGED_GLOWSTONE_BLOCK_ITEM.get())));
        Optional<RecipeHolder<CraftingRecipe>> unpackRecipe = helper.getLevel().recipeAccess()
                .getRecipeFor(RecipeType.CRAFTING, unpackInput, helper.getLevel());
        ItemStack unpackedDust = unpackRecipe.map(holder -> holder.value().assemble(unpackInput)).orElse(ItemStack.EMPTY);
        helper.assertTrue(unpackedDust.is(ModItems.CHARGED_GLOWSTONE_DUST.get()) && unpackedDust.getCount() == 9,
                "one Charged Glowstone Block should craft into nine Charged Glowstone Dust");
    }

    private static void assertRecipeAcceptsEitherDust(
            GameTestHelper helper, String recipeName, Item expected, int expectedCount, List<ItemStack> redstoneGrid) {
        List<ItemStack> chargedDustGrid = redstoneGrid.stream()
                .map(stack -> stack.is(Items.REDSTONE)
                        ? new ItemStack(ModItems.CHARGED_GLOWSTONE_DUST.get())
                        : stack)
                .toList();
        int redstoneCount = (int) redstoneGrid.stream().filter(stack -> stack.is(Items.REDSTONE)).count();
        long chargedDustCount = chargedDustGrid.stream()
                .filter(stack -> stack.is(ModItems.CHARGED_GLOWSTONE_DUST.get()))
                .count();
        helper.assertTrue(chargedDustCount == redstoneCount,
                recipeName + " test input should replace every redstone with Charged Glowstone Dust");
        Optional<RecipeHolder<CraftingRecipe>> vanillaRecipe = findCraftingRecipe(helper, redstoneGrid);
        Optional<RecipeHolder<CraftingRecipe>> chargedDustRecipe = findCraftingRecipe(helper, chargedDustGrid);
        String vanillaRecipeId = vanillaRecipe.map(recipe -> recipe.id().toString()).orElse("missing");
        String chargedDustRecipeId = chargedDustRecipe.map(recipe -> recipe.id().toString()).orElse("missing");
        helper.assertTrue(vanillaRecipe.isPresent() && chargedDustRecipe.isPresent()
                        && vanillaRecipe.get().id().equals(chargedDustRecipe.get().id()),
                recipeName + " should use one vanilla recipe for redstone and Charged Glowstone Dust; found "
                        + vanillaRecipeId + " and " + chargedDustRecipeId);
        assertCraftingOutput(helper, recipeName + " should accept Charged Glowstone Dust", expected, expectedCount,
                chargedDustGrid);
        assertCraftingOutput(helper, recipeName + " should still accept redstone", expected, expectedCount, redstoneGrid);
    }

    private static Optional<RecipeHolder<CraftingRecipe>> findCraftingRecipe(
            GameTestHelper helper, List<ItemStack> grid) {
        CraftingInput input = CraftingInput.of(3, 3, grid);
        return helper.getLevel().recipeAccess().getRecipeFor(RecipeType.CRAFTING, input, helper.getLevel());
    }

    private static void assertCraftingOutput(
            GameTestHelper helper, String description, Item expected, int expectedCount, List<ItemStack> grid) {
        CraftingInput input = CraftingInput.of(3, 3, grid);
        Optional<RecipeHolder<CraftingRecipe>> recipe = helper.getLevel().recipeAccess()
                .getRecipeFor(RecipeType.CRAFTING, input, helper.getLevel());
        ItemStack result = recipe.map(holder -> holder.value().assemble(input)).orElse(ItemStack.EMPTY);
        helper.assertTrue(result.is(expected) && result.getCount() == expectedCount,
                description + "; expected " + expected + " x" + expectedCount + ", got " + result);
    }
}