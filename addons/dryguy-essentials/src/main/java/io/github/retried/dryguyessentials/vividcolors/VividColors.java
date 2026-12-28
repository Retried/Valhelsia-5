package io.github.retried.dryguyessentials.vividcolors;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

/** The strength setting. The effect itself is in VividEffect. */
public final class VividColors {
    public static final int DEFAULT_STRENGTH = 25;

    static final ForgeConfigSpec CONFIG;
    static final ForgeConfigSpec.IntValue STRENGTH;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
        STRENGTH = builder
            .comment("How much more vivid the world looks, in percent. 0 turns the effect off.")
            .defineInRange("vividColorsStrength", DEFAULT_STRENGTH, 0, 100);
        CONFIG = builder.build();
    }

    private VividColors() {
    }

    /** Only on the client. */
    public static void register() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, CONFIG);
        FMLJavaModLoadingContext.get().getModEventBus().addListener(VividEffect::registerReloadListener);
        if (ModList.get().isLoaded("embeddium")) {
            VideoSettings.register();
        }
    }
}
