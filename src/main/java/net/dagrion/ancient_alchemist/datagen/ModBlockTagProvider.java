package net.dagrion.ancient_alchemist.datagen;

import net.dagrion.ancient_alchemist.AncientAlchemist;
import net.dagrion.ancient_alchemist.block.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider {
    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, AncientAlchemist.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        this.tag(BlockTags.MINEABLE_WITH_AXE)
                .add(ModBlocks.GOLDSMITHS_WORKBENCH.get());

        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.BLOODSTAINED_BLOCK.get())
                .add(ModBlocks.NETHERTEAR_BLOCK.get())
                .add(ModBlocks.SCULKASSIMILATED_BLOCK.get())
                .add(ModBlocks.VOIDINFUSED_BLOCK.get())
                .add(ModBlocks.ALTAR.get())
                .add(ModBlocks.PEDESTAL.get())
                .add(ModBlocks.OREPRINTER.get())
        ;
        tag(BlockTags.MINEABLE_WITH_AXE)
        ;
        tag(BlockTags.NEEDS_STONE_TOOL)
                .add(ModBlocks.ALTAR.get())
                .add(ModBlocks.PEDESTAL.get())
        ;
        tag(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(ModBlocks.BLOODSTAINED_BLOCK.get())
                .add(ModBlocks.NETHERTEAR_BLOCK.get())
                .add(ModBlocks.SCULKASSIMILATED_BLOCK.get())
                .add(ModBlocks.VOIDINFUSED_BLOCK.get())
                .add(ModBlocks.OREPRINTER.get())
        ;

        tag(BlockTags.BEACON_BASE_BLOCKS)
                .add(ModBlocks.BLOODSTAINED_BLOCK.get())
                .add(ModBlocks.NETHERTEAR_BLOCK.get())
                .add(ModBlocks.SCULKASSIMILATED_BLOCK.get())
                .add(ModBlocks.VOIDINFUSED_BLOCK.get())
        ;
    }
}
