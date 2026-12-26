package io.github.retried.dryguyessentials.oldworld;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Keeps worlds made in Valhelsia 5 5.3.0 intact after the mods were updated. */
public final class OldWorldFix {

    public static final Logger LOGGER = LoggerFactory.getLogger("Dryguy Essentials/old world");

    public OldWorldFix() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(BiomeLayout::onModMismatch);
        MinecraftForge.EVENT_BUS.addListener(RenamedEntries::onMissingMappings);
    }
}
