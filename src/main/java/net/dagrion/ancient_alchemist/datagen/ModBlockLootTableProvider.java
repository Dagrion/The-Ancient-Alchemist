package net.dagrion.ancient_alchemist.datagen;

import net.dagrion.ancient_alchemist.block.ModBlocks;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {
    protected ModBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        dropSelf(ModBlocks.BLOODSTAINED_BLOCK.get());
        dropSelf(ModBlocks.NETHERTEAR_BLOCK.get());
        dropSelf(ModBlocks.SCULKASSIMILATED_BLOCK.get());
        dropSelf(ModBlocks.VOIDINFUSED_BLOCK.get());

        dropSelf(ModBlocks.INFUSING_FORGE.get());
        dropSelf(ModBlocks.ALTAR.get());
        add(ModBlocks.PEDESTAL.get(), this::createDoorTable);
        dropSelf(ModBlocks.GOLDSMITHS_WORKBENCH.get());

        dropSelf(ModBlocks.OREPRINTER.get());

    }

    @Override
    protected @NotNull Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}
