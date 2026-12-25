package io.github.retried.oldworldfix;

import com.mojang.logging.LogUtils;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

/** Keeps worlds made in Valhelsia 5 5.3.0 intact after the mods were updated. */
@Mod("oldworldfix")
public class OldWorldFix {

    public static final Logger LOGGER = LogUtils.getLogger();

    public OldWorldFix() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(BiomeLayout::onModMismatch);
        MinecraftForge.EVENT_BUS.addListener(RenamedEntries::onMissingMappings);
    }
}
