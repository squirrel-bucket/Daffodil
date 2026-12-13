package com.squirrelbucket.daffodil;

import com.squirrelbucket.daffodil.core.ModBlockEntities;
import com.squirrelbucket.daffodil.core.ModBlocks;
import com.squirrelbucket.daffodil.core.ModCreativeTabs;
import com.squirrelbucket.daffodil.core.ModEntities;
import com.squirrelbucket.daffodil.core.ModItems;
import com.squirrelbucket.daffodil.core.ModMapDecorationTypes;
import com.squirrelbucket.daffodil.core.ModAttachments;
import com.squirrelbucket.daffodil.core.ModSounds;
import com.squirrelbucket.daffodil.gametest.CustomBannerPatternColorRegressionTest;
import com.squirrelbucket.daffodil.gametest.CustomCollarColorRegressionTest;
import com.squirrelbucket.daffodil.gametest.CushionFunctionalityRegressionTest;
import com.squirrelbucket.daffodil.gametest.CandleFunctionalityRegressionTest;
import com.squirrelbucket.daffodil.gametest.ChargedGlowstoneRegressionTest;
import com.squirrelbucket.daffodil.gametest.ChargedGlowstoneWorldgenRegressionTest;
import com.squirrelbucket.daffodil.gametest.ShulkerFunctionalityRegressionTest;
import com.squirrelbucket.daffodil.gametest.HarnessFunctionalityRegressionTest;
import com.squirrelbucket.daffodil.gametest.LlamaCarpetFunctionalityRegressionTest;
import com.squirrelbucket.daffodil.gametest.FireworkColorRegressionTest;
import com.squirrelbucket.daffodil.gametest.LeatherArmorDyeRegressionTest;
import com.squirrelbucket.daffodil.gametest.BundleAndSignDyeRegressionTest;
import com.squirrelbucket.daffodil.gametest.SheepColorRegressionTest;
import com.squirrelbucket.daffodil.core.customBlocks.PermafrostFunctionalityRegressionTest;
import com.squirrelbucket.daffodil.gametest.GlacialLichenFunctionalityRegressionTest;
import com.squirrelbucket.daffodil.gametest.MusicDiscFunctionalityRegressionTest;
import com.squirrelbucket.daffodil.gametest.PowderSnowAdvancementRegressionTest;
import com.squirrelbucket.daffodil.mixin.ChargedGlowstoneComparatorMixin;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

import java.util.HashSet;
import java.util.Set;

@Mod(Daffodil.MODID)
public class Daffodil {
    public static final String MODID = "daffodil";

    public Daffodil(IEventBus modEventBus, ModContainer modContainer) {
        ModAttachments.register(modEventBus);
        ModSounds.register(modEventBus);
        // Attach dependencies in registry order so dependent holders are bound before
        // block entities and block items resolve them during their registration event.
        ModBlocks.register(modEventBus);
        ModEntities.ENTITY_TYPES.register(modEventBus);
        ModBlockEntities.BLOCK_ENTITIES.register(modEventBus);
        ModItems.register(modEventBus);
        ModMapDecorationTypes.TYPES.register(modEventBus);
        ModCreativeTabs.register(modEventBus);
        modEventBus.addListener(this::addCreative);
        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(CustomBannerPatternColorRegressionTest::register);
        modEventBus.addListener(CustomCollarColorRegressionTest::register);
        modEventBus.addListener(CushionFunctionalityRegressionTest::register);
        modEventBus.addListener(CandleFunctionalityRegressionTest::register);
        modEventBus.addListener(ChargedGlowstoneRegressionTest::register);
        modEventBus.addListener(ChargedGlowstoneWorldgenRegressionTest::register);
        modEventBus.addListener(ShulkerFunctionalityRegressionTest::register);
        modEventBus.addListener(HarnessFunctionalityRegressionTest::register);
        modEventBus.addListener(LlamaCarpetFunctionalityRegressionTest::register);
        modEventBus.addListener(FireworkColorRegressionTest::register);
        modEventBus.addListener(LeatherArmorDyeRegressionTest::register);
        modEventBus.addListener(BundleAndSignDyeRegressionTest::register);
        modEventBus.addListener(SheepColorRegressionTest::register);
        modEventBus.addListener(PermafrostFunctionalityRegressionTest::register);
        modEventBus.addListener(GlacialLichenFunctionalityRegressionTest::register);
        modEventBus.addListener(MusicDiscFunctionalityRegressionTest::register);
        modEventBus.addListener(PowderSnowAdvancementRegressionTest::register);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey().equals(ModCreativeTabs.DAFFODIL_TAB_KEY)) {
            ModItems.ITEMS.getEntries().forEach(item -> event.accept(item.get()));
        }
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            ChargedGlowstoneComparatorMixin accessor = (ChargedGlowstoneComparatorMixin)(Object)BlockEntityTypes.COMPARATOR;
            Set<Block> validBlocks = new HashSet<>(accessor.daffodil$getValidBlocks());
            validBlocks.add(ModBlocks.CHARGED_GLOWSTONE_COMPARATOR.get());
            accessor.daffodil$setValidBlocks(Set.copyOf(validBlocks));
        });
    }
}
