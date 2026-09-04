package net.dagrion.ancient_alchemist.datagen;

import net.dagrion.ancient_alchemist.block.ModBlocks;
import net.dagrion.ancient_alchemist.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Items.NETHERITE_INGOT)
                .pattern("NNN").pattern("NNN").pattern("NNN").define('N', ModItems.NETHERITE_NUGGET.get())
                .unlockedBy("has_netherite", has(Items.NETHERITE_INGOT)).save(recipeOutput);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.NETHERITE_NUGGET.get(),9)
                .requires(Items.NETHERITE_INGOT)
                .unlockedBy("has_netherite", has(Items.NETHERITE_INGOT)).save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.STINGER)
                .pattern(" N").pattern("N ").define('N', ModItems.NETHERITE_NUGGET.get())
                .unlockedBy("has_netherite", has(Items.NETHERITE_INGOT)).save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Items.DIAMOND)
                .pattern("DD").pattern("DD").define('D', ModItems.DIAMOND_SHARD.get())
                .unlockedBy("has_diamond", has(Items.DIAMOND)).save(recipeOutput);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.DIAMOND_SHARD.get(),4)
                .requires(Items.DIAMOND)
                .unlockedBy("has_diamond", has(Items.DIAMOND)).save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.EMPTY_VIAL.get())
                .pattern("D D").pattern(" D ").define('D', ModItems.DIAMOND_SHARD.get())
                .unlockedBy("has_diamond", has(ModItems.DIAMOND_SHARD)).save(recipeOutput);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.NETHER_STAR_SHARD.get(),4)
                .requires(Items.NETHER_STAR)
                .unlockedBy("has_nether_star", has(Items.NETHER_STAR)).save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Items.NETHER_STAR)
                .pattern("SS").pattern("SS").define('S', ModItems.NETHER_STAR_SHARD.get())
                .unlockedBy("has_nether_star", has(Items.NETHER_STAR)).save(recipeOutput);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.NETHER_STAR_POWDER.get(),1)
                .requires(ModItems.NETHER_STAR_SHARD)
                .unlockedBy("has_nether_star", has(Items.NETHER_STAR)).save(recipeOutput);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.NETHER_STAR_POWDER_BAG.get(),1)
                .requires(ModItems.NETHER_STAR_POWDER).requires(ModItems.NETHER_STAR_POWDER).requires(ModItems.NETHER_STAR_POWDER).requires(ModItems.NETHER_STAR_POWDER)
                .requires(Items.BUNDLE)
                .unlockedBy("has_nether_star_powder", has(ModItems.NETHER_STAR_POWDER)).save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.BLOODSTAINED_INGOT.get())
                .requires(ModItems.BLOOD_VIAL).requires(Items.NETHERITE_INGOT)
                .unlockedBy("has_blood_vial", has(ModItems.BLOOD_VIAL)).save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.BLOODSTAINED_BLOCK.get())
                .pattern("BBB").pattern("BBB").pattern("BBB").define('B', ModItems.BLOODSTAINED_INGOT.get())
                .unlockedBy("has_bloodsteel", has(ModItems.BLOODSTAINED_INGOT)).save(recipeOutput);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.BLOODSTAINED_INGOT.get(),9)
                .requires(ModBlocks.BLOODSTAINED_BLOCK)
                .unlockedBy("has_bloodsteel", has(ModItems.BLOODSTAINED_INGOT)).save(recipeOutput,"ancient_alchemist:bloodsteel_ingot_from_block");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.NETHERTEAR_INGOT.get())
                .requires(ModItems.TEAR_VIAL).requires(Items.NETHERITE_INGOT)
                .unlockedBy("has_tear_vial", has(ModItems.TEAR_VIAL)).save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.NETHERTEAR_BLOCK.get())
                .pattern("NNN").pattern("NNN").pattern("NNN").define('N', ModItems.NETHERTEAR_INGOT.get())
                .unlockedBy("has_nethertear", has(ModItems.NETHERTEAR_INGOT)).save(recipeOutput);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.NETHERTEAR_INGOT.get(),9)
                .requires(ModBlocks.NETHERTEAR_BLOCK)
                .unlockedBy("has_nethertear", has(ModItems.NETHERTEAR_INGOT)).save(recipeOutput,"ancient_alchemist:nethertear_ingot_from_block");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.SCULKASSIMILATED_INGOT.get())
                .requires(ModItems.SCULK_VIAL).requires(Items.NETHERITE_INGOT)
                .unlockedBy("has_sculk_vial", has(ModItems.SCULK_VIAL)).save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.SCULKASSIMILATED_BLOCK.get())
                .pattern("SSS").pattern("SSS").pattern("SSS").define('S', ModItems.SCULKASSIMILATED_INGOT.get())
                .unlockedBy("has_sculkassimilated", has(ModItems.SCULKASSIMILATED_INGOT)).save(recipeOutput);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.SCULKASSIMILATED_INGOT.get(),9)
                .requires(ModBlocks.SCULKASSIMILATED_BLOCK)
                .unlockedBy("has_sculkassimilated", has(ModItems.SCULKASSIMILATED_INGOT)).save(recipeOutput,"ancient_alchemist:sculkassimilated_ingot_from_block");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.VOIDINFUSED_INGOT.get())
                .requires(ModItems.VOID_VIAL).requires(Items.NETHERITE_INGOT)
                .unlockedBy("has_void_vial", has(ModItems.VOID_VIAL)).save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.VOIDINFUSED_BLOCK.get())
                .pattern("VVV").pattern("VVV").pattern("VVV").define('V', ModItems.VOIDINFUSED_INGOT.get())
                .unlockedBy("has_voidinfused", has(ModItems.VOIDINFUSED_INGOT)).save(recipeOutput);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.VOIDINFUSED_INGOT.get(),9)
                .requires(ModBlocks.VOIDINFUSED_BLOCK)
                .unlockedBy("has_voidinfused", has(ModItems.VOIDINFUSED_INGOT)).save(recipeOutput,"ancient_alchemist:voidinfused_ingot_from_block");

    }
}
