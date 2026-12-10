package net.KyoMi.KyoMiFeatures.sound;

import net.KyoMi.KyoMiFeatures.KyoMiFeatures;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.JukeboxSong;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, KyoMiFeatures.MOD_ID);

    public static ResourceKey<JukeboxSong> createSong(String name) {
        return ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(KyoMiFeatures.MOD_ID, name));
    }

    public static Supplier<SoundEvent> registerSoundEvent(String name) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(KyoMiFeatures.MOD_ID, name);
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(id));
    }

    // 37 пластинок
    public static final Supplier<SoundEvent> BALLADENO_1 = registerSoundEvent("balladeno_1");
    public static final ResourceKey<JukeboxSong> BALLADENO_1_KEY = createSong("balladeno_1");

    public static final Supplier<SoundEvent> BOCHITHEROCK = registerSoundEvent("bochitherock");
    public static final ResourceKey<JukeboxSong> BOCHITHEROCK_KEY = createSong("bochitherock");

    public static final Supplier<SoundEvent> BURNING = registerSoundEvent("burning");
    public static final ResourceKey<JukeboxSong> BURNING_KEY = createSong("burning");

    public static final Supplier<SoundEvent> DARK_NIGHT = registerSoundEvent("dark_night");
    public static final ResourceKey<JukeboxSong> DARK_NIGHT_KEY = createSong("dark_night_music_disc");

    public static final Supplier<SoundEvent> DARKESTLAND = registerSoundEvent("darkestland");
    public static final ResourceKey<JukeboxSong> DARKESTLAND_KEY = createSong("darkestland");

    public static final Supplier<SoundEvent> DEATHBED = registerSoundEvent("deathbed");
    public static final ResourceKey<JukeboxSong> DEATHBED_KEY = createSong("deathbed");

    public static final Supplier<SoundEvent> ELDENRING = registerSoundEvent("eldenring");
    public static final ResourceKey<JukeboxSong> ELDENRING_KEY = createSong("eldenring");

    public static final Supplier<SoundEvent> ELFENLIFE = registerSoundEvent("elfenlife");
    public static final ResourceKey<JukeboxSong> ELFENLIFE_KEY = createSong("elfenlife");

    public static final Supplier<SoundEvent> FANTASIMPROMPTU = registerSoundEvent("fantasimpromptu");
    public static final ResourceKey<JukeboxSong> FANTASIMPROMPTU_KEY = createSong("fantasimpromptu");

    public static final Supplier<SoundEvent> FATAL = registerSoundEvent("fatal");
    public static final ResourceKey<JukeboxSong> FATAL_KEY = createSong("fatal");

    public static final Supplier<SoundEvent> FLYMETOTHEMOONCLASSIC = registerSoundEvent("flymetothemoonclassic");
    public static final ResourceKey<JukeboxSong> FLYMETOTHEMOONCLASSIC_KEY = createSong("flymetothemoonclassic");

    public static final Supplier<SoundEvent> FLYMETOTHEMOONMODERN = registerSoundEvent("flymetothemoonmodern");
    public static final ResourceKey<JukeboxSong> FLYMETOTHEMOONMODERN_KEY = createSong("flymetothemoonmodern");

    public static final Supplier<SoundEvent> GODFREY = registerSoundEvent("godfrey_first_elden_lord");
    public static final ResourceKey<JukeboxSong> GODFREY_KEY = createSong("godfrey_first_elden_lord");

    public static final Supplier<SoundEvent> HOGORA = registerSoundEvent("hogora_christmass");
    public static final ResourceKey<JukeboxSong> HOGORA_KEY = createSong("hogora_christmass");

    public static final Supplier<SoundEvent> STAY_IN_HOUSE = registerSoundEvent("i_really_want_to_stay_in_your_house");
    public static final ResourceKey<JukeboxSong> STAY_IN_HOUSE_KEY = createSong("i_really_want_to_stay_in_your_house");

    public static final Supplier<SoundEvent> INSOMNIA = registerSoundEvent("insomnia");
    public static final ResourceKey<JukeboxSong> INSOMNIA_KEY = createSong("insomnia");

    public static final Supplier<SoundEvent> KINGDOM = registerSoundEvent("kingdom");
    public static final ResourceKey<JukeboxSong> KINGDOM_KEY = createSong("kingdom");

    public static final Supplier<SoundEvent> LICHDRAGON = registerSoundEvent("lichdragon_fortissax");
    public static final ResourceKey<JukeboxSong> LICHDRAGON_KEY = createSong("lichdragon_fortissax");

    public static final Supplier<SoundEvent> LISZT = registerSoundEvent("liszt_liebestraum_no_3");
    public static final ResourceKey<JukeboxSong> LISZT_KEY = createSong("liszt_liebestraum_no_3");

    public static final Supplier<SoundEvent> LOBOTOMY = registerSoundEvent("lobotomy_corporation_prepearing");
    public static final ResourceKey<JukeboxSong> LOBOTOMY_KEY = createSong("lobotomy_corporation_prepearing");

    public static final Supplier<SoundEvent> HAPPY_SIMPHONY = registerSoundEvent("ludwig_van_beethoven_symphony_no_9_choral_finale_facundoig");
    public static final ResourceKey<JukeboxSong> HAPPY_SIMPHONY_KEY = createSong("ludwig_van_beethoven_symphony_no_9_choral_finale_facundoig");

    public static final Supplier<SoundEvent> MALENIA = registerSoundEvent("malenia_blade_of_miquella");
    public static final ResourceKey<JukeboxSong> MALENIA_KEY = createSong("malenia_blade_of_miquella");

    public static final Supplier<SoundEvent> MERRYGOAROUND = registerSoundEvent("merrygoaround");
    public static final ResourceKey<JukeboxSong> MERRYGOAROUND_KEY = createSong("merrygoaround");

    public static final Supplier<SoundEvent> NIGHT_DRIVE = registerSoundEvent("night_drive");
    public static final ResourceKey<JukeboxSong> NIGHT_DRIVE_KEY = createSong("night_drive");

    public static final Supplier<SoundEvent> PERFECT_IDOL = registerSoundEvent("perfect_idol");
    public static final ResourceKey<JukeboxSong> PERFECT_IDOL_KEY = createSong("perfect_idol");

    public static final Supplier<SoundEvent> POISONBLAST = registerSoundEvent("poisonblast");
    public static final ResourceKey<JukeboxSong> POISONBLAST_KEY = createSong("poisonblast");

    public static final Supplier<SoundEvent> PROVANT = registerSoundEvent("provant");
    public static final ResourceKey<JukeboxSong> PROVANT_KEY = createSong("provant");

    public static final Supplier<SoundEvent> RADAGON = registerSoundEvent("radagon_of_the_golden_order");
    public static final ResourceKey<JukeboxSong> RADAGON_KEY = createSong("radagon_of_the_golden_order");

    public static final Supplier<SoundEvent> RED_CRYSTAL = registerSoundEvent("red_crystal_castle");
    public static final ResourceKey<JukeboxSong> RED_CRYSTAL_KEY = createSong("red_crystal_castle");

    public static final Supplier<SoundEvent> SILHOUETTE = registerSoundEvent("silhouette");
    public static final ResourceKey<JukeboxSong> SILHOUETTE_KEY = createSong("silhouette");

    public static final Supplier<SoundEvent> SOVIET_HYMN = registerSoundEvent("soviet_hymn");
    public static final ResourceKey<JukeboxSong> SOVIET_HYMN_KEY = createSong("soviet_hymn");

    public static final Supplier<SoundEvent> SPARKS = registerSoundEvent("sparksof_madness");
    public static final ResourceKey<JukeboxSong> SPARKS_KEY = createSong("sparksof_madness");

    public static final Supplier<SoundEvent> SPIKERON = registerSoundEvent("spikeron");
    public static final ResourceKey<JukeboxSong> SPIKERON_KEY = createSong("spikeron");

    public static final Supplier<SoundEvent> STAY_WITH_ME = registerSoundEvent("staywithme");
    public static final ResourceKey<JukeboxSong> STAY_WITH_ME_KEY = createSong("staywithme");

    public static final Supplier<SoundEvent> TWILIGHT = registerSoundEvent("twilight_voice");
    public static final ResourceKey<JukeboxSong> TWILIGHT_KEY = createSong("twilight_voice");

    public static final Supplier<SoundEvent> VIVALDI = registerSoundEvent("vivaldi_winter");
    public static final ResourceKey<JukeboxSong> VIVALDI_KEY = createSong("vivaldi_winter");

    public static final Supplier<SoundEvent> WILDFIRE = registerSoundEvent("wildfire");
    public static final ResourceKey<JukeboxSong> WILDFIRE_KEY = createSong("wildfire");

    public static void register(IEventBus bus) {
        SOUND_EVENTS.register(bus);
    }
}