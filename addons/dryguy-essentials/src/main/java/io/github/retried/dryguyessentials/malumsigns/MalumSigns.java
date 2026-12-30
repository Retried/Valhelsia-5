package io.github.retried.dryguyessentials.malumsigns;

import net.minecraft.client.renderer.Sheets;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

/**
 * Malum never tells the game which textures its signs have, so drawing a Runewood or Soulwood sign, or opening its
 * editor, crashed the game. The textures themselves are in the mod.
 */
public final class MalumSigns {
    private MalumSigns() {
    }

    public static void register() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(MalumSigns::addTextures);
    }

    private static void addTextures(FMLClientSetupEvent event) {
        event.enqueueWork(() -> WoodType.values()
                .filter(type -> type.name().startsWith("malum:") && !Sheets.SIGN_MATERIALS.containsKey(type))
                .toList()
                .forEach(Sheets::addWoodType));
    }
}
