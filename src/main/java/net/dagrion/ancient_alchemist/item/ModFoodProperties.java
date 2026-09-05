package net.dagrion.ancient_alchemist.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class ModFoodProperties {
    public static final FoodProperties ETERNAL_CARROT =
            new FoodProperties.Builder()
                    .nutrition(6)
                    .saturationModifier(1.2F)
                    .build();

    public static final FoodProperties BLOOD_VIAL =
            new FoodProperties.Builder()
                    .nutrition(0)
                    .saturationModifier(0f)
                    .alwaysEdible()
                    .effect(() -> new MobEffectInstance(MobEffects.CONFUSION, 200), 1)
                    .build();

    public static final FoodProperties TEAR_VIAL =
            new FoodProperties.Builder()
                    .nutrition(0)
                    .saturationModifier(0f)
                    .alwaysEdible()
                    .effect(() -> new MobEffectInstance(MobEffects.WITHER, 200), 1)
                    .build();

    public static final FoodProperties SCULK_VIAL =
            new FoodProperties.Builder()
                    .nutrition(0)
                    .saturationModifier(0f)
                    .alwaysEdible()
                    .effect(() -> new MobEffectInstance(MobEffects.DARKNESS, 200), 1)
                    .build();

    public static final FoodProperties VOID_VIAL =
            new FoodProperties.Builder()
                    .nutrition(0)
                    .saturationModifier(0f)
                    .alwaysEdible()
                    .effect(() -> new MobEffectInstance(MobEffects.BLINDNESS, 200), 1)
                    .build();
}
