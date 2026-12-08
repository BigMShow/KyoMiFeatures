package net.KyoMi.KyoMiFeatures;

import net.KyoMi.KyoMiFeatures.client.PaintingScreen;
import net.KyoMi.KyoMiFeatures.menu.ModMenus;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
@Mod(value = KyoMiFeatures.MOD_ID, dist = Dist.CLIENT)
// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = KyoMiFeatures.MOD_ID , value = Dist.CLIENT)
public class KyoMiFeaturesClient {
    public KyoMiFeaturesClient(ModContainer container) {

    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {

    }
    @SubscribeEvent
    public static void onRegisterMenuScreens(RegisterMenuScreensEvent event) {
        // Связываем с гуи
        event.register(ModMenus.PAINTING_MENU.get(), PaintingScreen::new);
    }
}
