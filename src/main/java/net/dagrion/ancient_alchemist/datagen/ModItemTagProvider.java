package net.dagrion.ancient_alchemist.datagen;

import net.dagrion.ancient_alchemist.AncientAlchemist;
import net.dagrion.ancient_alchemist.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends ItemTagsProvider {
    public ModItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
                              CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, AncientAlchemist.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(Tags.Items.NUGGETS)
                .add(ModItems.DIAMOND_SHARD.get())
                .add(ModItems.NETHERITE_NUGGET.get())
                .add(ModItems.NETHER_STAR_SHARD.get())
        ;
        tag(Tags.Items.INGOTS)
                .add(ModItems.BLOODSTAINED_INGOT.get())
                .add(ModItems.NETHERTEAR_INGOT.get())
                .add(ModItems.SCULKASSIMILATED_INGOT.get())
                .add(ModItems.VOIDINFUSED_INGOT.get())
                .add(ModItems.WHITE_GOLD_INGOT.get())
                .add(ModItems.OXIDIZED_COPPER_INGOT.get())
        ;
        tag(Tags.Items.INGOTS_COPPER)
                .add(ModItems.OXIDIZED_COPPER_INGOT.get())
        ;



        tag(ItemTags.BEACON_PAYMENT_ITEMS)
                .add(ModItems.BLOODSTAINED_INGOT.get())
                .add(ModItems.NETHERTEAR_INGOT.get())
                .add(ModItems.SCULKASSIMILATED_INGOT.get())
                .add(ModItems.VOIDINFUSED_INGOT.get())
                .add(ModItems.WHITE_GOLD_INGOT.get())
                .add(ModItems.OXIDIZED_COPPER_INGOT.get())
        ;
    }
}
