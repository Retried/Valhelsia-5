package io.github.retried.dryguyessentials;

import java.util.List;
import net.minecraftforge.fml.loading.LoadingModList;

/** The parts of this mod. Each one works only with the mods it needs and does nothing without them. */
public enum Fix {
    BACKUP("backupfix", "simplebackups"),
    BACKTANK_INFO(null, "jadeaddons", "create"),
    BLUEPRINT(null, "framedblocks"),
    CANNON_CLAIMS(null, "createbigcannons", "openpartiesandclaims"),
    CHISELING_PAGE(null, "emi", "rechiseled"),
    CHUNK_SENDING(null, "chunksending"),
    CONTRAPTION_STORAGE(null, "smartercontraptionstorage"),
    COOKING_POT(null, "farmersdelight"),
    COPYCAT_GATE(null, "create_connected", "copycats"),
    CROSSBOW(null, "immersive_aircraft"),
    DRAGON_FRUIT(null, "atmospheric"),
    DREAMS_DESIRES(null, "create_dd"),
    DYNAMIC_MODELS(null, "modernfix"),
    EFFORTLESS_BUILDING("effortlessbuildingfix", "effortlessbuilding"),
    ENTITY_DATA("entitydataorder"),
    ESTROGEN(null, "estrogen"),
    EVERY_COMPAT("everycompfix", "everycomp"),
    FANCY_MENU("fancymenufix", "fancymenu"),
    FERRITE_CORE(null, "ferritecore"),
    FLUID_TOOLTIP(null, "nitrogen_internals", "jei"),
    HARVESTER(null, "create"),
    HOLO_REMOTE(null, "moreminecarts"),
    HYPERTUBE_SHIPS(null, "create_hypertube", "valkyrienskies"),
    JAR_ACCESS(null),
    MALUM_PARTICLES(null, "malum", "lodestone"),
    MALUM_SIGNS(null, "malum"),
    MEKANISM(null, "mekanism"),
    MEMORY_LEAK("leakfix"),
    MILK_CAULDRON(null, "windswept", "neapolitan"),
    MOUNTED_STORAGE(null, "create"),
    MULTIBLOCK_LIST("multiblocklistfix", "immersiveengineering"),
    OLD_PLANTS("environmentalfix", "environmental"),
    OLD_STRUCTURES(null, "modernfix"),
    OLD_WORLD("oldworldfix", "terrablender", "blueprint", "atmospheric", "environmental"),
    ORBIT_AIR("orbitair", "ad_astra"),
    PISTONS(null, "quark"),
    PNEUMATICCRAFT(null, "pneumaticcraft"),
    RAIDER_CLAIMS(null, "openpartiesandclaims"),
    REQUESTER(null, "merequester"),
    SHIP_CANNONS(null, "createbigcannons", "valkyrienskies"),
    SHIP_CLAIMS(null, "valkyrienskies", "openpartiesandclaims"),
    SHIP_DELETION(null, "valkyrienskies"),
    SHIP_MENUS(null, "valkyrienskies"),
    SOULBOUND(null, "ensorcellation"),
    SPAWNER("spawnerfix", "openpartiesandclaims"),
    TRACKWORK(null, "trackwork"),
    TRADE_LIST("tradelistfix", "jeresources"),
    TWILIGHT_FOREST("twilightforestfix", "twilightforest"),
    UNLOADED_SECTIONS(null, "embeddium"),
    VISION_ENHANCEMENT(null, "mekanism"),
    VIVID_COLORS("vividcolors"),
    VMOD_SURVIVAL(null, "the_vmod", "valkyrienskies"),
    VOID_STORAGE(null, "createutilities"),
    WIRELESS_TERMINAL(null, "ae2wtlib");

    private final String separateMod;
    private final List<String> requiredMods;

    /** @param separateMod the mod that this part used to be. If it is still installed, it does the work alone.
     *                    Null if it never was a separate mod. */
    Fix(String separateMod, String... requiredMods) {
        this.separateMod = separateMod;
        this.requiredMods = List.of(requiredMods);
    }

    /** Works before mods are constructed too, when mixins are chosen. */
    public boolean isActive() {
        return (separateMod == null || !isLoaded(separateMod)) && requiredMods.stream().allMatch(Fix::isLoaded);
    }

    static boolean isLoaded(String mod) {
        return LoadingModList.get().getModFileById(mod) != null;
    }

    /** Finds the part by its package, for example "memoryleak" for MEMORY_LEAK. */
    static Fix ofPackage(String name) {
        for (Fix fix : values()) {
            if (fix.name().replace("_", "").equalsIgnoreCase(name)) {
                return fix;
            }
        }
        throw new IllegalArgumentException("No fix has the package " + name);
    }
}
