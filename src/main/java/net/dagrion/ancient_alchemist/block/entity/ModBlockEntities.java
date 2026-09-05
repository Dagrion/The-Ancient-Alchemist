package net.dagrion.ancient_alchemist.block.entity;

import net.dagrion.ancient_alchemist.AncientAlchemist;
import net.dagrion.ancient_alchemist.block.ModBlocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, AncientAlchemist.MOD_ID);

    public static final Supplier<BlockEntityType<InfusingForgeBlockEntity>> INFUSING_FORGE_BE =
            BLOCK_ENTITIES.register("infusing_forge_be", () -> BlockEntityType.Builder.of(
                    InfusingForgeBlockEntity::new, ModBlocks.INFUSING_FORGE.get()).build(null));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}