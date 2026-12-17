package com.squirrelbucket.daffodil.core;

import com.squirrelbucket.daffodil.client.CustomDyeColors;
import com.squirrelbucket.daffodil.core.customBlocks.ChargedGlowstoneTorchItem;
import com.squirrelbucket.daffodil.entity.CushionColorVariant;
import com.squirrelbucket.daffodil.entity.CustomCushionItem;
import com.squirrelbucket.daffodil.entity.NetherTropicalFishBucketItem;
import net.minecraft.core.dispenser.DispenseBehaviorIds;
import net.minecraft.world.item.*;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderSet;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.BundleContents;
import net.minecraft.world.item.component.CookingFuel;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.item.equipment.trim.TrimMaterial;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;
import net.minecraft.world.level.storage.loot.providers.number.floats.ResolvableFloat;
import net.minecraft.world.level.storage.loot.providers.number.ints.ResolvableInt;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.List;

public class ModItems {
    public static final String MODID = "daffodil";

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, MODID);
    public static final ResourceKey<JukeboxSong> BOREALIS_SONG = ResourceKey.create(Registries.JUKEBOX_SONG,
            Identifier.fromNamespaceAndPath(MODID, "borealis"));

    public static final DeferredHolder<Item, Item> MUSIC_DISC_BOREALIS = ITEMS.register("music_disc_borealis",
            () -> new Item(itemProperties("music_disc_borealis", new Item.Properties().stacksTo(1)
                    .rarity(Rarity.UNCOMMON).jukeboxPlayable(BOREALIS_SONG))));
    public static final DeferredHolder<Item, Item> DISC_FRAGMENT_BOREALIS = ITEMS.register("disc_fragment_borealis",
            () -> new DiscFragmentItem(itemProperties("disc_fragment_borealis", new Item.Properties().rarity(Rarity.UNCOMMON))));

    public static final DeferredHolder<Item, Item> DAFFODIL_DYE = ITEMS.register("daffodil_dye",
            () -> new CustomDyeItem(CustomDyeColors.DAFFODIL, itemProperties("daffodil_dye", new Item.Properties())));
    public static final DeferredHolder<Item, Item> BURGUNDY_DYE = ITEMS.register("burgundy_dye",
            () -> new CustomDyeItem(CustomDyeColors.BURGUNDY, itemProperties("burgundy_dye", new Item.Properties())));
    public static final DeferredHolder<Item, Item> SCARLET_DYE = ITEMS.register("scarlet_dye",
            () -> new CustomDyeItem(CustomDyeColors.SCARLET, itemProperties("scarlet_dye", new Item.Properties())));
    public static final DeferredHolder<Item, Item> PLUM_DYE = ITEMS.register("plum_dye",
            () -> new CustomDyeItem(CustomDyeColors.PLUM, itemProperties("plum_dye", new Item.Properties())));
    public static final DeferredHolder<Item, Item> MINT_GREEN_DYE = ITEMS.register("mint_green_dye",
            () -> new CustomDyeItem(CustomDyeColors.MINT_GREEN, itemProperties("mint_green_dye", new Item.Properties())));
    public static final DeferredHolder<Item, Item> CORAL_DYE = ITEMS.register("coral_dye",
            () -> new CustomDyeItem(CustomDyeColors.CORAL, itemProperties("coral_dye", new Item.Properties())));

    public static final DeferredHolder<Item, Item> DAFFODIL_BUNDLE = ITEMS.register("daffodil_bundle",
            () -> new BundleItem(bundleProperties("daffodil_bundle")));
    public static final DeferredHolder<Item, Item> BURGUNDY_BUNDLE = ITEMS.register("burgundy_bundle",
            () -> new BundleItem(bundleProperties("burgundy_bundle")));
    public static final DeferredHolder<Item, Item> SCARLET_BUNDLE = ITEMS.register("scarlet_bundle",
            () -> new BundleItem(bundleProperties("scarlet_bundle")));
    public static final DeferredHolder<Item, Item> PLUM_BUNDLE = ITEMS.register("plum_bundle",
            () -> new BundleItem(bundleProperties("plum_bundle")));
    public static final DeferredHolder<Item, Item> MINT_GREEN_BUNDLE = ITEMS.register("mint_green_bundle",
            () -> new BundleItem(bundleProperties("mint_green_bundle")));
    public static final DeferredHolder<Item, Item> CORAL_BUNDLE = ITEMS.register("coral_bundle",
            () -> new BundleItem(bundleProperties("coral_bundle")));

    public static final DeferredHolder<Item, Item> DAFFODIL_HARNESS = ITEMS.register("daffodil_harness",
            () -> new Item(harnessProperties("daffodil_harness")));
    public static final DeferredHolder<Item, Item> BURGUNDY_HARNESS = ITEMS.register("burgundy_harness",
            () -> new Item(harnessProperties("burgundy_harness")));
    public static final DeferredHolder<Item, Item> SCARLET_HARNESS = ITEMS.register("scarlet_harness",
            () -> new Item(harnessProperties("scarlet_harness")));
    public static final DeferredHolder<Item, Item> PLUM_HARNESS = ITEMS.register("plum_harness",
            () -> new Item(harnessProperties("plum_harness")));
    public static final DeferredHolder<Item, Item> MINT_GREEN_HARNESS = ITEMS.register("mint_green_harness",
            () -> new Item(harnessProperties("mint_green_harness")));
    public static final DeferredHolder<Item, Item> CORAL_HARNESS = ITEMS.register("coral_harness",
            () -> new Item(harnessProperties("coral_harness")));

    public static final DeferredHolder<Item, Item> DAFFODIL_CUSHION = ITEMS.register("daffodil_cushion",
            () -> new CustomCushionItem(CushionColorVariant.DAFFODIL, cushionProperties("daffodil_cushion", DyeColor.YELLOW)));
    public static final DeferredHolder<Item, Item> BURGUNDY_CUSHION = ITEMS.register("burgundy_cushion",
            () -> new CustomCushionItem(CushionColorVariant.BURGUNDY, cushionProperties("burgundy_cushion", DyeColor.BROWN)));
    public static final DeferredHolder<Item, Item> SCARLET_CUSHION = ITEMS.register("scarlet_cushion",
            () -> new CustomCushionItem(CushionColorVariant.SCARLET, cushionProperties("scarlet_cushion", DyeColor.RED)));
    public static final DeferredHolder<Item, Item> PLUM_CUSHION = ITEMS.register("plum_cushion",
            () -> new CustomCushionItem(CushionColorVariant.PLUM, cushionProperties("plum_cushion", DyeColor.PURPLE)));
    public static final DeferredHolder<Item, Item> MINT_GREEN_CUSHION = ITEMS.register("mint_green_cushion",
            () -> new CustomCushionItem(CushionColorVariant.MINT_GREEN, cushionProperties("mint_green_cushion", DyeColor.LIME)));
    public static final DeferredHolder<Item, Item> CORAL_CUSHION = ITEMS.register("coral_cushion",
            () -> new CustomCushionItem(CushionColorVariant.CORAL, cushionProperties("coral_cushion", DyeColor.ORANGE)));

    public static final DeferredHolder<Item, Item> DAFFODIL_BANNER = ITEMS.register("daffodil_banner",
            () -> new CustomBannerItem(ModBlocks.DAFFODIL_BANNER.get(), ModBlocks.DAFFODIL_WALL_BANNER.get(), itemProperties("daffodil_banner", new Item.Properties())));
    public static final DeferredHolder<Item, Item> PLUM_BANNER = ITEMS.register("plum_banner",
            () -> new CustomBannerItem(ModBlocks.PLUM_BANNER.get(), ModBlocks.PLUM_WALL_BANNER.get(), itemProperties("plum_banner", new Item.Properties())));
    public static final DeferredHolder<Item, Item> SCARLET_BANNER = ITEMS.register("scarlet_banner",
            () -> new CustomBannerItem(ModBlocks.SCARLET_BANNER.get(), ModBlocks.SCARLET_WALL_BANNER.get(), itemProperties("scarlet_banner", new Item.Properties())));
    public static final DeferredHolder<Item, Item> BURGUNDY_BANNER = ITEMS.register("burgundy_banner",
            () -> new CustomBannerItem(ModBlocks.BURGUNDY_BANNER.get(), ModBlocks.BURGUNDY_WALL_BANNER.get(), itemProperties("burgundy_banner", new Item.Properties())));
    public static final DeferredHolder<Item, Item> MINT_GREEN_BANNER = ITEMS.register("mint_green_banner",
            () -> new CustomBannerItem(ModBlocks.MINT_GREEN_BANNER.get(), ModBlocks.MINT_GREEN_WALL_BANNER.get(), itemProperties("mint_green_banner", new Item.Properties())));
    public static final DeferredHolder<Item, Item> CORAL_BANNER = ITEMS.register("coral_banner",
            () -> new CustomBannerItem(ModBlocks.CORAL_BANNER.get(), ModBlocks.CORAL_WALL_BANNER.get(), itemProperties("coral_banner", new Item.Properties())));

    public static final DeferredHolder<Item, Item> PLUM_LEAVES = ITEMS.register("plum_leaves",
            () -> new BlockItem(ModBlocks.PLUM_LEAVES.get(), itemProperties("plum_leaves", new Item.Properties())));
    public static final DeferredHolder<Item, Item> FLOWERING_PLUM_LEAVES = ITEMS.register("flowering_plum_leaves",
            () -> new BlockItem(ModBlocks.FLOWERING_PLUM_LEAVES.get(), itemProperties("flowering_plum_leaves", new Item.Properties())));
    public static final DeferredHolder<Item, Item> PLUM_SAPLING = ITEMS.register("plum_sapling",
            () -> new BlockItem(ModBlocks.PLUM_SAPLING.get(), itemProperties("plum_sapling", new Item.Properties())));
    public static final DeferredHolder<Item, Item> PLUM = ITEMS.register("plum",
            () -> new Item(itemProperties("plum", new Item.Properties()).food(ModFoods.PLUM)));

    public static final DeferredHolder<Item, Item> PLUM_PLANKS = ModItems.ITEMS.register("plum_planks", () -> new BlockItem(ModBlocks.PLUM_PLANKS.get(), itemProperties("plum_planks", new Item.Properties())));
    public static final DeferredHolder<Item, Item> PLUM_LOG = ModItems.ITEMS.register("plum_log", () -> new BlockItem(ModBlocks.PLUM_LOG.get(), itemProperties("plum_log", new Item.Properties())));
    public static final DeferredHolder<Item, Item> STRIPPED_PLUM_LOG = ModItems.ITEMS.register("stripped_plum_log", () -> new BlockItem(ModBlocks.STRIPPED_PLUM_LOG.get(), itemProperties("stripped_plum_log", new Item.Properties())));
    public static final DeferredHolder<Item, Item> PLUM_WOOD = ModItems.ITEMS.register("plum_wood", () -> new BlockItem(ModBlocks.PLUM_WOOD.get(), itemProperties("plum_wood", new Item.Properties())));
    public static final DeferredHolder<Item, Item> STRIPPED_PLUM_WOOD = ModItems.ITEMS.register("stripped_plum_wood", () -> new BlockItem(ModBlocks.STRIPPED_PLUM_WOOD.get(), itemProperties("stripped_plum_wood", new Item.Properties())));

    public static final DeferredHolder<Item, Item> PLUM_STAIRS = ModItems.ITEMS.register("plum_stairs", () -> new BlockItem(ModBlocks.PLUM_STAIRS.get(), itemProperties("plum_stairs", new Item.Properties())));
    public static final DeferredHolder<Item, Item> PLUM_SLAB = ModItems.ITEMS.register("plum_slab", () -> new BlockItem(ModBlocks.PLUM_SLAB.get(), itemProperties("plum_slab", new Item.Properties())));

    public static final DeferredHolder<Item, Item> PLUM_TRAPDOOR = ModItems.ITEMS.register("plum_trapdoor", () -> new BlockItem(ModBlocks.PLUM_TRAPDOOR.get(), itemProperties("plum_trapdoor", new Item.Properties())));
    public static final DeferredHolder<Item, Item> PLUM_BUTTON = ModItems.ITEMS.register("plum_button", () -> new BlockItem(ModBlocks.PLUM_BUTTON.get(), itemProperties("plum_button", new Item.Properties())));
    public static final DeferredHolder<Item, Item> PLUM_PRESSURE_PLATE = ModItems.ITEMS.register("plum_pressure_plate", () -> new BlockItem(ModBlocks.PLUM_PRESSURE_PLATE.get(), itemProperties("plum_pressure_plate", new Item.Properties())));
    public static final DeferredHolder<Item, Item> PLUM_DOOR = ModItems.ITEMS.register("plum_door", () -> new BlockItem(ModBlocks.PLUM_DOOR.get(), itemProperties("plum_door", new Item.Properties())));
    public static final DeferredHolder<Item, Item> PLUM_FENCE = ModItems.ITEMS.register("plum_fence", () -> new BlockItem(ModBlocks.PLUM_FENCE.get(), itemProperties("plum_fence", new Item.Properties())));
    public static final DeferredHolder<Item, Item> PLUM_FENCE_GATE = ModItems.ITEMS.register("plum_fence_gate", () -> new BlockItem(ModBlocks.PLUM_FENCE_GATE.get(), cookingFuelProperties("plum_fence_gate", new Item.Properties(), 300)));

    public static final DeferredHolder<Item, Item> PLUM_SIGN = ITEMS.register("plum_sign",
            () -> new StandingAndWallBlockItem(ModBlocks.PLUM_SIGN.get(), ModBlocks.PLUM_WALL_SIGN.get(), Direction.UP, itemProperties("plum_sign", new Item.Properties())));
    public static final DeferredHolder<Item, Item> PLUM_HANGING_SIGN = ITEMS.register("plum_hanging_sign",
            () -> new HangingSignItem(ModBlocks.PLUM_HANGING_SIGN.get(), ModBlocks.PLUM_WALL_HANGING_SIGN.get(), itemProperties("plum_hanging_sign", new Item.Properties())));
    public static final DeferredHolder<Item, Item> PLUM_BOAT = ITEMS.register("plum_boat",
            () -> new BoatItem(cookingFuelProperties("plum_boat", new Item.Properties().spawns(ModEntities.PLUM_BOAT.get()).stacksTo(1), 1200)));
    public static final DeferredHolder<Item, Item> PLUM_CHEST_BOAT = ITEMS.register("plum_chest_boat",
            () -> new BoatItem(cookingFuelProperties("plum_chest_boat", new Item.Properties().spawns(ModEntities.PLUM_CHEST_BOAT.get()).stacksTo(1), 1200)));

    public static final DeferredHolder<Item, Item> DAFFODIL_ITEM = ITEMS.register("daffodil_flower",
            () -> new BlockItem(ModBlocks.DAFFODIL_BLOCK.get(), itemProperties("daffodil_flower", new Item.Properties())));
    public static final DeferredHolder<Item, Item> HIBISCUS_ITEM = ITEMS.register("hibiscus_flower",
            () -> new BlockItem(ModBlocks.HIBISCUS_BLOCK.get(), itemProperties("hibiscus_flower", new Item.Properties())));
    public static final DeferredHolder<Item, Item> GOJI_BERRIES = ITEMS.register("goji_berries",
            () -> new BlockItem(ModBlocks.GOJI_BERRY_BUSH.get(), itemProperties("goji_berries", new Item.Properties()).food(ModFoods.GOJI_BERRIES)));

    public static final DeferredHolder<Item, Item> DAFFODIL_WOOL_ITEM = ITEMS.register("daffodil_wool",
            () -> new BlockItem(ModBlocks.DAFFODIL_WOOL_BLOCK.get(), itemProperties("daffodil_wool", new Item.Properties())));
    public static final DeferredHolder<Item, Item> PLUM_WOOL_ITEM = ITEMS.register("plum_wool",
            () -> new BlockItem(ModBlocks.PLUM_WOOL_BLOCK.get(), itemProperties("plum_wool", new Item.Properties())));
    public static final DeferredHolder<Item, Item> BURGUNDY_WOOL_ITEM = ITEMS.register("burgundy_wool",
            () -> new BlockItem(ModBlocks.BURGUNDY_WOOL_BLOCK.get(), itemProperties("burgundy_wool", new Item.Properties())));
    public static final DeferredHolder<Item, Item> SCARLET_WOOL_ITEM = ITEMS.register("scarlet_wool",
            () -> new BlockItem(ModBlocks.SCARLET_WOOL_BLOCK.get(), itemProperties("scarlet_wool", new Item.Properties())));
    public static final DeferredHolder<Item, Item> MINT_GREEN_WOOL_ITEM = ITEMS.register("mint_green_wool",
            () -> new BlockItem(ModBlocks.MINT_GREEN_WOOL_BLOCK.get(), itemProperties("mint_green_wool", new Item.Properties())));
    public static final DeferredHolder<Item, Item> CORAL_WOOL_ITEM = ITEMS.register("coral_wool",
            () -> new BlockItem(ModBlocks.CORAL_WOOL_BLOCK.get(), itemProperties("coral_wool", new Item.Properties())));

    public static final DeferredHolder<Item, Item> DAFFODIL_WOOL_SLAB_ITEM = ITEMS.register("daffodil_wool_slab",
            () -> new BlockItem(ModBlocks.DAFFODIL_WOOL_SLAB.get(), itemProperties("daffodil_wool_slab", new Item.Properties())));
    public static final DeferredHolder<Item, Item> BURGUNDY_WOOL_SLAB_ITEM = ITEMS.register("burgundy_wool_slab",
            () -> new BlockItem(ModBlocks.BURGUNDY_WOOL_SLAB.get(), itemProperties("burgundy_wool_slab", new Item.Properties())));
    public static final DeferredHolder<Item, Item> SCARLET_WOOL_SLAB_ITEM = ITEMS.register("scarlet_wool_slab",
            () -> new BlockItem(ModBlocks.SCARLET_WOOL_SLAB.get(), itemProperties("scarlet_wool_slab", new Item.Properties())));
    public static final DeferredHolder<Item, Item> PLUM_WOOL_SLAB_ITEM = ITEMS.register("plum_wool_slab",
            () -> new BlockItem(ModBlocks.PLUM_WOOL_SLAB.get(), itemProperties("plum_wool_slab", new Item.Properties())));
    public static final DeferredHolder<Item, Item> MINT_GREEN_WOOL_SLAB_ITEM = ITEMS.register("mint_green_wool_slab",
            () -> new BlockItem(ModBlocks.MINT_GREEN_WOOL_SLAB.get(), itemProperties("mint_green_wool_slab", new Item.Properties())));
    public static final DeferredHolder<Item, Item> CORAL_WOOL_SLAB_ITEM = ITEMS.register("coral_wool_slab",
            () -> new BlockItem(ModBlocks.CORAL_WOOL_SLAB.get(), itemProperties("coral_wool_slab", new Item.Properties())));

    public static final DeferredHolder<Item, Item> DAFFODIL_WOOL_STAIRS_ITEM = ITEMS.register("daffodil_wool_stairs",
            () -> new BlockItem(ModBlocks.DAFFODIL_WOOL_STAIRS.get(), itemProperties("daffodil_wool_stairs", new Item.Properties())));
    public static final DeferredHolder<Item, Item> BURGUNDY_WOOL_STAIRS_ITEM = ITEMS.register("burgundy_wool_stairs",
            () -> new BlockItem(ModBlocks.BURGUNDY_WOOL_STAIRS.get(), itemProperties("burgundy_wool_stairs", new Item.Properties())));
    public static final DeferredHolder<Item, Item> SCARLET_WOOL_STAIRS_ITEM = ITEMS.register("scarlet_wool_stairs",
            () -> new BlockItem(ModBlocks.SCARLET_WOOL_STAIRS.get(), itemProperties("scarlet_wool_stairs", new Item.Properties())));
    public static final DeferredHolder<Item, Item> PLUM_WOOL_STAIRS_ITEM = ITEMS.register("plum_wool_stairs",
            () -> new BlockItem(ModBlocks.PLUM_WOOL_STAIRS.get(), itemProperties("plum_wool_stairs", new Item.Properties())));
    public static final DeferredHolder<Item, Item> MINT_GREEN_WOOL_STAIRS_ITEM = ITEMS.register("mint_green_wool_stairs",
            () -> new BlockItem(ModBlocks.MINT_GREEN_WOOL_STAIRS.get(), itemProperties("mint_green_wool_stairs", new Item.Properties())));
    public static final DeferredHolder<Item, Item> CORAL_WOOL_STAIRS_ITEM = ITEMS.register("coral_wool_stairs",
            () -> new BlockItem(ModBlocks.CORAL_WOOL_STAIRS.get(), itemProperties("coral_wool_stairs", new Item.Properties())));

    public static final DeferredHolder<Item, Item> DAFFODIL_STAINED_GLASS_ITEM = ITEMS.register("daffodil_stained_glass",
            () -> new BlockItem(ModBlocks.DAFFODIL_STAINED_GLASS.get(), itemProperties("daffodil_stained_glass", new Item.Properties())));
    public static final DeferredHolder<Item, Item> BURGUNDY_STAINED_GLASS_ITEM = ITEMS.register("burgundy_stained_glass",
            () -> new BlockItem(ModBlocks.BURGUNDY_STAINED_GLASS.get(), itemProperties("burgundy_stained_glass", new Item.Properties())));
    public static final DeferredHolder<Item, Item> SCARLET_STAINED_GLASS_ITEM = ITEMS.register("scarlet_stained_glass",
            () -> new BlockItem(ModBlocks.SCARLET_STAINED_GLASS.get(), itemProperties("scarlet_stained_glass", new Item.Properties())));
    public static final DeferredHolder<Item, Item> PLUM_STAINED_GLASS_ITEM = ITEMS.register("plum_stained_glass",
            () -> new BlockItem(ModBlocks.PLUM_STAINED_GLASS.get(), itemProperties("plum_stained_glass", new Item.Properties())));
    public static final DeferredHolder<Item, Item> MINT_GREEN_STAINED_GLASS_ITEM = ITEMS.register("mint_green_stained_glass",
            () -> new BlockItem(ModBlocks.MINT_GREEN_STAINED_GLASS.get(), itemProperties("mint_green_stained_glass", new Item.Properties())));
    public static final DeferredHolder<Item, Item> CORAL_STAINED_GLASS_ITEM = ITEMS.register("coral_stained_glass",
            () -> new BlockItem(ModBlocks.CORAL_STAINED_GLASS.get(), itemProperties("coral_stained_glass", new Item.Properties())));

    public static final DeferredHolder<Item, Item> DAFFODIL_STAINED_GLASS_PANE_ITEM = ITEMS.register("daffodil_stained_glass_pane",
            () -> new BlockItem(ModBlocks.DAFFODIL_STAINED_GLASS_PANE.get(), itemProperties("daffodil_stained_glass_pane", new Item.Properties())));
    public static final DeferredHolder<Item, Item> BURGUNDY_STAINED_GLASS_PANE_ITEM = ITEMS.register("burgundy_stained_glass_pane",
            () -> new BlockItem(ModBlocks.BURGUNDY_STAINED_GLASS_PANE.get(), itemProperties("burgundy_stained_glass_pane", new Item.Properties())));
    public static final DeferredHolder<Item, Item> SCARLET_STAINED_GLASS_PANE_ITEM = ITEMS.register("scarlet_stained_glass_pane",
            () -> new BlockItem(ModBlocks.SCARLET_STAINED_GLASS_PANE.get(), itemProperties("scarlet_stained_glass_pane", new Item.Properties())));
    public static final DeferredHolder<Item, Item> PLUM_STAINED_GLASS_PANE_ITEM = ITEMS.register("plum_stained_glass_pane",
            () -> new BlockItem(ModBlocks.PLUM_STAINED_GLASS_PANE.get(), itemProperties("plum_stained_glass_pane", new Item.Properties())));
    public static final DeferredHolder<Item, Item> MINT_GREEN_STAINED_GLASS_PANE_ITEM = ITEMS.register("mint_green_stained_glass_pane",
            () -> new BlockItem(ModBlocks.MINT_GREEN_STAINED_GLASS_PANE.get(), itemProperties("mint_green_stained_glass_pane", new Item.Properties())));
    public static final DeferredHolder<Item, Item> CORAL_STAINED_GLASS_PANE_ITEM = ITEMS.register("coral_stained_glass_pane",
            () -> new BlockItem(ModBlocks.CORAL_STAINED_GLASS_PANE.get(), itemProperties("coral_stained_glass_pane", new Item.Properties())));

    public static final DeferredHolder<Item, Item> DAFFODIL_CANDLE_ITEM = ITEMS.register("daffodil_candle",
            () -> new BlockItem(ModBlocks.DAFFODIL_CANDLE.get(), itemProperties("daffodil_candle", new Item.Properties())));
    public static final DeferredHolder<Item, Item> BURGUNDY_CANDLE_ITEM = ITEMS.register("burgundy_candle",
            () -> new BlockItem(ModBlocks.BURGUNDY_CANDLE.get(), itemProperties("burgundy_candle", new Item.Properties())));
    public static final DeferredHolder<Item, Item> SCARLET_CANDLE_ITEM = ITEMS.register("scarlet_candle",
            () -> new BlockItem(ModBlocks.SCARLET_CANDLE.get(), itemProperties("scarlet_candle", new Item.Properties())));
    public static final DeferredHolder<Item, Item> PLUM_CANDLE_ITEM = ITEMS.register("plum_candle",
            () -> new BlockItem(ModBlocks.PLUM_CANDLE.get(), itemProperties("plum_candle", new Item.Properties())));
    public static final DeferredHolder<Item, Item> MINT_GREEN_CANDLE_ITEM = ITEMS.register("mint_green_candle",
            () -> new BlockItem(ModBlocks.MINT_GREEN_CANDLE.get(), itemProperties("mint_green_candle", new Item.Properties())));
    public static final DeferredHolder<Item, Item> CORAL_CANDLE_ITEM = ITEMS.register("coral_candle",
            () -> new BlockItem(ModBlocks.CORAL_CANDLE.get(), itemProperties("coral_candle", new Item.Properties())));

    public static final DeferredHolder<Item, Item> DAFFODIL_SHULKER_BOX = ITEMS.register("daffodil_shulker_box",
            () -> new BlockItem(ModBlocks.DAFFODIL_SHULKER_BOX.get(), shulkerBoxProperties("daffodil_shulker_box", CustomDyeColors.DAFFODIL.getVanillaCarrier())));
    public static final DeferredHolder<Item, Item> BURGUNDY_SHULKER_BOX = ITEMS.register("burgundy_shulker_box",
            () -> new BlockItem(ModBlocks.BURGUNDY_SHULKER_BOX.get(), shulkerBoxProperties("burgundy_shulker_box", CustomDyeColors.BURGUNDY.getVanillaCarrier())));
    public static final DeferredHolder<Item, Item> SCARLET_SHULKER_BOX = ITEMS.register("scarlet_shulker_box",
            () -> new BlockItem(ModBlocks.SCARLET_SHULKER_BOX.get(), shulkerBoxProperties("scarlet_shulker_box", CustomDyeColors.SCARLET.getVanillaCarrier())));
    public static final DeferredHolder<Item, Item> PLUM_SHULKER_BOX = ITEMS.register("plum_shulker_box",
            () -> new BlockItem(ModBlocks.PLUM_SHULKER_BOX.get(), shulkerBoxProperties("plum_shulker_box", CustomDyeColors.PLUM.getVanillaCarrier())));
    public static final DeferredHolder<Item, Item> MINT_GREEN_SHULKER_BOX = ITEMS.register("mint_green_shulker_box",
            () -> new BlockItem(ModBlocks.MINT_GREEN_SHULKER_BOX.get(), shulkerBoxProperties("mint_green_shulker_box", CustomDyeColors.MINT_GREEN.getVanillaCarrier())));
    public static final DeferredHolder<Item, Item> CORAL_SHULKER_BOX = ITEMS.register("coral_shulker_box",
            () -> new BlockItem(ModBlocks.CORAL_SHULKER_BOX.get(), shulkerBoxProperties("coral_shulker_box", CustomDyeColors.CORAL.getVanillaCarrier())));

    public static final DeferredHolder<Item, Item> DAFFODIL_CARPET_ITEM = ITEMS.register("daffodil_carpet",
            () -> new BlockItem(ModBlocks.DAFFODIL_CARPET_BLOCK.get(), llamaCarpetProperties("daffodil_carpet")));
    public static final DeferredHolder<Item, Item> PLUM_CARPET_ITEM = ITEMS.register("plum_carpet",
            () -> new BlockItem(ModBlocks.PLUM_CARPET_BLOCK.get(), llamaCarpetProperties("plum_carpet")));
    public static final DeferredHolder<Item, Item> BURGUNDY_CARPET_ITEM = ITEMS.register("burgundy_carpet",
            () -> new BlockItem(ModBlocks.BURGUNDY_CARPET_BLOCK.get(), llamaCarpetProperties("burgundy_carpet")));
    public static final DeferredHolder<Item, Item> SCARLET_CARPET_ITEM = ITEMS.register("scarlet_carpet",
            () -> new BlockItem(ModBlocks.SCARLET_CARPET_BLOCK.get(), llamaCarpetProperties("scarlet_carpet")));
    public static final DeferredHolder<Item, Item> MINT_GREEN_CARPET_ITEM = ITEMS.register("mint_green_carpet",
            () -> new BlockItem(ModBlocks.MINT_GREEN_CARPET_BLOCK.get(), llamaCarpetProperties("mint_green_carpet")));
    public static final DeferredHolder<Item, Item> CORAL_CARPET_ITEM = ITEMS.register("coral_carpet",
            () -> new BlockItem(ModBlocks.CORAL_CARPET_BLOCK.get(), llamaCarpetProperties("coral_carpet")));

    public static final DeferredHolder<Item, Item> DAFFODIL_BED_ITEM = ITEMS.register("daffodil_bed",
            () -> new ModBedItem(ModBlocks.DAFFODIL_BED.get(), itemProperties("daffodil_bed", new Item.Properties().stacksTo(1))));
    public static final DeferredHolder<Item, Item> PLUM_BED_ITEM = ITEMS.register("plum_bed",
            () -> new ModBedItem(ModBlocks.PLUM_BED.get(), itemProperties("plum_bed", new Item.Properties().stacksTo(1))));
    public static final DeferredHolder<Item, Item> BURGUNDY_BED_ITEM = ITEMS.register("burgundy_bed",
            () -> new ModBedItem(ModBlocks.BURGUNDY_BED.get(), itemProperties("burgundy_bed", new Item.Properties().stacksTo(1))));
    public static final DeferredHolder<Item, Item> SCARLET_BED = ITEMS.register("scarlet_bed",
            () -> new ModBedItem(ModBlocks.SCARLET_BED.get(), itemProperties("scarlet_bed", new Item.Properties().stacksTo(1))));
    public static final DeferredHolder<Item, Item> MINT_GREEN_BED_ITEM = ITEMS.register("mint_green_bed",
            () -> new ModBedItem(ModBlocks.MINT_GREEN_BED.get(), itemProperties("mint_green_bed", new Item.Properties().stacksTo(1))));
    public static final DeferredHolder<Item, Item> CORAL_BED_ITEM = ITEMS.register("coral_bed",
            () -> new ModBedItem(ModBlocks.CORAL_BED.get(), itemProperties("coral_bed", new Item.Properties().stacksTo(1))));


    public static final DeferredHolder<Item, Item> DAFFODIL_TERRACOTTA_ITEM = ITEMS.register("daffodil_terracotta",
            () -> new BlockItem(ModBlocks.DAFFODIL_TERRACOTTA.get(), itemProperties("daffodil_terracotta", new Item.Properties())));
    public static final DeferredHolder<Item, Item> PLUM_TERRACOTTA_ITEM = ITEMS.register("plum_terracotta",
            () -> new BlockItem(ModBlocks.PLUM_TERRACOTTA.get(), itemProperties("plum_terracotta", new Item.Properties())));
    public static final DeferredHolder<Item, Item> BURGUNDY_TERRACOTTA_ITEM = ITEMS.register("burgundy_terracotta",
            () -> new BlockItem(ModBlocks.BURGUNDY_TERRACOTTA.get(), itemProperties("burgundy_terracotta", new Item.Properties())));
    public static final DeferredHolder<Item, Item> SCARLET_TERRACOTTA_ITEM = ITEMS.register("scarlet_terracotta",
            () -> new BlockItem(ModBlocks.SCARLET_TERRACOTTA.get(), itemProperties("scarlet_terracotta", new Item.Properties())));
    public static final DeferredHolder<Item, Item> MINT_GREEN_TERRACOTTA_ITEM = ITEMS.register("mint_green_terracotta",
            () -> new BlockItem(ModBlocks.MINT_GREEN_TERRACOTTA.get(), itemProperties("mint_green_terracotta", new Item.Properties())));
    public static final DeferredHolder<Item, Item> CORAL_TERRACOTTA_ITEM = ITEMS.register("coral_terracotta",
            () -> new BlockItem(ModBlocks.CORAL_TERRACOTTA.get(), itemProperties("coral_terracotta", new Item.Properties())));

    public static final DeferredHolder<Item, Item> DAFFODIL_GLAZED_TERRACOTTA_ITEM = ITEMS.register("daffodil_glazed_terracotta",
            () -> new BlockItem(ModBlocks.DAFFODIL_GLAZED_TERRACOTTA.get(), itemProperties("daffodil_glazed_terracotta", new Item.Properties())));
    public static final DeferredHolder<Item, Item> PLUM_GLAZED_TERRACOTTA_ITEM = ITEMS.register("plum_glazed_terracotta",
            () -> new BlockItem(ModBlocks.PLUM_GLAZED_TERRACOTTA.get(), itemProperties("plum_glazed_terracotta", new Item.Properties())));
    public static final DeferredHolder<Item, Item> BURGUNDY_GLAZED_TERRACOTTA_ITEM = ITEMS.register("burgundy_glazed_terracotta",
            () -> new BlockItem(ModBlocks.BURGUNDY_GLAZED_TERRACOTTA.get(), itemProperties("burgundy_glazed_terracotta", new Item.Properties())));
    public static final DeferredHolder<Item, Item> SCARLET_GLAZED_TERRACOTTA_ITEM = ITEMS.register("scarlet_glazed_terracotta",
            () -> new BlockItem(ModBlocks.SCARLET_GLAZED_TERRACOTTA.get(), itemProperties("scarlet_glazed_terracotta", new Item.Properties())));
    public static final DeferredHolder<Item, Item> MINT_GREEN_GLAZED_TERRACOTTA_ITEM = ITEMS.register("mint_green_glazed_terracotta",
            () -> new BlockItem(ModBlocks.MINT_GREEN_GLAZED_TERRACOTTA.get(), itemProperties("mint_green_glazed_terracotta", new Item.Properties())));
    public static final DeferredHolder<Item, Item> CORAL_GLAZED_TERRACOTTA_ITEM = ITEMS.register("coral_glazed_terracotta",
            () -> new BlockItem(ModBlocks.CORAL_GLAZED_TERRACOTTA.get(), itemProperties("coral_glazed_terracotta", new Item.Properties())));

    public static final DeferredHolder<Item, Item> DAFFODIL_CONCRETE_ITEM = ITEMS.register("daffodil_concrete",
            () -> new BlockItem(ModBlocks.DAFFODIL_CONCRETE.get(), itemProperties("daffodil_concrete", new Item.Properties())));
    public static final DeferredHolder<Item, Item> PLUM_CONCRETE_ITEM = ITEMS.register("plum_concrete",
            () -> new BlockItem(ModBlocks.PLUM_CONCRETE.get(), itemProperties("plum_concrete", new Item.Properties())));
    public static final DeferredHolder<Item, Item> BURGUNDY_CONCRETE_ITEM = ITEMS.register("burgundy_concrete",
            () -> new BlockItem(ModBlocks.BURGUNDY_CONCRETE.get(), itemProperties("burgundy_concrete", new Item.Properties())));
    public static final DeferredHolder<Item, Item> SCARLET_CONCRETE_ITEM = ITEMS.register("scarlet_concrete",
            () -> new BlockItem(ModBlocks.SCARLET_CONCRETE.get(), itemProperties("scarlet_concrete", new Item.Properties())));
    public static final DeferredHolder<Item, Item> MINT_GREEN_CONCRETE_ITEM = ITEMS.register("mint_green_concrete",
            () -> new BlockItem(ModBlocks.MINT_GREEN_CONCRETE.get(), itemProperties("mint_green_concrete", new Item.Properties())));
    public static final DeferredHolder<Item, Item> CORAL_CONCRETE_ITEM = ITEMS.register("coral_concrete",
            () -> new BlockItem(ModBlocks.CORAL_CONCRETE.get(), itemProperties("coral_concrete", new Item.Properties())));

    public static final DeferredHolder<Item, Item> DAFFODIL_CONCRETE_POWDER_ITEM = ITEMS.register("daffodil_concrete_powder",
            () -> new BlockItem(ModBlocks.DAFFODIL_CONCRETE_POWDER.get(), itemProperties("daffodil_concrete_powder", new Item.Properties())));
    public static final DeferredHolder<Item, Item> PLUM_CONCRETE_POWDER_ITEM = ITEMS.register("plum_concrete_powder",
            () -> new BlockItem(ModBlocks.PLUM_CONCRETE_POWDER.get(), itemProperties("plum_concrete_powder", new Item.Properties())));
    public static final DeferredHolder<Item, Item> BURGUNDY_CONCRETE_POWDER_ITEM = ITEMS.register("burgundy_concrete_powder",
            () -> new BlockItem(ModBlocks.BURGUNDY_CONCRETE_POWDER.get(), itemProperties("burgundy_concrete_powder", new Item.Properties())));
    public static final DeferredHolder<Item, Item> SCARLET_CONCRETE_POWDER_ITEM = ITEMS.register("scarlet_concrete_powder",
            () -> new BlockItem(ModBlocks.SCARLET_CONCRETE_POWDER.get(), itemProperties("scarlet_concrete_powder", new Item.Properties())));
    public static final DeferredHolder<Item, Item> MINT_GREEN_CONCRETE_POWDER_ITEM = ITEMS.register("mint_green_concrete_powder",
            () -> new BlockItem(ModBlocks.MINT_GREEN_CONCRETE_POWDER.get(), itemProperties("mint_green_concrete_powder", new Item.Properties())));
    public static final DeferredHolder<Item, Item> CORAL_CONCRETE_POWDER_ITEM = ITEMS.register("coral_concrete_powder",
            () -> new BlockItem(ModBlocks.CORAL_CONCRETE_POWDER.get(), itemProperties("coral_concrete_powder", new Item.Properties())));

    public static final ResourceKey<TrimMaterial> PERMAFROST = ResourceKey.create(
            Registries.TRIM_MATERIAL,
            Identifier.fromNamespaceAndPath("daffodil", "permafrost")
    );

    public static final DeferredHolder<Item, Item> PERMAFROST_BLOCK_ITEM = ITEMS.register("permafrost_block",
            () -> new BlockItem(ModBlocks.PERMAFROST_BLOCK.get(), itemProperties("permafrost_block", new Item.Properties())));
    public static final DeferredHolder<Item, Item> POLISHED_PERMAFROST_BLOCK = ITEMS.register("polished_permafrost",
            () -> new BlockItem(ModBlocks.POLISHED_PERMAFROST_BLOCK.get(), itemProperties("polished_permafrost", new Item.Properties())));
    public static final DeferredHolder<Item, Item> PERMAFROST_STAIRS = ITEMS.register("permafrost_stairs",
            () -> new BlockItem(ModBlocks.PERMAFROST_STAIRS.get(), itemProperties("permafrost_stairs", new Item.Properties())));
    public static final DeferredHolder<Item, Item> PERMAFROST_SLAB = ITEMS.register("permafrost_slab",
            () -> new BlockItem(ModBlocks.PERMAFROST_SLAB.get(), itemProperties("permafrost_slab", new Item.Properties())));
    public static final DeferredHolder<Item, Item> PERMAFROST_WALL = ITEMS.register("permafrost_wall",
            () -> new BlockItem(ModBlocks.PERMAFROST_WALL.get(), itemProperties("permafrost_wall", new Item.Properties())));
    public static final DeferredHolder<Item, Item> POLISHED_PERMAFROST_STAIRS = ITEMS.register("polished_permafrost_stairs",
            () -> new BlockItem(ModBlocks.POLISHED_PERMAFROST_STAIRS.get(), itemProperties("polished_permafrost_stairs", new Item.Properties())));
    public static final DeferredHolder<Item, Item> POLISHED_PERMAFROST_SLAB = ITEMS.register("polished_permafrost_slab",
            () -> new BlockItem(ModBlocks.POLISHED_PERMAFROST_SLAB.get(), itemProperties("polished_permafrost_slab", new Item.Properties())));
    public static final DeferredHolder<Item, Item> POLISHED_PERMAFROST_WALL = ITEMS.register("polished_permafrost_wall",
            () -> new BlockItem(ModBlocks.POLISHED_PERMAFROST_WALL.get(), itemProperties("polished_permafrost_wall", new Item.Properties())));
    public static final DeferredHolder<Item, Item> BUDDING_PERMAFROST_ITEM = ITEMS.register("budding_permafrost",
            () -> new BlockItem(ModBlocks.BUDDING_PERMAFROST_BLOCK.get(), itemProperties("budding_permafrost", new Item.Properties())));
    public static final DeferredHolder<Item, Item> SMALL_PERMAFROST_BUD_ITEM = ITEMS.register("small_permafrost_bud",
            () -> new BlockItem(ModBlocks.SMALL_PERMAFROST_BUD.get(), itemProperties("small_permafrost_bud", new Item.Properties())));
    public static final DeferredHolder<Item, Item> MEDIUM_PERMAFROST_BUD_ITEM = ITEMS.register("medium_permafrost_bud",
            () -> new BlockItem(ModBlocks.MEDIUM_PERMAFROST_BUD.get(), itemProperties("medium_permafrost_bud", new Item.Properties())));
    public static final DeferredHolder<Item, Item> LARGE_PERMAFROST_BUD_ITEM = ITEMS.register("large_permafrost_bud",
            () -> new BlockItem(ModBlocks.LARGE_PERMAFROST_BUD.get(), itemProperties("large_permafrost_bud", new Item.Properties())));
    public static final DeferredHolder<Item, Item> PERMAFROST_CLUSTER_ITEM = ITEMS.register("permafrost_cluster",
            () -> new BlockItem(ModBlocks.PERMAFROST_CLUSTER.get(), itemProperties("permafrost_cluster", new Item.Properties())));
    public static final DeferredHolder<Item, Item> PERMAFROST_SHARD = ITEMS.register("permafrost_shard",
            () -> new Item(itemProperties("permafrost_shard", new Item.Properties().trimMaterial(PERMAFROST))));

    public static final DeferredHolder<Item, Item> GLACIAL_LICHEN_ITEM = ITEMS.register("glacial_lichen",
            () -> new BlockItem(ModBlocks.GLACIAL_LICHEN.get(), itemProperties("glacial_lichen", new Item.Properties())));

    public static final DeferredHolder<Item, Item> CHARGED_GLOWSTONE_ITEM = ITEMS.register("charged_glowstone",
            () -> new BlockItem(ModBlocks.CHARGED_GLOWSTONE.get(), itemProperties("charged_glowstone", new Item.Properties())));
    public static final DeferredHolder<Item, Item> CHARGED_GLOWSTONE_BLOCK_ITEM = ITEMS.register("charged_glowstone_block",
            () -> new BlockItem(ModBlocks.CHARGED_GLOWSTONE_BLOCK.get(), itemProperties("charged_glowstone_block", new Item.Properties())));
    public static final DeferredHolder<Item, Item> CHARGED_GLOWSTONE_DUST = ITEMS.register("charged_glowstone_dust",
            () -> new BlockItem(ModBlocks.CHARGED_GLOWSTONE_WIRE.get(), itemProperties("charged_glowstone_dust", new Item.Properties())));
    public static final DeferredHolder<Item, Item> CHARGED_GLOWSTONE_REPEATER = ITEMS.register("charged_glowstone_repeater",
            () -> new BlockItem(ModBlocks.CHARGED_GLOWSTONE_REPEATER.get(), itemProperties("charged_glowstone_repeater", new Item.Properties())));
    public static final DeferredHolder<Item, Item> CHARGED_GLOWSTONE_COMPARATOR = ITEMS.register("charged_glowstone_comparator",
            () -> new BlockItem(ModBlocks.CHARGED_GLOWSTONE_COMPARATOR.get(), itemProperties("charged_glowstone_comparator", new Item.Properties())));
    public static final DeferredHolder<Item, Item> CHARGED_GLOWSTONE_LAMP = ITEMS.register("charged_glowstone_lamp",
            () -> new BlockItem(ModBlocks.CHARGED_GLOWSTONE_LAMP.get(), itemProperties("charged_glowstone_lamp", new Item.Properties())));
    public static final DeferredHolder<Item, Item> CHARGED_GLOWSTONE_TORCH = ITEMS.register("charged_glowstone_torch",
            () -> new ChargedGlowstoneTorchItem(ModBlocks.CHARGED_GLOWSTONE_TORCH.get(),
                    ModBlocks.CHARGED_GLOWSTONE_WALL_TORCH.get(),
                    itemProperties("charged_glowstone_torch", new Item.Properties())));
    public static final DeferredHolder<Item, Item> BLACKENED_CONDUIT = ITEMS.register("blackened_conduit",
            () -> new BlockItem(ModBlocks.BLACKENED_CONDUIT.get(), itemProperties("blackened_conduit", new Item.Properties())));
    public static final DeferredHolder<Item, Item> BLACKENED_HEART_OF_THE_SEA = ITEMS.register("blackened_heart_of_the_sea",
            () -> new Item(itemProperties("blackened_heart_of_the_sea", new Item.Properties())));

    public static final DeferredHolder<Item, Item> CARNATION_CORAL_BLOCK = ITEMS.register("carnation_coral_block",
            () -> new BlockItem(ModBlocks.CARNATION_CORAL_BLOCK.get(), itemProperties("carnation_coral_block", new Item.Properties())));
    public static final DeferredHolder<Item, Item> DEAD_CARNATION_CORAL_BLOCK = ITEMS.register("dead_carnation_coral_block",
            () -> new BlockItem(ModBlocks.DEAD_CARNATION_CORAL_BLOCK.get(), itemProperties("dead_carnation_coral_block", new Item.Properties())));
    public static final DeferredHolder<Item, Item> CARNATION_CORAL = ITEMS.register("carnation_coral",
            () -> new BlockItem(ModBlocks.CARNATION_CORAL.get(), itemProperties("carnation_coral", new Item.Properties())));
    public static final DeferredHolder<Item, Item> DEAD_CARNATION_CORAL = ITEMS.register("dead_carnation_coral",
            () -> new BlockItem(ModBlocks.DEAD_CARNATION_CORAL.get(), itemProperties("dead_carnation_coral", new Item.Properties())));
    public static final DeferredHolder<Item, Item> CARNATION_CORAL_FAN = ITEMS.register("carnation_coral_fan",
            () -> new StandingAndWallBlockItem(ModBlocks.CARNATION_CORAL_FAN.get(), ModBlocks.CARNATION_CORAL_WALL_FAN.get(), Direction.UP,
                    itemProperties("carnation_coral_fan", new Item.Properties())));
    public static final DeferredHolder<Item, Item> DEAD_CARNATION_CORAL_FAN = ITEMS.register("dead_carnation_coral_fan",
            () -> new StandingAndWallBlockItem(ModBlocks.DEAD_CARNATION_CORAL_FAN.get(), ModBlocks.DEAD_CARNATION_CORAL_WALL_FAN.get(), Direction.UP,
                    itemProperties("dead_carnation_coral_fan", new Item.Properties())));

    public static final DeferredHolder<Item, Item> MONTIPORA_CORAL_BLOCK = ITEMS.register("montipora_coral_block",
            () -> new BlockItem(ModBlocks.MONTIPORA_CORAL_BLOCK.get(), itemProperties("montipora_coral_block", new Item.Properties())));
    public static final DeferredHolder<Item, Item> DEAD_MONTIPORA_CORAL_BLOCK = ITEMS.register("dead_montipora_coral_block",
            () -> new BlockItem(ModBlocks.DEAD_MONTIPORA_CORAL_BLOCK.get(), itemProperties("dead_montipora_coral_block", new Item.Properties())));
    public static final DeferredHolder<Item, Item> MONTIPORA_CORAL = ITEMS.register("montipora_coral",
            () -> new BlockItem(ModBlocks.MONTIPORA_CORAL.get(), itemProperties("montipora_coral", new Item.Properties())));
    public static final DeferredHolder<Item, Item> DEAD_MONTIPORA_CORAL = ITEMS.register("dead_montipora_coral",
            () -> new BlockItem(ModBlocks.DEAD_MONTIPORA_CORAL.get(), itemProperties("dead_montipora_coral", new Item.Properties())));
    public static final DeferredHolder<Item, Item> MONTIPORA_CORAL_FAN = ITEMS.register("montipora_coral_fan",
            () -> new StandingAndWallBlockItem(ModBlocks.MONTIPORA_CORAL_FAN.get(), ModBlocks.MONTIPORA_CORAL_WALL_FAN.get(), Direction.UP,
                    itemProperties("montipora_coral_fan", new Item.Properties())));
    public static final DeferredHolder<Item, Item> DEAD_MONTIPORA_CORAL_FAN = ITEMS.register("dead_montipora_coral_fan",
            () -> new StandingAndWallBlockItem(ModBlocks.DEAD_MONTIPORA_CORAL_FAN.get(), ModBlocks.DEAD_MONTIPORA_CORAL_WALL_FAN.get(), Direction.UP,
                    itemProperties("dead_montipora_coral_fan", new Item.Properties())));

    public static final DeferredHolder<Item, Item> SEA_WHIP_CORAL_BLOCK = ITEMS.register("sea_whip_coral_block",
            () -> new BlockItem(ModBlocks.SEA_WHIP_CORAL_BLOCK.get(), itemProperties("sea_whip_coral_block", new Item.Properties())));
    public static final DeferredHolder<Item, Item> DEAD_SEA_WHIP_CORAL_BLOCK = ITEMS.register("dead_sea_whip_coral_block",
            () -> new BlockItem(ModBlocks.DEAD_SEA_WHIP_CORAL_BLOCK.get(), itemProperties("dead_sea_whip_coral_block", new Item.Properties())));
    public static final DeferredHolder<Item, Item> SEA_WHIP_CORAL = ITEMS.register("sea_whip_coral",
            () -> new BlockItem(ModBlocks.SEA_WHIP_CORAL.get(), itemProperties("sea_whip_coral", new Item.Properties())));
    public static final DeferredHolder<Item, Item> DEAD_SEA_WHIP_CORAL = ITEMS.register("dead_sea_whip_coral",
            () -> new BlockItem(ModBlocks.DEAD_SEA_WHIP_CORAL.get(), itemProperties("dead_sea_whip_coral", new Item.Properties())));
    public static final DeferredHolder<Item, Item> SEA_WHIP_CORAL_FAN = ITEMS.register("sea_whip_coral_fan",
            () -> new StandingAndWallBlockItem(ModBlocks.SEA_WHIP_CORAL_FAN.get(), ModBlocks.SEA_WHIP_CORAL_WALL_FAN.get(), Direction.UP,
                    itemProperties("sea_whip_coral_fan", new Item.Properties())));
    public static final DeferredHolder<Item, Item> DEAD_SEA_WHIP_CORAL_FAN = ITEMS.register("dead_sea_whip_coral_fan",
            () -> new StandingAndWallBlockItem(ModBlocks.DEAD_SEA_WHIP_CORAL_FAN.get(), ModBlocks.DEAD_SEA_WHIP_CORAL_WALL_FAN.get(), Direction.UP,
                    itemProperties("dead_sea_whip_coral_fan", new Item.Properties())));

    public static final DeferredHolder<Item, Item> SUN_CORAL_BLOCK = ITEMS.register("sun_coral_block",
            () -> new BlockItem(ModBlocks.SUN_CORAL_BLOCK.get(), itemProperties("sun_coral_block", new Item.Properties())));
    public static final DeferredHolder<Item, Item> DEAD_SUN_CORAL_BLOCK = ITEMS.register("dead_sun_coral_block",
            () -> new BlockItem(ModBlocks.DEAD_SUN_CORAL_BLOCK.get(), itemProperties("dead_sun_coral_block", new Item.Properties())));
    public static final DeferredHolder<Item, Item> SUN_CORAL = ITEMS.register("sun_coral",
            () -> new BlockItem(ModBlocks.SUN_CORAL.get(), itemProperties("sun_coral", new Item.Properties())));
    public static final DeferredHolder<Item, Item> DEAD_SUN_CORAL = ITEMS.register("dead_sun_coral",
            () -> new BlockItem(ModBlocks.DEAD_SUN_CORAL.get(), itemProperties("dead_sun_coral", new Item.Properties())));
    public static final DeferredHolder<Item, Item> SUN_CORAL_FAN = ITEMS.register("sun_coral_fan",
            () -> new StandingAndWallBlockItem(ModBlocks.SUN_CORAL_FAN.get(), ModBlocks.SUN_CORAL_WALL_FAN.get(), Direction.UP,
                    itemProperties("sun_coral_fan", new Item.Properties())));
    public static final DeferredHolder<Item, Item> DEAD_SUN_CORAL_FAN = ITEMS.register("dead_sun_coral_fan",
            () -> new StandingAndWallBlockItem(ModBlocks.DEAD_SUN_CORAL_FAN.get(), ModBlocks.DEAD_SUN_CORAL_WALL_FAN.get(), Direction.UP,
                    itemProperties("dead_sun_coral_fan", new Item.Properties())));

    public static final DeferredHolder<Item, Item> CORAL_FIRE_LILY_ITEM = ITEMS.register("coral_fire_lily",
            () -> new BlockItem(ModBlocks.CORAL_FIRE_LILY_BLOCK.get(), itemProperties("coral_fire_lily", new Item.Properties())));
    public static final DeferredHolder<Item, Item> ORANGE_FIRE_LILY_ITEM = ITEMS.register("orange_fire_lily",
            () -> new BlockItem(ModBlocks.ORANGE_FIRE_LILY_BLOCK.get(), itemProperties("orange_fire_lily", new Item.Properties())));
    public static final DeferredHolder<Item, Item> DEAD_FIRE_LILY_ITEM = ITEMS.register("dead_fire_lily",
            () -> new BlockItem(ModBlocks.DEAD_FIRE_LILY_BLOCK.get(), itemProperties("dead_fire_lily", new Item.Properties())));

    public static final DeferredHolder<Item, Item> NETHER_TROPICAL_FISH_SPAWN_EGG = ITEMS.register("nether_tropical_fish_spawn_egg",
            () -> new CustomMultiSpawnEggItem(List.of(
                    () -> ModEntities.NETHER_TROPICAL_FISH.get()),
                    itemProperties("nether_tropical_fish_spawn_egg", new Item.Properties().stacksTo(16))));
    private static Item.Properties itemProperties(String name, Item.Properties properties) {
        return properties.setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MODID, name)));
    }
    public static final DeferredHolder<Item, Item> NETHER_TROPICAL_FISH_BUCKET = ITEMS.register("nether_tropical_fish_bucket",
            () -> new NetherTropicalFishBucketItem(cookingFuelProperties("nether_tropical_fish_bucket",
                    new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1).component(DataComponents.BUCKET_ENTITY_DATA,
                            CustomData.EMPTY).dispensed(DispenseBehaviorIds.FILLED_BUCKET), 20_000)));

    private static Item.Properties cookingFuelProperties(String name, Item.Properties properties, int burnTime) {
        return itemProperties(name, properties.component(DataComponents.COOKING_FUEL,
                new CookingFuel(new ResolvableInt.Constant(burnTime),
                        ResolvableFloat.fromKey(ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER))));
    }

    private static Item.Properties harnessProperties(String name) {
        ResourceKey<EquipmentAsset> assetId = ResourceKey.create(EquipmentAssets.ROOT_ID,
                Identifier.fromNamespaceAndPath(MODID, name));
        Equippable equippable = Equippable.builder(EquipmentSlot.BODY)
                .setEquipSound(SoundEvents.HARNESS_EQUIP)
                .setAsset(assetId)
                .setAllowedEntities(HolderSet.direct(BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(EntityTypes.HAPPY_GHAST)))
                .setEquipOnInteract(true)
                .setCanBeSheared(true)
                .setShearingSound(SoundEvents.HARNESS_UNEQUIP)
                .build();
        return itemProperties(name, new Item.Properties().stacksTo(1)
                .component(DataComponents.EQUIPPABLE, equippable));
    }

    private static Item.Properties llamaCarpetProperties(String name) {
        ResourceKey<EquipmentAsset> assetId = ResourceKey.create(EquipmentAssets.ROOT_ID,
                Identifier.fromNamespaceAndPath(MODID, name));
        Equippable equippable = Equippable.builder(EquipmentSlot.BODY)
                .setEquipSound(SoundEvents.LLAMA_SWAG)
                .setAsset(assetId)
                .setAllowedEntities(EntityTypes.LLAMA, EntityTypes.TRADER_LLAMA)
                .setEquipOnInteract(true)
                .setCanBeSheared(true)
                .setShearingSound(SoundEvents.LLAMA_CARPET_UNEQUIP)
                .build();
        return itemProperties(name, new Item.Properties()
                .component(DataComponents.EQUIPPABLE, equippable));
    }

    private static Item.Properties cushionProperties(String name, DyeColor carrierColor) {
        return itemProperties(name, new Item.Properties().stacksTo(16)
                .component(DataComponents.CUSHION_COLOR, carrierColor));
    }

    private static Item.Properties bundleProperties(String name) {
        return itemProperties(name, new Item.Properties().stacksTo(1)
                .component(DataComponents.BUNDLE_CONTENTS, BundleContents.EMPTY));
    }

    private static Item.Properties shulkerBoxProperties(String name, DyeColor carrierColor) {
        return itemProperties(name, new Item.Properties().stacksTo(1)
                .component(DataComponents.SHULKER_COLOR, carrierColor));
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
