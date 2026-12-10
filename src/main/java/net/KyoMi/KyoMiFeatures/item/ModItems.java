package net.KyoMi.KyoMiFeatures.item;

import net.KyoMi.KyoMiFeatures.KyoMiFeatures;
import net.KyoMi.KyoMiFeatures.item.custom.SelectPainting;
import net.KyoMi.KyoMiFeatures.sound.ModSounds;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(KyoMiFeatures.MOD_ID);

    // --- КАРТИНА ---
    public static final DeferredItem<Item> SELECTPAINTING = ITEMS.register("selectpainting",
            () -> new SelectPainting(new Item.Properties().stacksTo(1)));

    // --- ПЛАСТИНКИ ---
    public static final DeferredItem<Item> BALLADENO_1 = ITEMS.register("balladeno_1", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.BALLADENO_1_KEY).stacksTo(1)));
    public static final DeferredItem<Item> BOCHITHEROCK = ITEMS.register("bochitherock", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.BOCHITHEROCK_KEY).stacksTo(1)));
    public static final DeferredItem<Item> BURNING = ITEMS.register("burning", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.BURNING_KEY).stacksTo(1)));
    public static final DeferredItem<Item> DARK_NIGHT_MUSIC_DISC = ITEMS.register("dark_night_music_disc", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.DARK_NIGHT_KEY).stacksTo(1)));
    public static final DeferredItem<Item> DARKESTLAND = ITEMS.register("darkestland", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.DARKESTLAND_KEY).stacksTo(1)));
    public static final DeferredItem<Item> DEATHBED = ITEMS.register("deathbed", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.DEATHBED_KEY).stacksTo(1)));
    public static final DeferredItem<Item> ELDENRING = ITEMS.register("eldenring", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.ELDENRING_KEY).stacksTo(1)));
    public static final DeferredItem<Item> ELFENLIFE = ITEMS.register("elfenlife", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.ELFENLIFE_KEY).stacksTo(1)));
    public static final DeferredItem<Item> FANTASIMPROMPTU = ITEMS.register("fantasimpromptu", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.FANTASIMPROMPTU_KEY).stacksTo(1)));
    public static final DeferredItem<Item> FATAL = ITEMS.register("fatal", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.FATAL_KEY).stacksTo(1)));
    public static final DeferredItem<Item> FLYMETOTHEMOONCLASSIC = ITEMS.register("flymetothemoonclassic", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.FLYMETOTHEMOONCLASSIC_KEY).stacksTo(1)));
    public static final DeferredItem<Item> FLYMETOTHEMOONMODERN = ITEMS.register("flymetothemoonmodern", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.FLYMETOTHEMOONMODERN_KEY).stacksTo(1)));
    public static final DeferredItem<Item> GODFREY_THE_FIRST_ELDEN_LORD = ITEMS.register("godfrey_the_first_elden_lord", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.GODFREY_KEY).stacksTo(1)));
    public static final DeferredItem<Item> HAPPY_SYMPHONY = ITEMS.register("happy_symphony", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.HAPPY_SIMPHONY_KEY).stacksTo(1)));
    public static final DeferredItem<Item> HOGORA_CHRISTMASS = ITEMS.register("hogora_christmass", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.HOGORA_KEY).stacksTo(1)));
    public static final DeferredItem<Item> I_REALLY_WANT_TO_STAY_IN_YOUR_HOUSE = ITEMS.register("i_really_want_to_stay_in_your_house", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.STAY_IN_HOUSE_KEY).stacksTo(1)));
    public static final DeferredItem<Item> INSOMNIA = ITEMS.register("insomnia", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.INSOMNIA_KEY).stacksTo(1)));
    public static final DeferredItem<Item> KINGDOM = ITEMS.register("kingdom", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.KINGDOM_KEY).stacksTo(1)));
    public static final DeferredItem<Item> LICHDRAGON_FORTISSAX = ITEMS.register("lichdragon_fortissax", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.LICHDRAGON_KEY).stacksTo(1)));
    public static final DeferredItem<Item> LISZT_LIEBESTRAUM_NO_3 = ITEMS.register("liszt_liebestraum_no_3", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.LISZT_KEY).stacksTo(1)));
    public static final DeferredItem<Item> LOBOTOMY_CORPORATION_PREPEARING = ITEMS.register("lobotomy_corporation_prepearing", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.LOBOTOMY_KEY).stacksTo(1)));
    public static final DeferredItem<Item> MALENIA_BLADE_OF_MIQUELLA = ITEMS.register("malenia_blade_of_miquella", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.MALENIA_KEY).stacksTo(1)));
    public static final DeferredItem<Item> MERRYGOAROUND = ITEMS.register("merrygoaround", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.MERRYGOAROUND_KEY).stacksTo(1)));
    public static final DeferredItem<Item> NIGHT_DRIVE = ITEMS.register("night_drive", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.NIGHT_DRIVE_KEY).stacksTo(1)));
    public static final DeferredItem<Item> PERFECT_IDOL = ITEMS.register("perfect_idol", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.PERFECT_IDOL_KEY).stacksTo(1)));
    public static final DeferredItem<Item> POISONBLAST = ITEMS.register("poisonblast", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.POISONBLAST_KEY).stacksTo(1)));
    public static final DeferredItem<Item> PROVANT = ITEMS.register("provant", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.PROVANT_KEY).stacksTo(1)));
    public static final DeferredItem<Item> RADAGON_OF_THE_GOLDEN_ORDER = ITEMS.register("radagon_of_the_golden_order", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.RADAGON_KEY).stacksTo(1)));
    public static final DeferredItem<Item> RED_CRYSTAL_CASTLE = ITEMS.register("red_crystal_castle", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.RED_CRYSTAL_KEY).stacksTo(1)));
    public static final DeferredItem<Item> SILHOUETTE = ITEMS.register("silhouette", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.SILHOUETTE_KEY).stacksTo(1)));
    public static final DeferredItem<Item> SOVIET_HYMN = ITEMS.register("soviet_hymn", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.SOVIET_HYMN_KEY).stacksTo(1)));
    public static final DeferredItem<Item> SPARKSOF_MADNESS = ITEMS.register("sparksof_madness", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.SPARKS_KEY).stacksTo(1)));
    public static final DeferredItem<Item> SPIKERON = ITEMS.register("spikeron", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.SPIKERON_KEY).stacksTo(1)));
    public static final DeferredItem<Item> STAYWITHME = ITEMS.register("staywithme", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.STAY_WITH_ME_KEY).stacksTo(1)));
    public static final DeferredItem<Item> TWILIGHT_VOICE = ITEMS.register("twilight_voice", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.TWILIGHT_KEY).stacksTo(1)));
    public static final DeferredItem<Item> VIVALDIWINTER = ITEMS.register("vivaldiwinter", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.VIVALDI_KEY).stacksTo(1)));
    public static final DeferredItem<Item> WILDFIRE = ITEMS.register("wildfire", () -> new Item(new Item.Properties().jukeboxPlayable(ModSounds.WILDFIRE_KEY).stacksTo(1)));

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}