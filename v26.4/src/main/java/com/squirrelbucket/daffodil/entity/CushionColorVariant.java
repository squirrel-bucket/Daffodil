package com.squirrelbucket.daffodil.entity;

import com.squirrelbucket.daffodil.core.ModItems;
import com.squirrelbucket.daffodil.core.ModBlocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;

public enum CushionColorVariant {
    DAFFODIL("daffodil", DyeColor.YELLOW),
    BURGUNDY("burgundy", DyeColor.BROWN),
    SCARLET("scarlet", DyeColor.RED),
    PLUM("plum", DyeColor.PURPLE),
    MINT_GREEN("mint_green", DyeColor.LIME),
    CORAL("coral", DyeColor.ORANGE);

    private static final CushionColorVariant[] VALUES = values();

    private final String name;
    private final DyeColor carrierColor;

    CushionColorVariant(String name, DyeColor carrierColor) {
        this.name = name;
        this.carrierColor = carrierColor;
    }

    public String getName() {
        return this.name;
    }

    public DyeColor getCarrierColor() {
        return this.carrierColor;
    }

    public Item getItem() {
        return switch (this) {
            case DAFFODIL -> ModItems.DAFFODIL_CUSHION.get();
            case BURGUNDY -> ModItems.BURGUNDY_CUSHION.get();
            case SCARLET -> ModItems.SCARLET_CUSHION.get();
            case PLUM -> ModItems.PLUM_CUSHION.get();
            case MINT_GREEN -> ModItems.MINT_GREEN_CUSHION.get();
            case CORAL -> ModItems.CORAL_CUSHION.get();
        };
    }

    public Block getWoolBlock() {
        return switch (this) {
            case DAFFODIL -> ModBlocks.DAFFODIL_WOOL_BLOCK.get();
            case BURGUNDY -> ModBlocks.BURGUNDY_WOOL_BLOCK.get();
            case SCARLET -> ModBlocks.SCARLET_WOOL_BLOCK.get();
            case PLUM -> ModBlocks.PLUM_WOOL_BLOCK.get();
            case MINT_GREEN -> ModBlocks.MINT_GREEN_WOOL_BLOCK.get();
            case CORAL -> ModBlocks.CORAL_WOOL_BLOCK.get();
        };
    }

    public static CushionColorVariant byId(int id) {
        return id >= 0 && id < VALUES.length ? VALUES[id] : DAFFODIL;
    }
}