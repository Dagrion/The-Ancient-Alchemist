package net.dagrion.ancient_alchemist.item;

import net.dagrion.ancient_alchemist.AncientAlchemist;
import net.dagrion.ancient_alchemist.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, AncientAlchemist.MOD_ID);

    public static final Supplier<CreativeModeTab> ALCHEMIST_ITEMS_TAB = CREATIVE_MODE_TAB.register("alchemist_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.EMPTY_VIAL.get()))
                    .title(Component.translatable("creativetab.ancient_alchemist.alchemist_items_tab"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.ETERNAL_CARROT);
                        output.accept(ModItems.NETHERITE_NUGGET);
                        output.accept(ModItems.DIAMOND_SHARD);
                        output.accept(ModItems.STINGER);
                        output.accept(ModItems.EMPTY_VIAL);
                        output.accept(ModItems.NETHER_STAR_SHARD);
                        output.accept(ModItems.NETHER_STAR_POWDER);
                        output.accept(ModItems.NETHER_STAR_POWDER_BAG);
                        output.accept(ModItems.WHITE_GOLD_INGOT);
                        output.accept(ModItems.OXIDIZED_COPPER_INGOT);

                        output.accept(ModBlocks.INFUSING_FORGE);
                        output.accept(ModBlocks.PEDESTAL);
                        output.accept(ModBlocks.ALTAR);
                        output.accept(ModBlocks.GOLDSMITHS_WORKBENCH);
                        output.accept(ModBlocks.OREPRINTER);

                    }).build());

    public static final Supplier<CreativeModeTab> BLOOD_ITEMS_TAB = CREATIVE_MODE_TAB.register("blood_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.BLOODSTAINED_INGOT.get()))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(AncientAlchemist.MOD_ID, "alchemist_items_tab"))
                    .title(Component.translatable("creativetab.ancient_alchemist.blood_items_tab"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.BLOOD_VIAL);
                        output.accept(ModItems.BLOODSTAINED_INGOT);
                        output.accept(ModBlocks.BLOODSTAINED_BLOCK);
                    }).build());

    public static final Supplier<CreativeModeTab> TEAR_ITEMS_TAB = CREATIVE_MODE_TAB.register("tear_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.NETHERTEAR_INGOT.get()))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(AncientAlchemist.MOD_ID, "blood_items_tab"))
                    .title(Component.translatable("creativetab.ancient_alchemist.tear_items_tab"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.TEAR_VIAL);
                        output.accept(ModItems.NETHERTEAR_INGOT);
                        output.accept(ModBlocks.NETHERTEAR_BLOCK);
                    }).build());

    public static final Supplier<CreativeModeTab> SCULK_ITEMS_TAB = CREATIVE_MODE_TAB.register("sculk_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.SCULKASSIMILATED_INGOT.get()))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(AncientAlchemist.MOD_ID, "tear_items_tab"))
                    .title(Component.translatable("creativetab.ancient_alchemist.sculk_items_tab"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.SCULK_VIAL);
                        output.accept(ModItems.SCULKASSIMILATED_INGOT);
                        output.accept(ModBlocks.SCULKASSIMILATED_BLOCK);
                    }).build());

public static final Supplier<CreativeModeTab> VOID_ITEMS_TAB = CREATIVE_MODE_TAB.register("void_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.VOIDINFUSED_INGOT.get()))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(AncientAlchemist.MOD_ID, "sculk_items_tab"))
                    .title(Component.translatable("creativetab.ancient_alchemist.void_items_tab"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.VOID_VIAL);
                        output.accept(ModItems.VOIDINFUSED_INGOT);
                        output.accept(ModBlocks.VOIDINFUSED_BLOCK);
                    }).build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
