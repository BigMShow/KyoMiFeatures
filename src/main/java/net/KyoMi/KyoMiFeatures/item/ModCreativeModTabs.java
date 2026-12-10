package net.KyoMi.KyoMiFeatures.item;

import net.KyoMi.KyoMiFeatures.KyoMiFeatures;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MOD_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, KyoMiFeatures.MOD_ID);

    public static final Supplier<CreativeModeTab> MUSIC_DISCS_TAB = CREATIVE_MOD_TAB.register("discs_item_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.DARK_NIGHT_MUSIC_DISC.get()))
                    .title(Component.translatable("creativetab.kyomifeatures.discs_items"))
                    .displayItems((itemStack, event) -> {
                        // Пластинки
                        event.accept(ModItems.BALLADENO_1);
                        event.accept(ModItems.BOCHITHEROCK);
                        event.accept(ModItems.BURNING);
                        event.accept(ModItems.DARK_NIGHT_MUSIC_DISC);
                        event.accept(ModItems.DARKESTLAND);
                        event.accept(ModItems.DEATHBED);
                        event.accept(ModItems.ELDENRING);
                        event.accept(ModItems.ELFENLIFE);
                        event.accept(ModItems.FANTASIMPROMPTU);
                        event.accept(ModItems.FATAL);
                        event.accept(ModItems.FLYMETOTHEMOONCLASSIC);
                        event.accept(ModItems.FLYMETOTHEMOONMODERN);
                        event.accept(ModItems.GODFREY_THE_FIRST_ELDEN_LORD);
                        event.accept(ModItems.HAPPY_SYMPHONY);
                        event.accept(ModItems.HOGORA_CHRISTMASS);
                        event.accept(ModItems.I_REALLY_WANT_TO_STAY_IN_YOUR_HOUSE);
                        event.accept(ModItems.INSOMNIA);
                        event.accept(ModItems.KINGDOM);
                        event.accept(ModItems.LICHDRAGON_FORTISSAX);
                        event.accept(ModItems.LISZT_LIEBESTRAUM_NO_3);
                        event.accept(ModItems.LOBOTOMY_CORPORATION_PREPEARING);
                        event.accept(ModItems.MALENIA_BLADE_OF_MIQUELLA);
                        event.accept(ModItems.MERRYGOAROUND);
                        event.accept(ModItems.NIGHT_DRIVE);
                        event.accept(ModItems.PERFECT_IDOL);
                        event.accept(ModItems.POISONBLAST);
                        event.accept(ModItems.PROVANT);
                        event.accept(ModItems.RADAGON_OF_THE_GOLDEN_ORDER);
                        event.accept(ModItems.RED_CRYSTAL_CASTLE);
                        event.accept(ModItems.SILHOUETTE);
                        event.accept(ModItems.SOVIET_HYMN);
                        event.accept(ModItems.SPARKSOF_MADNESS);
                        event.accept(ModItems.SPIKERON);
                        event.accept(ModItems.STAYWITHME);
                        event.accept(ModItems.TWILIGHT_VOICE);
                        event.accept(ModItems.VIVALDIWINTER);
                        event.accept(ModItems.WILDFIRE);
                    })
                    .build());

    public static void register(IEventBus bus) {
        CREATIVE_MOD_TAB.register(bus);
    }
}
