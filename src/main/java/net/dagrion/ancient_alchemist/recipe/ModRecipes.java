package net.dagrion.ancient_alchemist.recipe;

import net.dagrion.ancient_alchemist.AncientAlchemist;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModRecipes {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, AncientAlchemist.MOD_ID);
    public static final DeferredRegister<RecipeType<?>> TYPES =
            DeferredRegister.create(Registries.RECIPE_TYPE, AncientAlchemist.MOD_ID);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<InfusionForgeRecipe>> INFUSION_FORGE_SERIALIZER =
            SERIALIZERS.register("infusion_forge", InfusionForgeRecipe.Serializer::new);
    public static final DeferredHolder<RecipeType<?>, RecipeType<InfusionForgeRecipe>> INFUSION_FORGE_TYPE =
            TYPES.register("infusion_forge", () -> new RecipeType<InfusionForgeRecipe>() {
                @Override
                public String toString() {
                    return "infusion_forge";
                }
            });



    public static void register(IEventBus eventBus) {
        SERIALIZERS.register(eventBus);
        TYPES.register(eventBus);
    }
}
