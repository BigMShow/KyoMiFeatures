package net.KyoMi.KyoMiFeatures;

import net.KyoMi.KyoMiFeatures.item.ModCreativeModTabs;
import net.KyoMi.KyoMiFeatures.item.ModItems;
import net.KyoMi.KyoMiFeatures.menu.ModMenus;
import net.KyoMi.KyoMiFeatures.network.SelectPaintingPayload;
import net.KyoMi.KyoMiFeatures.particle.ModParticles;
import net.KyoMi.KyoMiFeatures.sound.ModSounds;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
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

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(KyoMiFeatures.MOD_ID)
public class KyoMiFeatures {
    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "kyomifeatures";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public KyoMiFeatures(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (ExampleMod) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        // Регистрируем вкладки
        ModCreativeModTabs.register(modEventBus);
        // Регистрируем предметы
        ModItems.register(modEventBus);
        // Регестрируем звуки
        ModSounds.register(modEventBus);
        // Регистрируем ГУИ
        ModMenus.MENU_TYPES.register(modEventBus);
        // Регестрируем частицы
        ModParticles.PARTICLE_TYPES.register(modEventBus);


        // Регистрируем компоненты данных
        ModDataComponents.DATA_COMPONENT_TYPES.register(modEventBus);

        // ЯВНАЯ РЕГИСТРАЦИЯ СЕТЕВОГО ПАКЕТА:
        modEventBus.addListener(this::registerPayloads);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    // МЕТОД ДЛЯ РЕГИСТРАЦИИ ПАКЕТА
    private void registerPayloads(final RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar("1");
        registrar.playToServer(
                SelectPaintingPayload.TYPE,
                SelectPaintingPayload.STREAM_CODEC,
                SelectPaintingPayload::handle
        );
    }

    private void commonSetup(FMLCommonSetupEvent event) {

    }

    // Добавление предметов в креативный таб
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if(event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ModItems.SELECTPAINTING);
        }
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }
}
