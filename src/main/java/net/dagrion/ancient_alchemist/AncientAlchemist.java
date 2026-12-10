package net.dagrion.ancient_alchemist;

import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.dagrion.ancient_alchemist.block.custom.AltarBlock;
import net.dagrion.ancient_alchemist.block.custom.PedestalBlock;
import net.dagrion.ancient_alchemist.util.RitualInteraction;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.dagrion.ancient_alchemist.block.ModBlocks;
import net.dagrion.ancient_alchemist.block.entity.ModBlockEntities;
import net.dagrion.ancient_alchemist.datagen.DataGenerators;
import net.dagrion.ancient_alchemist.effect.ModEffects;
import net.dagrion.ancient_alchemist.item.ModCreativeModeTabs;
import net.dagrion.ancient_alchemist.item.ModItems;
import net.dagrion.ancient_alchemist.recipe.ModRecipes;
import net.dagrion.ancient_alchemist.screen.ModMenuTypes;
import net.dagrion.ancient_alchemist.screen.custom.InfusionForgeScreen;
import net.dagrion.ancient_alchemist.util.ModDamageTypes;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

@Mod(AncientAlchemist.MOD_ID)
public class AncientAlchemist {
    public static final String MOD_ID = "ancient_alchemist";
    public static final Logger LOGGER = LogUtils.getLogger();

    public AncientAlchemist(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);

        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (ExampleMod) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        modEventBus.addListener(DataGenerators::gatherData);

        ModCreativeModeTabs.register(modEventBus);

        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModBlockEntities.register(modEventBus);

        ModEffects.register(modEventBus);
        ModDamageTypes.register(modEventBus);

        ModMenuTypes.register(modEventBus);
        ModRecipes.register(modEventBus);

        modEventBus.addListener(this::addCreative);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);

    }

    private void commonSetup(FMLCommonSetupEvent event) {
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }

    @SubscribeEvent
    public void onRitualSneakUse(PlayerInteractEvent.RightClickBlock event) {
        Player player = event.getEntity();

        if (!player.isShiftKeyDown()) {
            return;
        }

        Level level = player.level();
        BlockPos pos = event.getPos();
        BlockState state = level.getBlockState(pos);

        boolean isAltar = state.getBlock() instanceof AltarBlock;

        boolean isPedestal = state.getBlock() instanceof PedestalBlock;

        if (!isAltar && !isPedestal) {
            return;
        }

        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.sidedSuccess(level.isClientSide));

        if (!level.isClientSide) {
            RitualInteraction.interact(
                    level,
                    pos,
                    player,
                    player.getItemInHand(event.getHand()),
                    true
            );
        }
    }

    @EventBusSubscriber(modid = MOD_ID, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void registerScreens(RegisterMenuScreensEvent event) {
            event.register(
                    ModMenuTypes.INFUSION_FORGE_MENU.get(),
                    InfusionForgeScreen::new
            );
        }
    }
}
