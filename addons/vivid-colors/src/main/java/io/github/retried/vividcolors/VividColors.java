package io.github.retried.vividcolors;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.IExtensionPoint;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.network.NetworkConstants;

@Mod(VividColors.ID)
public final class VividColors {
    public static final String ID = "vividcolors";
    public static final int DEFAULT_STRENGTH = 25;

    static final ForgeConfigSpec CONFIG;
    static final ForgeConfigSpec.IntValue STRENGTH;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
        STRENGTH = builder
            .comment("How much more vivid the world looks, in percent. 0 turns the effect off.")
            .defineInRange("strength", DEFAULT_STRENGTH, 0, 100);
        CONFIG = builder.build();
    }

    public VividColors() {
        ModLoadingContext context = ModLoadingContext.get();
        // Only the player's picture changes, so the server does not need the mod.
        context.registerExtensionPoint(IExtensionPoint.DisplayTest.class,
            () -> new IExtensionPoint.DisplayTest(() -> NetworkConstants.IGNORESERVERONLY, (version, network) -> true));
        if (FMLEnvironment.dist != Dist.CLIENT) {
            return;
        }
        context.registerConfig(ModConfig.Type.CLIENT, CONFIG);
        FMLJavaModLoadingContext.get().getModEventBus().addListener(VividEffect::registerReloadListener);
        if (ModList.get().isLoaded("embeddium")) {
            VideoSettings.register();
        }
    }
}
