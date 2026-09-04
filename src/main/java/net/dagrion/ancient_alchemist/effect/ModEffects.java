package net.dagrion.ancient_alchemist.effect;

import net.dagrion.ancient_alchemist.AncientAlchemist;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS =
            DeferredRegister.create(Registries.MOB_EFFECT, AncientAlchemist.MOD_ID);

    public static final Holder<MobEffect> BLOODLOSS = MOB_EFFECTS.register("blood_loss",
                    () -> new BloodlossEffect(MobEffectCategory.HARMFUL, 0xA91101)
                            .addAttributeModifier(Attributes.ATTACK_DAMAGE,
                                    ResourceLocation.fromNamespaceAndPath(AncientAlchemist.MOD_ID,"blood_loss"), -2.0F,
                                    AttributeModifier.Operation.ADD_VALUE));
    public static final Holder<MobEffect> BLOODLUST =
            MOB_EFFECTS.register("blood_lust",
                    () -> new BloodlustEffect(MobEffectCategory.BENEFICIAL, 0xA91101)
                            .addAttributeModifier(Attributes.MOVEMENT_SPEED,
                                    ResourceLocation.fromNamespaceAndPath(AncientAlchemist.MOD_ID,"blood_lust_speed"), 0.5,
                                    AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
                            .addAttributeModifier(Attributes.ATTACK_DAMAGE,
                                    ResourceLocation.fromNamespaceAndPath(AncientAlchemist.MOD_ID,"blood_lust_attack_damage"), 2.0,
                                    AttributeModifier.Operation.ADD_VALUE)
                            .addAttributeModifier(Attributes.ARMOR_TOUGHNESS,
                                    ResourceLocation.fromNamespaceAndPath(AncientAlchemist.MOD_ID,"blood_lust_armor_toughness"), 1.0,
                                    AttributeModifier.Operation.ADD_VALUE));

    public static void register(IEventBus eventBus) {
        MOB_EFFECTS.register(eventBus);
    }
}
