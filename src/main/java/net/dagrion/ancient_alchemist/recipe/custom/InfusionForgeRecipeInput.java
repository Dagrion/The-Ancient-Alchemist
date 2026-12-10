package net.dagrion.ancient_alchemist.recipe.custom;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;

public record InfusionForgeRecipeInput(ItemStack vial, ItemStack addition) implements RecipeInput {
    public InfusionForgeRecipeInput(ItemStack vial, ItemStack addition) {
        this.vial = vial;
        this.addition = addition;
    }

    @Override
    public ItemStack getItem(int slot) {
        return switch (slot) {
            case 0 -> vial;
            case 1 -> addition;
            default -> throw new IllegalArgumentException("Recipe does not contain slot " + slot);
        };
    }

    @Override
    public int size() {
        return 2;
    }

    @Override
    public boolean isEmpty() {
        return vial.isEmpty() && addition.isEmpty();
    }
}
