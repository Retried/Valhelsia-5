package io.github.retried.dryguyessentials;

import java.util.List;
import net.minecraftforge.fml.loading.LoadingModList;

/** The parts of this mod. Each one works only with the mods it needs and does nothing without them. */
public enum Fix {
    BACKUP("backupfix", "simplebackups"),
    ENTITY_DATA("entitydataorder"),
    EVERY_COMPAT("everycompfix", "everycomp"),
    FANCY_MENU("fancymenufix", "fancymenu"),
    MEMORY_LEAK("leakfix"),
    MULTIBLOCK_LIST("multiblocklistfix", "immersiveengineering"),
    OLD_PLANTS("environmentalfix", "environmental"),
    OLD_WORLD("oldworldfix", "terrablender", "blueprint", "atmospheric", "environmental"),
    ORBIT_AIR("orbitair", "ad_astra"),
    SPAWNER("spawnerfix", "openpartiesandclaims"),
    TRADE_LIST("tradelistfix", "jeresources"),
    TWILIGHT_FOREST("twilightforestfix", "twilightforest"),
    VIVID_COLORS("vividcolors");

    private final String separateMod;
    private final List<String> requiredMods;

    /** @param separateMod the mod that this part used to be. If it is still installed, it does the work alone. */
    Fix(String separateMod, String... requiredMods) {
        this.separateMod = separateMod;
        this.requiredMods = List.of(requiredMods);
    }

    /** Works before mods are constructed too, when mixins are chosen. */
    public boolean isActive() {
        return !isLoaded(separateMod) && requiredMods.stream().allMatch(Fix::isLoaded);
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
