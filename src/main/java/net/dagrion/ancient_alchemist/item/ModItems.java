package net.dagrion.ancient_alchemist.item;

import net.dagrion.ancient_alchemist.AncientAlchemist;
import net.dagrion.ancient_alchemist.item.custom.EternalCarrotItem;
import net.dagrion.ancient_alchemist.item.custom.StingerItem;
import net.dagrion.ancient_alchemist.item.custom.VialItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(AncientAlchemist.MOD_ID);

    public static final DeferredItem<Item> ETERNAL_CARROT = ITEMS.register("eternal_carrot",  () -> new EternalCarrotItem(
            new Item.Properties().food(ModFoodProperties.ETERNAL_CARROT).stacksTo(1).rarity(Rarity.RARE)){ @Override public boolean isFoil(ItemStack stack) {return true;}});
    public static final DeferredItem<Item> STINGER = ITEMS.register("stinger", () -> new StingerItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> DIAMOND_SHARD = ITEMS.register("diamond_shard", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> NETHERITE_NUGGET = ITEMS.register("netherite_nugget", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> NETHER_STAR_SHARD = ITEMS.register("nether_star_shard", () -> new Item(new Item.Properties().rarity(Rarity.UNCOMMON)){ @Override public boolean isFoil(ItemStack stack) {return true;}});
    public static final DeferredItem<Item> NETHER_STAR_POWDER = ITEMS.register("nether_star_powder", () -> new Item(new Item.Properties().rarity(Rarity.UNCOMMON)){ @Override public boolean isFoil(ItemStack stack) {return true;}});
    public static final DeferredItem<Item> NETHER_STAR_POWDER_BAG = ITEMS.register("nether_star_powder_bag", () -> new Item(new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final DeferredItem<Item> EMPTY_VIAL = ITEMS.register("empty_vial", () -> new VialItem(new Item.Properties()));
    public static final DeferredItem<Item> BLOOD_VIAL = ITEMS.register("blood_vial", () -> new VialItem(new Item.Properties().food(ModFoodProperties.BLOOD_VIAL).stacksTo(1)));
    public static final DeferredItem<Item> TEAR_VIAL = ITEMS.register("tear_vial", () -> new VialItem(new Item.Properties().food(ModFoodProperties.TEAR_VIAL).stacksTo(1)));
    public static final DeferredItem<Item> SCULK_VIAL = ITEMS.register("sculk_vial", () -> new VialItem(new Item.Properties().food(ModFoodProperties.SCULK_VIAL).stacksTo(1)));
    public static final DeferredItem<Item> VOID_VIAL = ITEMS.register("void_vial", () -> new VialItem(new Item.Properties().food(ModFoodProperties.VOID_VIAL).stacksTo(1)));
    public static final DeferredItem<Item> BLOODSTAINED_INGOT = ITEMS.register("bloodstained_ingot", () -> new Item(new Item.Properties().fireResistant()));
    public static final DeferredItem<Item> NETHERTEAR_INGOT = ITEMS.register("nethertear_ingot", () -> new Item(new Item.Properties().fireResistant()));
    public static final DeferredItem<Item> SCULKASSIMILATED_INGOT = ITEMS.register("sculkassimilated_ingot", () -> new Item(new Item.Properties().fireResistant()));
    public static final DeferredItem<Item> VOIDINFUSED_INGOT = ITEMS.register("voidinfused_ingot", () -> new Item(new Item.Properties().fireResistant()));
    public static final DeferredItem<Item> WHITE_GOLD_INGOT = ITEMS.register("white_gold_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> OXIDIZED_COPPER_INGOT = ITEMS.register("oxidized_copper_ingot", () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
