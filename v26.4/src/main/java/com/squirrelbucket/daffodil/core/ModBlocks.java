package com.squirrelbucket.daffodil.core;

import com.squirrelbucket.daffodil.client.CustomDyeColors;
import com.squirrelbucket.daffodil.core.customBlocks.*;
import com.squirrelbucket.daffodil.core.plum.PlumSaplingBlock;
import com.squirrelbucket.daffodil.core.plum.PlumCeilingHangingSignBlock;
import com.squirrelbucket.daffodil.core.plum.PlumStandingSignBlock;
import com.squirrelbucket.daffodil.core.plum.PlumWallHangingSignBlock;
import com.squirrelbucket.daffodil.core.plum.PlumWallSignBlock;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.DyeColor;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.Optional;

public class ModBlocks {
    public static final String MODID = "daffodil";

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, MODID);

    public static final DeferredHolder<Block, Block> PLUM_LEAVES = BLOCKS.register("plum_leaves",
            () -> new LeavesBlock(Optional.empty(), blockProperties("plum_leaves", BlockBehaviour.Properties.ofFullCopy(Blocks.AZALEA_LEAVES))));
    public static final DeferredHolder<Block, Block> FLOWERING_PLUM_LEAVES = BLOCKS.register("flowering_plum_leaves",
            () -> new LeavesBlock(Optional.empty(), blockProperties("flowering_plum_leaves", BlockBehaviour.Properties.ofFullCopy(Blocks.FLOWERING_AZALEA_LEAVES))));
    public static final DeferredHolder<Block, Block> PLUM_SAPLING = BLOCKS.register("plum_sapling",
            () -> new PlumSaplingBlock(blockProperties("plum_sapling", BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING))));
    public static final DeferredHolder<Block, Block> PLUM_PLANKS = BLOCKS.register("plum_planks",
            () -> new Block(blockProperties("plum_planks", BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS))));
    public static final DeferredHolder<Block, Block> PLUM_LOG = BLOCKS.register("plum_log",
            () -> new RotatedPillarBlock(blockProperties("plum_log", BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG))));
    public static final DeferredHolder<Block, Block> STRIPPED_PLUM_LOG = BLOCKS.register("stripped_plum_log",
            () -> new RotatedPillarBlock(blockProperties("stripped_plum_log", BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG))));
    public static final DeferredHolder<Block, Block> PLUM_WOOD = BLOCKS.register("plum_wood",
            () -> new RotatedPillarBlock(blockProperties("plum_wood", BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD))));
    public static final DeferredHolder<Block, Block> STRIPPED_PLUM_WOOD = BLOCKS.register("stripped_plum_wood",
            () -> new RotatedPillarBlock(blockProperties("stripped_plum_wood", BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_WOOD))));

    public static final DeferredHolder<Block, Block> PLUM_STAIRS = BLOCKS.register("plum_stairs",
            () -> new StairBlock(PLUM_PLANKS.get().defaultBlockState(), blockProperties("plum_stairs", BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS))));
    public static final DeferredHolder<Block, Block> PLUM_SLAB = BLOCKS.register("plum_slab",
            () -> new SlabBlock(blockProperties("plum_slab", BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB))));

    public static final DeferredHolder<Block, Block> PLUM_TRAPDOOR = BLOCKS.register("plum_trapdoor",
            () -> new TrapDoorBlock(ModWoodTypes.PLUM_BLOCK_SET_TYPE, blockProperties("plum_trapdoor", BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR))));
    public static final DeferredHolder<Block, Block> PLUM_BUTTON = BLOCKS.register("plum_button",
            () -> new ButtonBlock(ModWoodTypes.PLUM_BLOCK_SET_TYPE, 30, blockProperties("plum_button", BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON))));
    public static final DeferredHolder<Block, Block> PLUM_PRESSURE_PLATE = BLOCKS.register("plum_pressure_plate",
            () -> new PressurePlateBlock(ModWoodTypes.PLUM_BLOCK_SET_TYPE, blockProperties("plum_pressure_plate", BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PRESSURE_PLATE))));
    public static final DeferredHolder<Block, Block> PLUM_DOOR = BLOCKS.register("plum_door",
            () -> new DoorBlock(ModWoodTypes.PLUM_BLOCK_SET_TYPE, blockProperties("plum_door", BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR))));
    public static final DeferredHolder<Block, Block> PLUM_FENCE = BLOCKS.register("plum_fence",
            () -> new FenceBlock(blockProperties("plum_fence", BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE))));
    public static final DeferredHolder<Block, Block> PLUM_FENCE_GATE = BLOCKS.register("plum_fence_gate",
            () -> new FenceGateBlock(ModWoodTypes.PLUM_WOOD_TYPE, blockProperties("plum_fence_gate", BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE))));

    public static final DeferredHolder<Block, Block> PLUM_SIGN = BLOCKS.register("plum_sign",
            () -> new PlumStandingSignBlock(blockProperties("plum_sign", BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN)), ModWoodTypes.PLUM_WOOD_TYPE));
    public static final DeferredHolder<Block, Block> PLUM_WALL_SIGN = BLOCKS.register("plum_wall_sign",
            () -> new PlumWallSignBlock(blockProperties("plum_wall_sign", BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN)), ModWoodTypes.PLUM_WOOD_TYPE));
    public static final DeferredHolder<Block, Block> PLUM_HANGING_SIGN = BLOCKS.register("plum_hanging_sign",
            () -> new PlumCeilingHangingSignBlock(blockProperties("plum_hanging_sign", BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN)), ModWoodTypes.PLUM_WOOD_TYPE));
    public static final DeferredHolder<Block, Block> PLUM_WALL_HANGING_SIGN = BLOCKS.register("plum_wall_hanging_sign",
            () -> new PlumWallHangingSignBlock(blockProperties("plum_wall_hanging_sign", BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN)), ModWoodTypes.PLUM_WOOD_TYPE));

    public static final DeferredHolder<Block, Block> DAFFODIL_BLOCK = BLOCKS.register("daffodil_flower",
            () -> new SelfDroppingFlowerBlock(MobEffects.NAUSEA, 5.0F, blockProperties("daffodil_flower", BlockBehaviour.Properties.ofFullCopy(Blocks.POPPY))));
    public static final DeferredHolder<Block, Block> HIBISCUS_BLOCK = BLOCKS.register("hibiscus_flower",
            () -> new HibiscusFlowerBlock(MobEffects.REGENERATION, 5.0F, blockProperties("hibiscus_flower", BlockBehaviour.Properties.ofFullCopy(Blocks.POPPY))
                    .lightLevel(blockState -> 7)));

    public static final DeferredHolder<Block, Block> GOJI_BERRY_BUSH =
            BLOCKS.register("goji_berry_bush", () ->
                    new customBerryBushBlock(
                            blockProperties("goji_berry_bush", BlockBehaviour.Properties.ofFullCopy(Blocks.SWEET_BERRY_BUSH)),
                            ModItems.GOJI_BERRIES::get
                    )
            );

    public static final DeferredHolder<Block, Block> DAFFODIL_WOOL_BLOCK = BLOCKS.register("daffodil_wool",
            () -> new Block(blockProperties("daffodil_wool", BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> PLUM_WOOL_BLOCK = BLOCKS.register("plum_wool",
            () -> new Block(blockProperties("plum_wool", BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> BURGUNDY_WOOL_BLOCK = BLOCKS.register("burgundy_wool",
            () -> new Block(blockProperties("burgundy_wool", BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> SCARLET_WOOL_BLOCK = BLOCKS.register("scarlet_wool",
            () -> new Block(blockProperties("scarlet_wool", BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> MINT_GREEN_WOOL_BLOCK = BLOCKS.register("mint_green_wool",
            () -> new Block(blockProperties("mint_green_wool", BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> CORAL_WOOL_BLOCK = BLOCKS.register("coral_wool",
            () -> new Block(blockProperties("coral_wool", BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.WHITE)))));

    public static final DeferredHolder<Block, Block> DAFFODIL_WOOL_SLAB = BLOCKS.register("daffodil_wool_slab",
            () -> new SlabBlock(blockProperties("daffodil_wool_slab", BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> BURGUNDY_WOOL_SLAB = BLOCKS.register("burgundy_wool_slab",
            () -> new SlabBlock(blockProperties("burgundy_wool_slab", BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> SCARLET_WOOL_SLAB = BLOCKS.register("scarlet_wool_slab",
            () -> new SlabBlock(blockProperties("scarlet_wool_slab", BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> PLUM_WOOL_SLAB = BLOCKS.register("plum_wool_slab",
            () -> new SlabBlock(blockProperties("plum_wool_slab", BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> MINT_GREEN_WOOL_SLAB = BLOCKS.register("mint_green_wool_slab",
            () -> new SlabBlock(blockProperties("mint_green_wool_slab", BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> CORAL_WOOL_SLAB = BLOCKS.register("coral_wool_slab",
            () -> new SlabBlock(blockProperties("coral_wool_slab", BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.WHITE)))));

    public static final DeferredHolder<Block, Block> DAFFODIL_WOOL_STAIRS = BLOCKS.register("daffodil_wool_stairs",
            () -> new StairBlock(DAFFODIL_WOOL_BLOCK.get().defaultBlockState(), blockProperties("daffodil_wool_stairs", BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> BURGUNDY_WOOL_STAIRS = BLOCKS.register("burgundy_wool_stairs",
            () -> new StairBlock(BURGUNDY_WOOL_BLOCK.get().defaultBlockState(), blockProperties("burgundy_wool_stairs", BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> SCARLET_WOOL_STAIRS = BLOCKS.register("scarlet_wool_stairs",
            () -> new StairBlock(SCARLET_WOOL_BLOCK.get().defaultBlockState(), blockProperties("scarlet_wool_stairs", BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> PLUM_WOOL_STAIRS = BLOCKS.register("plum_wool_stairs",
            () -> new StairBlock(PLUM_WOOL_BLOCK.get().defaultBlockState(), blockProperties("plum_wool_stairs", BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> MINT_GREEN_WOOL_STAIRS = BLOCKS.register("mint_green_wool_stairs",
            () -> new StairBlock(MINT_GREEN_WOOL_BLOCK.get().defaultBlockState(), blockProperties("mint_green_wool_stairs", BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> CORAL_WOOL_STAIRS = BLOCKS.register("coral_wool_stairs",
            () -> new StairBlock(CORAL_WOOL_BLOCK.get().defaultBlockState(), blockProperties("coral_wool_stairs", BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.WHITE)))));

    public static final DeferredHolder<Block, Block> DAFFODIL_STAINED_GLASS = BLOCKS.register("daffodil_stained_glass",
            () -> new Block(blockProperties("daffodil_stained_glass", BlockBehaviour.Properties.ofFullCopy(Blocks.STAINED_GLASS.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> BURGUNDY_STAINED_GLASS = BLOCKS.register("burgundy_stained_glass",
            () -> new Block(blockProperties("burgundy_stained_glass", BlockBehaviour.Properties.ofFullCopy(Blocks.STAINED_GLASS.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> SCARLET_STAINED_GLASS = BLOCKS.register("scarlet_stained_glass",
            () -> new Block(blockProperties("scarlet_stained_glass", BlockBehaviour.Properties.ofFullCopy(Blocks.STAINED_GLASS.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> PLUM_STAINED_GLASS = BLOCKS.register("plum_stained_glass",
            () -> new Block(blockProperties("plum_stained_glass", BlockBehaviour.Properties.ofFullCopy(Blocks.STAINED_GLASS.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> MINT_GREEN_STAINED_GLASS = BLOCKS.register("mint_green_stained_glass",
            () -> new Block(blockProperties("mint_green_stained_glass", BlockBehaviour.Properties.ofFullCopy(Blocks.STAINED_GLASS.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> CORAL_STAINED_GLASS = BLOCKS.register("coral_stained_glass",
            () -> new Block(blockProperties("coral_stained_glass", BlockBehaviour.Properties.ofFullCopy(Blocks.STAINED_GLASS.pick(DyeColor.WHITE)))));

    public static final DeferredHolder<Block, Block> DAFFODIL_STAINED_GLASS_PANE = BLOCKS.register("daffodil_stained_glass_pane",
            () -> new StainedGlassPaneBlock(DyeColor.WHITE, blockProperties("daffodil_stained_glass_pane", BlockBehaviour.Properties.ofFullCopy(Blocks.STAINED_GLASS_PANE.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> BURGUNDY_STAINED_GLASS_PANE = BLOCKS.register("burgundy_stained_glass_pane",
            () -> new StainedGlassPaneBlock(DyeColor.WHITE, blockProperties("burgundy_stained_glass_pane", BlockBehaviour.Properties.ofFullCopy(Blocks.STAINED_GLASS_PANE.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> SCARLET_STAINED_GLASS_PANE = BLOCKS.register("scarlet_stained_glass_pane",
            () -> new StainedGlassPaneBlock(DyeColor.WHITE, blockProperties("scarlet_stained_glass_pane", BlockBehaviour.Properties.ofFullCopy(Blocks.STAINED_GLASS_PANE.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> PLUM_STAINED_GLASS_PANE = BLOCKS.register("plum_stained_glass_pane",
            () -> new StainedGlassPaneBlock(DyeColor.WHITE, blockProperties("plum_stained_glass_pane", BlockBehaviour.Properties.ofFullCopy(Blocks.STAINED_GLASS_PANE.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> MINT_GREEN_STAINED_GLASS_PANE = BLOCKS.register("mint_green_stained_glass_pane",
            () -> new StainedGlassPaneBlock(DyeColor.WHITE, blockProperties("mint_green_stained_glass_pane", BlockBehaviour.Properties.ofFullCopy(Blocks.STAINED_GLASS_PANE.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> CORAL_STAINED_GLASS_PANE = BLOCKS.register("coral_stained_glass_pane",
            () -> new StainedGlassPaneBlock(DyeColor.WHITE, blockProperties("coral_stained_glass_pane", BlockBehaviour.Properties.ofFullCopy(Blocks.STAINED_GLASS_PANE.pick(DyeColor.WHITE)))));

    public static final DeferredHolder<Block, Block> DAFFODIL_CANDLE = BLOCKS.register("daffodil_candle",
            () -> new CandleBlock(blockProperties("daffodil_candle", BlockBehaviour.Properties.ofFullCopy(Blocks.CANDLE))));
    public static final DeferredHolder<Block, Block> BURGUNDY_CANDLE = BLOCKS.register("burgundy_candle",
            () -> new CandleBlock(blockProperties("burgundy_candle", BlockBehaviour.Properties.ofFullCopy(Blocks.CANDLE))));
    public static final DeferredHolder<Block, Block> SCARLET_CANDLE = BLOCKS.register("scarlet_candle",
            () -> new CandleBlock(blockProperties("scarlet_candle", BlockBehaviour.Properties.ofFullCopy(Blocks.CANDLE))));
    public static final DeferredHolder<Block, Block> PLUM_CANDLE = BLOCKS.register("plum_candle",
            () -> new CandleBlock(blockProperties("plum_candle", BlockBehaviour.Properties.ofFullCopy(Blocks.CANDLE))));
    public static final DeferredHolder<Block, Block> MINT_GREEN_CANDLE = BLOCKS.register("mint_green_candle",
            () -> new CandleBlock(blockProperties("mint_green_candle", BlockBehaviour.Properties.ofFullCopy(Blocks.CANDLE))));
    public static final DeferredHolder<Block, Block> CORAL_CANDLE = BLOCKS.register("coral_candle",
            () -> new CandleBlock(blockProperties("coral_candle", BlockBehaviour.Properties.ofFullCopy(Blocks.CANDLE))));

    public static final DeferredHolder<Block, Block> DAFFODIL_CANDLE_CAKE = BLOCKS.register("daffodil_candle_cake",
            () -> new CandleCakeBlock((CandleBlock) DAFFODIL_CANDLE.get(), blockProperties("daffodil_candle_cake", BlockBehaviour.Properties.ofFullCopy(Blocks.CANDLE_CAKE))));
    public static final DeferredHolder<Block, Block> BURGUNDY_CANDLE_CAKE = BLOCKS.register("burgundy_candle_cake",
            () -> new CandleCakeBlock((CandleBlock) BURGUNDY_CANDLE.get(), blockProperties("burgundy_candle_cake", BlockBehaviour.Properties.ofFullCopy(Blocks.CANDLE_CAKE))));
    public static final DeferredHolder<Block, Block> SCARLET_CANDLE_CAKE = BLOCKS.register("scarlet_candle_cake",
            () -> new CandleCakeBlock((CandleBlock) SCARLET_CANDLE.get(), blockProperties("scarlet_candle_cake", BlockBehaviour.Properties.ofFullCopy(Blocks.CANDLE_CAKE))));
    public static final DeferredHolder<Block, Block> PLUM_CANDLE_CAKE = BLOCKS.register("plum_candle_cake",
            () -> new CandleCakeBlock((CandleBlock) PLUM_CANDLE.get(), blockProperties("plum_candle_cake", BlockBehaviour.Properties.ofFullCopy(Blocks.CANDLE_CAKE))));
    public static final DeferredHolder<Block, Block> MINT_GREEN_CANDLE_CAKE = BLOCKS.register("mint_green_candle_cake",
            () -> new CandleCakeBlock((CandleBlock) MINT_GREEN_CANDLE.get(), blockProperties("mint_green_candle_cake", BlockBehaviour.Properties.ofFullCopy(Blocks.CANDLE_CAKE))));
    public static final DeferredHolder<Block, Block> CORAL_CANDLE_CAKE = BLOCKS.register("coral_candle_cake",
            () -> new CandleCakeBlock((CandleBlock) CORAL_CANDLE.get(), blockProperties("coral_candle_cake", BlockBehaviour.Properties.ofFullCopy(Blocks.CANDLE_CAKE))));

    public static final DeferredHolder<Block, Block> DAFFODIL_SHULKER_BOX = BLOCKS.register("daffodil_shulker_box",
            () -> new CustomShulkerBoxBlock(CustomDyeColors.DAFFODIL.getVanillaCarrier(), blockProperties("daffodil_shulker_box", BlockBehaviour.Properties.ofFullCopy(Blocks.SHULKER_BOX))));
    public static final DeferredHolder<Block, Block> BURGUNDY_SHULKER_BOX = BLOCKS.register("burgundy_shulker_box",
            () -> new CustomShulkerBoxBlock(CustomDyeColors.BURGUNDY.getVanillaCarrier(), blockProperties("burgundy_shulker_box", BlockBehaviour.Properties.ofFullCopy(Blocks.SHULKER_BOX))));
    public static final DeferredHolder<Block, Block> SCARLET_SHULKER_BOX = BLOCKS.register("scarlet_shulker_box",
            () -> new CustomShulkerBoxBlock(CustomDyeColors.SCARLET.getVanillaCarrier(), blockProperties("scarlet_shulker_box", BlockBehaviour.Properties.ofFullCopy(Blocks.SHULKER_BOX))));
    public static final DeferredHolder<Block, Block> PLUM_SHULKER_BOX = BLOCKS.register("plum_shulker_box",
            () -> new CustomShulkerBoxBlock(CustomDyeColors.PLUM.getVanillaCarrier(), blockProperties("plum_shulker_box", BlockBehaviour.Properties.ofFullCopy(Blocks.SHULKER_BOX))));
    public static final DeferredHolder<Block, Block> MINT_GREEN_SHULKER_BOX = BLOCKS.register("mint_green_shulker_box",
            () -> new CustomShulkerBoxBlock(CustomDyeColors.MINT_GREEN.getVanillaCarrier(), blockProperties("mint_green_shulker_box", BlockBehaviour.Properties.ofFullCopy(Blocks.SHULKER_BOX))));
    public static final DeferredHolder<Block, Block> CORAL_SHULKER_BOX = BLOCKS.register("coral_shulker_box",
            () -> new CustomShulkerBoxBlock(CustomDyeColors.CORAL.getVanillaCarrier(), blockProperties("coral_shulker_box", BlockBehaviour.Properties.ofFullCopy(Blocks.SHULKER_BOX))));

    public static final DeferredHolder<Block, Block> DAFFODIL_CARPET_BLOCK = BLOCKS.register("daffodil_carpet",
            () -> new ModCarpetBlock(blockProperties("daffodil_carpet", BlockBehaviour.Properties.ofFullCopy(Blocks.CARPET.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> PLUM_CARPET_BLOCK = BLOCKS.register("plum_carpet",
            () -> new ModCarpetBlock(blockProperties("plum_carpet", BlockBehaviour.Properties.ofFullCopy(Blocks.CARPET.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> BURGUNDY_CARPET_BLOCK = BLOCKS.register("burgundy_carpet",
            () -> new ModCarpetBlock(blockProperties("burgundy_carpet", BlockBehaviour.Properties.ofFullCopy(Blocks.CARPET.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> SCARLET_CARPET_BLOCK = BLOCKS.register("scarlet_carpet",
            () -> new ModCarpetBlock(blockProperties("scarlet_carpet", BlockBehaviour.Properties.ofFullCopy(Blocks.CARPET.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> MINT_GREEN_CARPET_BLOCK = BLOCKS.register("mint_green_carpet",
            () -> new ModCarpetBlock(blockProperties("mint_green_carpet", BlockBehaviour.Properties.ofFullCopy(Blocks.CARPET.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> CORAL_CARPET_BLOCK = BLOCKS.register("coral_carpet",
            () -> new ModCarpetBlock(blockProperties("coral_carpet", BlockBehaviour.Properties.ofFullCopy(Blocks.CARPET.pick(DyeColor.WHITE)))));

    public static final DeferredHolder<Block, Block> DAFFODIL_BANNER = BLOCKS.register("daffodil_banner",
            () -> new customBannerBlock(CustomDyeColors.DAFFODIL, blockProperties("daffodil_banner", BlockBehaviour.Properties.of()).strength(1.0F)));
    public static final DeferredHolder<Block, Block> PLUM_BANNER = BLOCKS.register("plum_banner",
            () -> new customBannerBlock(CustomDyeColors.PLUM, blockProperties("plum_banner", BlockBehaviour.Properties.of()).strength(1.0F)));
    public static final DeferredHolder<Block, Block> BURGUNDY_BANNER = BLOCKS.register("burgundy_banner",
            () -> new customBannerBlock(CustomDyeColors.BURGUNDY, blockProperties("burgundy_banner", BlockBehaviour.Properties.of()).strength(1.0F)));
    public static final DeferredHolder<Block, Block> SCARLET_BANNER = BLOCKS.register("scarlet_banner",
            () -> new customBannerBlock(CustomDyeColors.SCARLET, blockProperties("scarlet_banner", BlockBehaviour.Properties.of()).strength(1.0F)));
    public static final DeferredHolder<Block, Block> MINT_GREEN_BANNER = BLOCKS.register("mint_green_banner",
            () -> new customBannerBlock(CustomDyeColors.MINT_GREEN, blockProperties("mint_green_banner", BlockBehaviour.Properties.of()).strength(1.0F)));
    public static final DeferredHolder<Block, Block> CORAL_BANNER = BLOCKS.register("coral_banner",
            () -> new customBannerBlock(CustomDyeColors.CORAL, blockProperties("coral_banner", BlockBehaviour.Properties.of()).strength(1.0F)));

    public static final DeferredHolder<Block, Block> DAFFODIL_WALL_BANNER = BLOCKS.register("daffodil_wall_banner",
            () -> new customWallBannerBlock(CustomDyeColors.DAFFODIL, blockProperties("daffodil_wall_banner", BlockBehaviour.Properties.of()).strength(1.0F)));
    public static final DeferredHolder<Block, Block> PLUM_WALL_BANNER = BLOCKS.register("plum_wall_banner",
            () -> new customWallBannerBlock(CustomDyeColors.PLUM, blockProperties("plum_wall_banner", BlockBehaviour.Properties.of()).strength(1.0F)));
    public static final DeferredHolder<Block, Block> SCARLET_WALL_BANNER = BLOCKS.register("scarlet_wall_banner",
            () -> new customWallBannerBlock(CustomDyeColors.SCARLET, blockProperties("scarlet_wall_banner", BlockBehaviour.Properties.of()).strength(1.0F)));
    public static final DeferredHolder<Block, Block> BURGUNDY_WALL_BANNER = BLOCKS.register("burgundy_wall_banner",
            () -> new customWallBannerBlock(CustomDyeColors.BURGUNDY, blockProperties("burgundy_wall_banner", BlockBehaviour.Properties.of()).strength(1.0F)));
    public static final DeferredHolder<Block, Block> MINT_GREEN_WALL_BANNER = BLOCKS.register("mint_green_wall_banner",
            () -> new customWallBannerBlock(CustomDyeColors.MINT_GREEN, blockProperties("mint_green_wall_banner", BlockBehaviour.Properties.of()).strength(1.0F)));
    public static final DeferredHolder<Block, Block> CORAL_WALL_BANNER = BLOCKS.register("coral_wall_banner",
            () -> new customWallBannerBlock(CustomDyeColors.CORAL, blockProperties("coral_wall_banner", BlockBehaviour.Properties.of()).strength(1.0F)));

    public static final DeferredHolder<Block, Block> DAFFODIL_BED = BLOCKS.register("daffodil_bed",
            () -> new customBedBlock(CustomDyeColors.DAFFODIL, blockProperties("daffodil_bed", BlockBehaviour.Properties.ofFullCopy(Blocks.BED.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> PLUM_BED = BLOCKS.register("plum_bed",
            () -> new customBedBlock(CustomDyeColors.PLUM, blockProperties("plum_bed", BlockBehaviour.Properties.ofFullCopy(Blocks.BED.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> BURGUNDY_BED = BLOCKS.register("burgundy_bed",
            () -> new customBedBlock(CustomDyeColors.BURGUNDY, blockProperties("burgundy_bed", BlockBehaviour.Properties.ofFullCopy(Blocks.BED.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> SCARLET_BED = BLOCKS.register("scarlet_bed",
            () -> new customBedBlock(CustomDyeColors.SCARLET, blockProperties("scarlet_bed", BlockBehaviour.Properties.ofFullCopy(Blocks.BED.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> MINT_GREEN_BED = BLOCKS.register("mint_green_bed",
            () -> new customBedBlock(CustomDyeColors.MINT_GREEN, blockProperties("mint_green_bed", BlockBehaviour.Properties.ofFullCopy(Blocks.BED.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> CORAL_BED = BLOCKS.register("coral_bed",
            () -> new customBedBlock(CustomDyeColors.CORAL, blockProperties("coral_bed", BlockBehaviour.Properties.ofFullCopy(Blocks.BED.pick(DyeColor.WHITE)))));
    
    public static final DeferredHolder<Block, Block> DAFFODIL_TERRACOTTA = BLOCKS.register("daffodil_terracotta",
            () -> new Block(blockProperties("daffodil_terracotta", BlockBehaviour.Properties.ofFullCopy(Blocks.DYED_TERRACOTTA.pick(DyeColor.RED)))));
    public static final DeferredHolder<Block, Block> PLUM_TERRACOTTA = BLOCKS.register("plum_terracotta",
            () -> new Block(blockProperties("plum_terracotta", BlockBehaviour.Properties.ofFullCopy(Blocks.DYED_TERRACOTTA.pick(DyeColor.RED)))));
    public static final DeferredHolder<Block, Block> BURGUNDY_TERRACOTTA = BLOCKS.register("burgundy_terracotta",
            () -> new Block(blockProperties("burgundy_terracotta", BlockBehaviour.Properties.ofFullCopy(Blocks.DYED_TERRACOTTA.pick(DyeColor.RED)))));
    public static final DeferredHolder<Block, Block> SCARLET_TERRACOTTA = BLOCKS.register("scarlet_terracotta",
            () -> new Block(blockProperties("scarlet_terracotta", BlockBehaviour.Properties.ofFullCopy(Blocks.DYED_TERRACOTTA.pick(DyeColor.RED)))));
    public static final DeferredHolder<Block, Block> MINT_GREEN_TERRACOTTA = BLOCKS.register("mint_green_terracotta",
            () -> new Block(blockProperties("mint_green_terracotta", BlockBehaviour.Properties.ofFullCopy(Blocks.DYED_TERRACOTTA.pick(DyeColor.RED)))));
    public static final DeferredHolder<Block, Block> CORAL_TERRACOTTA = BLOCKS.register("coral_terracotta",
            () -> new Block(blockProperties("coral_terracotta", BlockBehaviour.Properties.ofFullCopy(Blocks.DYED_TERRACOTTA.pick(DyeColor.RED)))));

    public static final DeferredHolder<Block, Block> DAFFODIL_GLAZED_TERRACOTTA = BLOCKS.register("daffodil_glazed_terracotta",
            () -> new GlazedTerracottaBlock(blockProperties("daffodil_glazed_terracotta", BlockBehaviour.Properties.ofFullCopy(Blocks.GLAZED_TERRACOTTA.pick(DyeColor.RED)).requiresCorrectToolForDrops())));
    public static final DeferredHolder<Block, Block> PLUM_GLAZED_TERRACOTTA = BLOCKS.register("plum_glazed_terracotta",
            () -> new GlazedTerracottaBlock(blockProperties("plum_glazed_terracotta", BlockBehaviour.Properties.ofFullCopy(Blocks.GLAZED_TERRACOTTA.pick(DyeColor.RED)).requiresCorrectToolForDrops())));
    public static final DeferredHolder<Block, Block> BURGUNDY_GLAZED_TERRACOTTA = BLOCKS.register("burgundy_glazed_terracotta",
            () -> new GlazedTerracottaBlock(blockProperties("burgundy_glazed_terracotta", BlockBehaviour.Properties.ofFullCopy(Blocks.GLAZED_TERRACOTTA.pick(DyeColor.RED)).requiresCorrectToolForDrops())));
    public static final DeferredHolder<Block, Block> SCARLET_GLAZED_TERRACOTTA = BLOCKS.register("scarlet_glazed_terracotta",
            () -> new GlazedTerracottaBlock(blockProperties("scarlet_glazed_terracotta", BlockBehaviour.Properties.ofFullCopy(Blocks.GLAZED_TERRACOTTA.pick(DyeColor.RED)).requiresCorrectToolForDrops())));
    public static final DeferredHolder<Block, Block> MINT_GREEN_GLAZED_TERRACOTTA = BLOCKS.register("mint_green_glazed_terracotta",
            () -> new GlazedTerracottaBlock(blockProperties("mint_green_glazed_terracotta", BlockBehaviour.Properties.ofFullCopy(Blocks.GLAZED_TERRACOTTA.pick(DyeColor.RED)).requiresCorrectToolForDrops())));
    public static final DeferredHolder<Block, Block> CORAL_GLAZED_TERRACOTTA = BLOCKS.register("coral_glazed_terracotta",
            () -> new GlazedTerracottaBlock(blockProperties("coral_glazed_terracotta", BlockBehaviour.Properties.ofFullCopy(Blocks.GLAZED_TERRACOTTA.pick(DyeColor.RED)).requiresCorrectToolForDrops())));

    public static final DeferredHolder<Block, Block> DAFFODIL_CONCRETE = BLOCKS.register("daffodil_concrete",
            () -> new Block(blockProperties("daffodil_concrete", BlockBehaviour.Properties.ofFullCopy(Blocks.CONCRETE.pick(DyeColor.WHITE)).requiresCorrectToolForDrops())));
    public static final DeferredHolder<Block, Block> PLUM_CONCRETE = BLOCKS.register("plum_concrete",
            () -> new Block(blockProperties("plum_concrete", BlockBehaviour.Properties.ofFullCopy(Blocks.CONCRETE.pick(DyeColor.WHITE)).requiresCorrectToolForDrops())));
    public static final DeferredHolder<Block, Block> BURGUNDY_CONCRETE = BLOCKS.register("burgundy_concrete",
            () -> new Block(blockProperties("burgundy_concrete", BlockBehaviour.Properties.ofFullCopy(Blocks.CONCRETE.pick(DyeColor.WHITE)).requiresCorrectToolForDrops())));
    public static final DeferredHolder<Block, Block> SCARLET_CONCRETE = BLOCKS.register("scarlet_concrete",
            () -> new Block(blockProperties("scarlet_concrete", BlockBehaviour.Properties.ofFullCopy(Blocks.CONCRETE.pick(DyeColor.WHITE)).requiresCorrectToolForDrops())));
    public static final DeferredHolder<Block, Block> MINT_GREEN_CONCRETE = BLOCKS.register("mint_green_concrete",
            () -> new Block(blockProperties("mint_green_concrete", BlockBehaviour.Properties.ofFullCopy(Blocks.CONCRETE.pick(DyeColor.WHITE)).requiresCorrectToolForDrops())));
    public static final DeferredHolder<Block, Block> CORAL_CONCRETE = BLOCKS.register("coral_concrete",
            () -> new Block(blockProperties("coral_concrete", BlockBehaviour.Properties.ofFullCopy(Blocks.CONCRETE.pick(DyeColor.WHITE)).requiresCorrectToolForDrops())));

    public static final DeferredHolder<Block, Block> DAFFODIL_CONCRETE_POWDER = BLOCKS.register("daffodil_concrete_powder",
            () -> new ConcretePowderBlock(DAFFODIL_CONCRETE.get(), blockProperties("daffodil_concrete_powder", BlockBehaviour.Properties.ofFullCopy(Blocks.CONCRETE_POWDER.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> PLUM_CONCRETE_POWDER = BLOCKS.register("plum_concrete_powder",
            () -> new ConcretePowderBlock(PLUM_CONCRETE.get(), blockProperties("plum_concrete_powder", BlockBehaviour.Properties.ofFullCopy(Blocks.CONCRETE_POWDER.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> BURGUNDY_CONCRETE_POWDER = BLOCKS.register("burgundy_concrete_powder",
            () -> new ConcretePowderBlock(BURGUNDY_CONCRETE.get(), blockProperties("burgundy_concrete_powder", BlockBehaviour.Properties.ofFullCopy(Blocks.CONCRETE_POWDER.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> SCARLET_CONCRETE_POWDER = BLOCKS.register("scarlet_concrete_powder",
            () -> new ConcretePowderBlock(SCARLET_CONCRETE.get(), blockProperties("scarlet_concrete_powder", BlockBehaviour.Properties.ofFullCopy(Blocks.CONCRETE_POWDER.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> MINT_GREEN_CONCRETE_POWDER = BLOCKS.register("mint_green_concrete_powder",
            () -> new ConcretePowderBlock(MINT_GREEN_CONCRETE.get(), blockProperties("mint_green_concrete_powder", BlockBehaviour.Properties.ofFullCopy(Blocks.CONCRETE_POWDER.pick(DyeColor.WHITE)))));
    public static final DeferredHolder<Block, Block> CORAL_CONCRETE_POWDER = BLOCKS.register("coral_concrete_powder",
            () -> new ConcretePowderBlock(CORAL_CONCRETE.get(), blockProperties("coral_concrete_powder", BlockBehaviour.Properties.ofFullCopy(Blocks.CONCRETE_POWDER.pick(DyeColor.WHITE)))));

    public static final DeferredHolder<Block, Block> PERMAFROST_BLOCK = BLOCKS.register("permafrost_block",
            () -> new AmethystBlock(blockProperties("permafrost_block", BlockBehaviour.Properties.ofFullCopy(Blocks.AMETHYST_BLOCK))));
    public static final DeferredHolder<Block, Block> GLACIAL_LICHEN = BLOCKS.register("glacial_lichen",
            () -> new GlowLichenBlock(blockProperties("glacial_lichen", BlockBehaviour.Properties.ofFullCopy(Blocks.GLOW_LICHEN)
                    .lightLevel(state -> 8))));
    public static final DeferredHolder<Block, Block> POLISHED_PERMAFROST_BLOCK = BLOCKS.register("polished_permafrost",
            () -> new Block(blockProperties("polished_permafrost", BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_ANDESITE))));
    public static final DeferredHolder<Block, Block> PERMAFROST_STAIRS = BLOCKS.register("permafrost_stairs",
            () -> new StairBlock(PERMAFROST_BLOCK.get().defaultBlockState(), blockProperties("permafrost_stairs", BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_STAIRS))));
    public static final DeferredHolder<Block, Block> PERMAFROST_SLAB = BLOCKS.register("permafrost_slab",
            () -> new SlabBlock(blockProperties("permafrost_slab", BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_SLAB))));
    public static final DeferredHolder<Block, Block> PERMAFROST_WALL = BLOCKS.register("permafrost_wall",
            () -> new WallBlock(blockProperties("permafrost_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_WALL))));
    public static final DeferredHolder<Block, Block> POLISHED_PERMAFROST_STAIRS = BLOCKS.register("polished_permafrost_stairs",
            () -> new StairBlock(POLISHED_PERMAFROST_BLOCK.get().defaultBlockState(), blockProperties("polished_permafrost_stairs", BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_STAIRS))));
    public static final DeferredHolder<Block, Block> POLISHED_PERMAFROST_SLAB = BLOCKS.register("polished_permafrost_slab",
            () -> new SlabBlock(blockProperties("polished_permafrost_slab", BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_SLAB))));
    public static final DeferredHolder<Block, Block> POLISHED_PERMAFROST_WALL = BLOCKS.register("polished_permafrost_wall",
            () -> new WallBlock(blockProperties("polished_permafrost_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_WALL))));
    public static final DeferredHolder<Block, Block> BUDDING_PERMAFROST_BLOCK = BLOCKS.register("budding_permafrost",
            () -> new PermafrostBuddingBlock(blockProperties("budding_permafrost", BlockBehaviour.Properties.ofFullCopy(Blocks.BUDDING_AMETHYST))));
    public static final DeferredHolder<Block, Block> SMALL_PERMAFROST_BUD = BLOCKS.register("small_permafrost_bud",
            () -> new AmethystClusterBlock(3, 8, blockProperties("small_permafrost_bud", BlockBehaviour.Properties.ofFullCopy(Blocks.SMALL_AMETHYST_BUD))));
    public static final DeferredHolder<Block, Block> MEDIUM_PERMAFROST_BUD = BLOCKS.register("medium_permafrost_bud",
            () -> new AmethystClusterBlock(4, 10, blockProperties("medium_permafrost_bud", BlockBehaviour.Properties.ofFullCopy(Blocks.MEDIUM_AMETHYST_BUD))));
    public static final DeferredHolder<Block, Block> LARGE_PERMAFROST_BUD = BLOCKS.register("large_permafrost_bud",
            () -> new AmethystClusterBlock(5, 10, blockProperties("large_permafrost_bud", BlockBehaviour.Properties.ofFullCopy(Blocks.LARGE_AMETHYST_BUD))));
    public static final DeferredHolder<Block, Block> PERMAFROST_CLUSTER = BLOCKS.register("permafrost_cluster",
            () -> new AmethystClusterBlock(7, 10, blockProperties("permafrost_cluster", BlockBehaviour.Properties.ofFullCopy(Blocks.AMETHYST_CLUSTER))));


    public static final DeferredHolder<Block, Block> CHARGED_GLOWSTONE = BLOCKS.register("charged_glowstone",
            () -> new Block(blockProperties("charged_glowstone", BlockBehaviour.Properties.ofFullCopy(Blocks.GLOWSTONE))));
    public static final DeferredHolder<Block, Block> CHARGED_GLOWSTONE_BLOCK = BLOCKS.register("charged_glowstone_block",
            () -> new ChargedGlowstoneBlock(blockProperties("charged_glowstone_block", BlockBehaviour.Properties.ofFullCopy(Blocks.REDSTONE_BLOCK))));
    public static final DeferredHolder<Block, Block> CHARGED_GLOWSTONE_WIRE = BLOCKS.register("charged_glowstone_wire",
            () -> new ChargedGlowstoneWireBlock(blockProperties("charged_glowstone_wire", BlockBehaviour.Properties.ofFullCopy(Blocks.REDSTONE_WIRE))));
    public static final DeferredHolder<Block, Block> LAYERED_DUST_WIRE = BLOCKS.register("layered_dust_wire",
            () -> new LayeredDustWireBlock(blockProperties("layered_dust_wire", BlockBehaviour.Properties.ofFullCopy(Blocks.REDSTONE_WIRE))));
    public static final DeferredHolder<Block, Block> CHARGED_GLOWSTONE_REPEATER = BLOCKS.register("charged_glowstone_repeater",
            () -> new RepeaterBlock(blockProperties("charged_glowstone_repeater", BlockBehaviour.Properties.ofFullCopy(Blocks.REPEATER))));
    public static final DeferredHolder<Block, Block> CHARGED_GLOWSTONE_COMPARATOR = BLOCKS.register("charged_glowstone_comparator",
            () -> new ComparatorBlock(blockProperties("charged_glowstone_comparator", BlockBehaviour.Properties.ofFullCopy(Blocks.COMPARATOR))));
    public static final DeferredHolder<Block, Block> CHARGED_GLOWSTONE_LAMP = BLOCKS.register("charged_glowstone_lamp",
            () -> new ChargedGlowstoneLampBlock(blockProperties("charged_glowstone_lamp", BlockBehaviour.Properties.ofFullCopy(Blocks.REDSTONE_LAMP))));
    public static final DeferredHolder<Block, Block> CHARGED_GLOWSTONE_TORCH = BLOCKS.register("charged_glowstone_torch",
            () -> new ChargedGlowstoneTorchBlock(blockProperties("charged_glowstone_torch", BlockBehaviour.Properties.ofFullCopy(Blocks.REDSTONE_TORCH))));
    public static final DeferredHolder<Block, Block> CHARGED_GLOWSTONE_WALL_TORCH = BLOCKS.register("charged_glowstone_wall_torch",
            () -> new ChargedGlowstoneWallTorchBlock(blockProperties("charged_glowstone_wall_torch", BlockBehaviour.Properties.ofFullCopy(Blocks.REDSTONE_WALL_TORCH))));

    public static final DeferredHolder<Block, Block> BLACKENED_CONDUIT = BLOCKS.register("blackened_conduit",
            () -> new BlackenedConduitBlock(blockProperties("blackened_conduit", BlockBehaviour.Properties.ofFullCopy(Blocks.CONDUIT))));

    public static final DeferredHolder<Block, Block> DEAD_CARNATION_CORAL_BLOCK = BLOCKS.register("dead_carnation_coral_block",
            () -> new Block(blockProperties("dead_carnation_coral_block", BlockBehaviour.Properties.ofFullCopy(Blocks.DEAD_TUBE_CORAL_BLOCK))));
    public static final DeferredHolder<Block, Block> CARNATION_CORAL_BLOCK = BLOCKS.register("carnation_coral_block",
            () -> new LavaCoralBlock(DEAD_CARNATION_CORAL_BLOCK.get(), blockProperties("carnation_coral_block", BlockBehaviour.Properties.ofFullCopy(Blocks.TUBE_CORAL_BLOCK))));
    public static final DeferredHolder<Block, Block> DEAD_CARNATION_CORAL = BLOCKS.register("dead_carnation_coral",
            () -> new BaseCoralPlantBlock(blockProperties("dead_carnation_coral", BlockBehaviour.Properties.ofFullCopy(Blocks.DEAD_TUBE_CORAL))));
    public static final DeferredHolder<Block, Block> CARNATION_CORAL = BLOCKS.register("carnation_coral",
            () -> new LavaCoralPlantBlock(DEAD_CARNATION_CORAL.get(), blockProperties("carnation_coral", BlockBehaviour.Properties.ofFullCopy(Blocks.TUBE_CORAL))));
    public static final DeferredHolder<Block, Block> DEAD_CARNATION_CORAL_FAN = BLOCKS.register("dead_carnation_coral_fan",
            () -> new BaseCoralFanBlock(blockProperties("dead_carnation_coral_fan", BlockBehaviour.Properties.ofFullCopy(Blocks.DEAD_TUBE_CORAL_FAN))));
    public static final DeferredHolder<Block, Block> CARNATION_CORAL_FAN = BLOCKS.register("carnation_coral_fan",
            () -> new LavaCoralFanBlock(DEAD_CARNATION_CORAL_FAN.get(), blockProperties("carnation_coral_fan", BlockBehaviour.Properties.ofFullCopy(Blocks.TUBE_CORAL_FAN))));
    public static final DeferredHolder<Block, Block> DEAD_CARNATION_CORAL_WALL_FAN = BLOCKS.register("dead_carnation_coral_wall_fan",
            () -> new BaseCoralWallFanBlock(blockProperties("dead_carnation_coral_wall_fan", BlockBehaviour.Properties.ofFullCopy(Blocks.DEAD_TUBE_CORAL_WALL_FAN))));
    public static final DeferredHolder<Block, Block> CARNATION_CORAL_WALL_FAN = BLOCKS.register("carnation_coral_wall_fan",
            () -> new LavaCoralWallFanBlock(DEAD_CARNATION_CORAL_WALL_FAN.get(), blockProperties("carnation_coral_wall_fan", BlockBehaviour.Properties.ofFullCopy(Blocks.TUBE_CORAL_WALL_FAN))));

    public static final DeferredHolder<Block, Block> DEAD_MONTIPORA_CORAL_BLOCK = BLOCKS.register("dead_montipora_coral_block",
            () -> new Block(blockProperties("dead_montipora_coral_block", BlockBehaviour.Properties.ofFullCopy(Blocks.DEAD_TUBE_CORAL_BLOCK))));
    public static final DeferredHolder<Block, Block> MONTIPORA_CORAL_BLOCK = BLOCKS.register("montipora_coral_block",
            () -> new LavaCoralBlock(DEAD_MONTIPORA_CORAL_BLOCK.get(), blockProperties("montipora_coral_block", BlockBehaviour.Properties.ofFullCopy(Blocks.TUBE_CORAL_BLOCK))));
    public static final DeferredHolder<Block, Block> DEAD_MONTIPORA_CORAL = BLOCKS.register("dead_montipora_coral",
            () -> new BaseCoralPlantBlock(blockProperties("dead_montipora_coral", BlockBehaviour.Properties.ofFullCopy(Blocks.DEAD_TUBE_CORAL))));
    public static final DeferredHolder<Block, Block> MONTIPORA_CORAL = BLOCKS.register("montipora_coral",
            () -> new LavaCoralPlantBlock(DEAD_MONTIPORA_CORAL.get(), blockProperties("montipora_coral", BlockBehaviour.Properties.ofFullCopy(Blocks.TUBE_CORAL))));
    public static final DeferredHolder<Block, Block> DEAD_MONTIPORA_CORAL_FAN = BLOCKS.register("dead_montipora_coral_fan",
            () -> new BaseCoralFanBlock(blockProperties("dead_montipora_coral_fan", BlockBehaviour.Properties.ofFullCopy(Blocks.DEAD_TUBE_CORAL_FAN))));
    public static final DeferredHolder<Block, Block> MONTIPORA_CORAL_FAN = BLOCKS.register("montipora_coral_fan",
            () -> new LavaCoralFanBlock(DEAD_MONTIPORA_CORAL_FAN.get(), blockProperties("montipora_coral_fan", BlockBehaviour.Properties.ofFullCopy(Blocks.TUBE_CORAL_FAN))));
    public static final DeferredHolder<Block, Block> DEAD_MONTIPORA_CORAL_WALL_FAN = BLOCKS.register("dead_montipora_coral_wall_fan",
            () -> new BaseCoralWallFanBlock(blockProperties("dead_montipora_coral_wall_fan", BlockBehaviour.Properties.ofFullCopy(Blocks.DEAD_TUBE_CORAL_WALL_FAN))));
    public static final DeferredHolder<Block, Block> MONTIPORA_CORAL_WALL_FAN = BLOCKS.register("montipora_coral_wall_fan",
            () -> new LavaCoralWallFanBlock(DEAD_MONTIPORA_CORAL_WALL_FAN.get(), blockProperties("montipora_coral_wall_fan", BlockBehaviour.Properties.ofFullCopy(Blocks.TUBE_CORAL_WALL_FAN))));

    public static final DeferredHolder<Block, Block> DEAD_SEA_WHIP_CORAL_BLOCK = BLOCKS.register("dead_sea_whip_coral_block",
            () -> new Block(blockProperties("dead_sea_whip_coral_block", BlockBehaviour.Properties.ofFullCopy(Blocks.DEAD_TUBE_CORAL_BLOCK))));
    public static final DeferredHolder<Block, Block> SEA_WHIP_CORAL_BLOCK = BLOCKS.register("sea_whip_coral_block",
            () -> new LavaCoralBlock(DEAD_SEA_WHIP_CORAL_BLOCK.get(), blockProperties("sea_whip_coral_block", BlockBehaviour.Properties.ofFullCopy(Blocks.TUBE_CORAL_BLOCK))));
    public static final DeferredHolder<Block, Block> DEAD_SEA_WHIP_CORAL = BLOCKS.register("dead_sea_whip_coral",
            () -> new BaseCoralPlantBlock(blockProperties("dead_sea_whip_coral", BlockBehaviour.Properties.ofFullCopy(Blocks.DEAD_TUBE_CORAL))));
    public static final DeferredHolder<Block, Block> SEA_WHIP_CORAL = BLOCKS.register("sea_whip_coral",
            () -> new LavaCoralPlantBlock(DEAD_SEA_WHIP_CORAL.get(), blockProperties("sea_whip_coral", BlockBehaviour.Properties.ofFullCopy(Blocks.TUBE_CORAL))));
    public static final DeferredHolder<Block, Block> DEAD_SEA_WHIP_CORAL_FAN = BLOCKS.register("dead_sea_whip_coral_fan",
            () -> new BaseCoralFanBlock(blockProperties("dead_sea_whip_coral_fan", BlockBehaviour.Properties.ofFullCopy(Blocks.DEAD_TUBE_CORAL_FAN))));
    public static final DeferredHolder<Block, Block> SEA_WHIP_CORAL_FAN = BLOCKS.register("sea_whip_coral_fan",
            () -> new LavaCoralFanBlock(DEAD_SEA_WHIP_CORAL_FAN.get(), blockProperties("sea_whip_coral_fan", BlockBehaviour.Properties.ofFullCopy(Blocks.TUBE_CORAL_FAN))));
    public static final DeferredHolder<Block, Block> DEAD_SEA_WHIP_CORAL_WALL_FAN = BLOCKS.register("dead_sea_whip_coral_wall_fan",
            () -> new BaseCoralWallFanBlock(blockProperties("dead_sea_whip_coral_wall_fan", BlockBehaviour.Properties.ofFullCopy(Blocks.DEAD_TUBE_CORAL_WALL_FAN))));
    public static final DeferredHolder<Block, Block> SEA_WHIP_CORAL_WALL_FAN = BLOCKS.register("sea_whip_coral_wall_fan",
            () -> new LavaCoralWallFanBlock(DEAD_SEA_WHIP_CORAL_WALL_FAN.get(), blockProperties("sea_whip_coral_wall_fan", BlockBehaviour.Properties.ofFullCopy(Blocks.TUBE_CORAL_WALL_FAN))));

    public static final DeferredHolder<Block, Block> DEAD_SUN_CORAL_BLOCK = BLOCKS.register("dead_sun_coral_block",
            () -> new Block(blockProperties("dead_sun_coral_block", BlockBehaviour.Properties.ofFullCopy(Blocks.DEAD_TUBE_CORAL_BLOCK))));
    public static final DeferredHolder<Block, Block> SUN_CORAL_BLOCK = BLOCKS.register("sun_coral_block",
            () -> new LavaCoralBlock(DEAD_SUN_CORAL_BLOCK.get(), blockProperties("sun_coral_block", BlockBehaviour.Properties.ofFullCopy(Blocks.TUBE_CORAL_BLOCK))));
    public static final DeferredHolder<Block, Block> DEAD_SUN_CORAL = BLOCKS.register("dead_sun_coral",
            () -> new BaseCoralPlantBlock(blockProperties("dead_sun_coral", BlockBehaviour.Properties.ofFullCopy(Blocks.DEAD_TUBE_CORAL))));
    public static final DeferredHolder<Block, Block> SUN_CORAL = BLOCKS.register("sun_coral",
            () -> new LavaCoralPlantBlock(DEAD_SUN_CORAL.get(), blockProperties("sun_coral", BlockBehaviour.Properties.ofFullCopy(Blocks.TUBE_CORAL))));
    public static final DeferredHolder<Block, Block> DEAD_SUN_CORAL_FAN = BLOCKS.register("dead_sun_coral_fan",
            () -> new BaseCoralFanBlock(blockProperties("dead_sun_coral_fan", BlockBehaviour.Properties.ofFullCopy(Blocks.DEAD_TUBE_CORAL_FAN))));
    public static final DeferredHolder<Block, Block> SUN_CORAL_FAN = BLOCKS.register("sun_coral_fan",
            () -> new LavaCoralFanBlock(DEAD_SUN_CORAL_FAN.get(), blockProperties("sun_coral_fan", BlockBehaviour.Properties.ofFullCopy(Blocks.TUBE_CORAL_FAN))));
    public static final DeferredHolder<Block, Block> DEAD_SUN_CORAL_WALL_FAN = BLOCKS.register("dead_sun_coral_wall_fan",
            () -> new BaseCoralWallFanBlock(blockProperties("dead_sun_coral_wall_fan", BlockBehaviour.Properties.ofFullCopy(Blocks.DEAD_TUBE_CORAL_WALL_FAN))));
    public static final DeferredHolder<Block, Block> SUN_CORAL_WALL_FAN = BLOCKS.register("sun_coral_wall_fan",
            () -> new LavaCoralWallFanBlock(DEAD_SUN_CORAL_WALL_FAN.get(), blockProperties("sun_coral_wall_fan", BlockBehaviour.Properties.ofFullCopy(Blocks.TUBE_CORAL_WALL_FAN))));

    public static final DeferredHolder<Block, Block> DEAD_FIRE_LILY_BLOCK = BLOCKS.register("dead_fire_lily",
            () -> new FireLilyFlowerBlock(MobEffects.DARKNESS, 5.0F, null,
                    blockProperties("dead_fire_lily", BlockBehaviour.Properties.ofFullCopy(Blocks.POPPY))));
    public static final DeferredHolder<Block, Block> CORAL_FIRE_LILY_BLOCK = BLOCKS.register("coral_fire_lily",
            () -> new FireLilyFlowerBlock(MobEffects.FREEZING, 5.0F, DEAD_FIRE_LILY_BLOCK.get(),
                    blockProperties("coral_fire_lily", BlockBehaviour.Properties.ofFullCopy(Blocks.POPPY))));
    public static final DeferredHolder<Block, Block> ORANGE_FIRE_LILY_BLOCK = BLOCKS.register("orange_fire_lily",
            () -> new FireLilyFlowerBlock(MobEffects.FIRE_RESISTANCE, 5.0F, DEAD_FIRE_LILY_BLOCK.get(),
                    blockProperties("orange_fire_lily", BlockBehaviour.Properties.ofFullCopy(Blocks.POPPY))
                            .lightLevel(blockstate -> 7)));

    public static final DeferredHolder<Block, Block> POTTED_DAFFODIL = BLOCKS.register("potted_daffodil_flower",
            () -> new FlowerPotBlock(() -> (FlowerPotBlock) Blocks.FLOWER_POT, () -> DAFFODIL_BLOCK.get(),
                    blockProperties("potted_daffodil_flower", BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_POPPY))));
    public static final DeferredHolder<Block, Block> POTTED_HIBISCUS = BLOCKS.register("potted_hibiscus_flower",
            () -> new FlowerPotBlock(() -> (FlowerPotBlock) Blocks.FLOWER_POT, () -> HIBISCUS_BLOCK.get(),
                    blockProperties("potted_hibiscus_flower", BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_POPPY))));
    public static final DeferredHolder<Block, Block> POTTED_CORAL_FIRE_LILY = BLOCKS.register("potted_coral_fire_lily",
            () -> new FlowerPotBlock(() -> (FlowerPotBlock) Blocks.FLOWER_POT, () -> CORAL_FIRE_LILY_BLOCK.get(),
                    blockProperties("potted_coral_fire_lily", BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_POPPY))));
    public static final DeferredHolder<Block, Block> POTTED_ORANGE_FIRE_LILY = BLOCKS.register("potted_orange_fire_lily",
            () -> new FlowerPotBlock(() -> (FlowerPotBlock) Blocks.FLOWER_POT, () -> ORANGE_FIRE_LILY_BLOCK.get(),
                    blockProperties("potted_orange_fire_lily", BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_POPPY))));
    public static final DeferredHolder<Block, Block> POTTED_DEAD_FIRE_LILY = BLOCKS.register("potted_dead_fire_lily",
            () -> new FlowerPotBlock(() -> (FlowerPotBlock) Blocks.FLOWER_POT, () -> DEAD_FIRE_LILY_BLOCK.get(),
                    blockProperties("potted_dead_fire_lily", BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_POPPY))));
    public static final DeferredHolder<Block, Block> POTTED_PLUM_SAPLING = BLOCKS.register("potted_plum_sapling",
            () -> new FlowerPotBlock(() -> (FlowerPotBlock) Blocks.FLOWER_POT, () -> PLUM_SAPLING.get(),
                    blockProperties("potted_plum_sapling", BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_POPPY))));


    private static BlockBehaviour.Properties blockProperties(String name, BlockBehaviour.Properties properties) {
        return properties.setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MODID, name)));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
