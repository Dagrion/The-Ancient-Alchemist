package net.dagrion.ancient_alchemist.block;

import net.dagrion.ancient_alchemist.AncientAlchemist;
import net.dagrion.ancient_alchemist.block.custom.*;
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

import static net.dagrion.ancient_alchemist.item.ModItems.ITEMS;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(AncientAlchemist.MOD_ID);


    public static final DeferredBlock<Block> BLOODSTAINED_BLOCK = registerFireproofBlock("bloodstained_block",
            () -> new Block(BlockBehaviour.Properties.of() .strength(50.0F, 1200.0F)
                    .requiresCorrectToolForDrops() .sound(SoundType.NETHERITE_BLOCK) .mapColor(MapColor.COLOR_BLACK)));
    public static final DeferredBlock<Block> NETHERTEAR_BLOCK = registerFireproofBlock("nethertear_block",
            () -> new Block(BlockBehaviour.Properties.of() .strength(50.0F, 1200.0F)
                    .requiresCorrectToolForDrops() .sound(SoundType.NETHERITE_BLOCK) .mapColor(MapColor.COLOR_BLACK)));
    public static final DeferredBlock<Block> SCULKASSIMILATED_BLOCK = registerFireproofBlock("sculkassimilated_block",
            () -> new Block(BlockBehaviour.Properties.of() .strength(50.0F, 1200.0F)
                    .requiresCorrectToolForDrops() .sound(SoundType.NETHERITE_BLOCK) .mapColor(MapColor.COLOR_BLACK)));
    public static final DeferredBlock<Block> VOIDINFUSED_BLOCK = registerFireproofBlock("voidinfused_block",
            () -> new Block(BlockBehaviour.Properties.of() .strength(50.0F, 1200.0F)
                    .requiresCorrectToolForDrops() .sound(SoundType.NETHERITE_BLOCK) .mapColor(MapColor.COLOR_BLACK)));

    public static final DeferredBlock<Block> INFUSING_FORGE = registerBlock("infusing_forge",
            () -> new InfusingForgeBlock(BlockBehaviour.Properties.of().noOcclusion()
                    .strength(50.0F, 1200.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.NETHERITE_BLOCK).mapColor(MapColor.COLOR_PURPLE)));
    public static final DeferredBlock<Block> ALTAR = registerBlock("ritual_altar",
            () -> new AltarBlock(BlockBehaviour.Properties.of().noOcclusion()
                    .strength(3.0F, 6.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE).mapColor(MapColor.DEEPSLATE)));
    public static final DeferredBlock<Block> PEDESTAL = registerBlock("ritual_pedestal",
            () -> new PedestalBlock(BlockBehaviour.Properties.of().noOcclusion()
                    .strength(3.0F, 6.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE).mapColor(MapColor.DEEPSLATE)));
    public static final DeferredBlock<Block> GOLDSMITHS_WORKBENCH = registerBlock("goldsmiths_workbench",
            () -> new GoldsmithsWorkbenchBlock(BlockBehaviour.Properties.of().noOcclusion()
                    .strength(3.0F, 6.0F)
                    .sound(SoundType.WOOD).mapColor(MapColor.WOOD)));

    public static final DeferredBlock<Block> OREPRINTER = registerBlock("oreprinter",
            () -> new OrePrinterBlock(BlockBehaviour.Properties.of().noOcclusion()
                    .strength(3.0F, 6.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE).mapColor(MapColor.COLOR_BLACK)));

    private static <T extends Block> DeferredBlock<T> registerFireproofBlock(String name, Supplier<T> block ) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block); registerFireproofBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerFireproofBlockItem( String name, DeferredBlock<T> block ) {
        ITEMS.register(name, () -> new BlockItem( block.get(), new Item.Properties().fireResistant() ) ); }

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toRetern = BLOCKS.register(name, block);
        registerBlockItem(name, toRetern);
        return toRetern;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus){
        BLOCKS.register(eventBus);
    }
}
