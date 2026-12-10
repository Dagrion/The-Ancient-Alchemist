package net.dagrion.ancient_alchemist.datagen;

import net.dagrion.ancient_alchemist.AncientAlchemist;
import net.dagrion.ancient_alchemist.item.ModItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, AncientAlchemist.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(ModItems.ETERNAL_CARROT.get());
        basicItem(ModItems.NETHERITE_NUGGET.get());
        basicItem(ModItems.DIAMOND_SHARD.get());
        basicItem(ModItems.NETHER_STAR_SHARD.get());
        basicItem(ModItems.NETHER_STAR_POWDER.get());
        basicItem(ModItems.NETHER_STAR_POWDER_BAG.get());
        handheldItem(ModItems.STINGER.get());
        basicItem(ModItems.EMPTY_VIAL.get());
        basicItem(ModItems.BLOOD_VIAL.get());
        basicItem(ModItems.BLOODSTAINED_INGOT.get());
        basicItem(ModItems.TEAR_VIAL.get());
        basicItem(ModItems.NETHERTEAR_INGOT.get());
        basicItem(ModItems.SCULK_VIAL.get());
        basicItem(ModItems.SCULKASSIMILATED_INGOT.get());
        basicItem(ModItems.VOID_VIAL.get());
        basicItem(ModItems.VOIDINFUSED_INGOT.get());
        basicItem(ModItems.WHITE_GOLD_INGOT.get());
        basicItem(ModItems.OXIDIZED_COPPER_INGOT.get());
    }
}
