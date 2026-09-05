package net.dagrion.ancient_alchemist.block;

import net.dagrion.ancient_alchemist.AncientAlchemist;
import net.dagrion.ancient_alchemist.block.custom.InfusingForgeBlock;
import net.dagrion.ancient_alchemist.item.ModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(AncientAlchemist.MOD_ID);


    public static final DeferredBlock<Block> BLOODSTAINED_BLOCK = registerBlock("bloodstained_block", () -> new Block(BlockBehaviour.Properties.of()
            .strength(50.0F, 1200.0F).requiresCorrectToolForDrops().sound(SoundType.NETHERITE_BLOCK).mapColor(MapColor.COLOR_BLACK)));
    public static final DeferredBlock<Block> NETHERTEAR_BLOCK = registerBlock("nethertear_block", () -> new Block(BlockBehaviour.Properties.of()
            .strength(50.0F, 1200.0F).requiresCorrectToolForDrops().sound(SoundType.NETHERITE_BLOCK).mapColor(MapColor.COLOR_BLACK)));
    public static final DeferredBlock<Block> SCULKASSIMILATED_BLOCK = registerBlock("sculkassimilated_block", () -> new Block(BlockBehaviour.Properties.of()
            .strength(50.0F, 1200.0F).requiresCorrectToolForDrops().sound(SoundType.NETHERITE_BLOCK).mapColor(MapColor.COLOR_BLACK)));
    public static final DeferredBlock<Block> VOIDINFUSED_BLOCK = registerBlock("voidinfused_block", () -> new Block(BlockBehaviour.Properties.of()
            .strength(50.0F, 1200.0F).requiresCorrectToolForDrops().sound(SoundType.NETHERITE_BLOCK).mapColor(MapColor.COLOR_BLACK)));

    public static final DeferredBlock<Block> INFUSING_FORGE = registerBlock("infusing_forge",
            () -> new InfusingForgeBlock(BlockBehaviour.Properties.of().noOcclusion()));

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toRetern = BLOCKS.register(name, block);
        registerBlockItem(name, toRetern);
        return toRetern;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus){
        BLOCKS.register(eventBus);
    }
}
