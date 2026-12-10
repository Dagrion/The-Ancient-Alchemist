package net.dagrion.ancient_alchemist.recipe.custom;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.dagrion.ancient_alchemist.recipe.ModRecipes;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;

public record InfusionForgeRecipe(Ingredient vial, Ingredient addition, ItemStack output, int craftingTime) implements Recipe<InfusionForgeRecipeInput> {
    @Override
    public NonNullList<Ingredient> getIngredients() {
        NonNullList<Ingredient> list = NonNullList.create();
        list.add(vial);
        list.add(addition);
        return list;
    }

    @Override
    public boolean matches(InfusionForgeRecipeInput input, Level level) {
        if (level.isClientSide()) {
            return false;
        }
        return vial.test(input.getItem(0))
                && addition.test(input.getItem(1));
    }

    @Override
    public ItemStack assemble(InfusionForgeRecipeInput input, HolderLookup.Provider provider) {
        return output.copy();
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return true;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider provider) {
        return output;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipes.INFUSION_FORGE_SERIALIZER.get();
    }

    @Override
    public RecipeType<?> getType() {
        return ModRecipes.INFUSION_FORGE_TYPE.get();
    }

    public static class Serializer implements RecipeSerializer<InfusionForgeRecipe> {
        public static final MapCodec<InfusionForgeRecipe> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
                Ingredient.CODEC_NONEMPTY.fieldOf("vial").forGetter(InfusionForgeRecipe::vial),
                Ingredient.CODEC_NONEMPTY.fieldOf("addition").forGetter(InfusionForgeRecipe::addition),
                ItemStack.CODEC.fieldOf("result").forGetter(InfusionForgeRecipe::output),
                Codec.INT.fieldOf("crafting_time").forGetter(InfusionForgeRecipe::craftingTime)
        ).apply(inst, InfusionForgeRecipe::new));

        public static final StreamCodec<RegistryFriendlyByteBuf, InfusionForgeRecipe> STREAM_CODEC =
                StreamCodec.composite(
                        Ingredient.CONTENTS_STREAM_CODEC, InfusionForgeRecipe::vial,
                        Ingredient.CONTENTS_STREAM_CODEC, InfusionForgeRecipe::addition,
                        ItemStack.STREAM_CODEC, InfusionForgeRecipe::output,
                        ByteBufCodecs.VAR_INT, InfusionForgeRecipe::craftingTime,
                        InfusionForgeRecipe::new);

        @Override
        public MapCodec<InfusionForgeRecipe> codec() {
            return CODEC;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, InfusionForgeRecipe> streamCodec() {
            return STREAM_CODEC;
        }
    }
}