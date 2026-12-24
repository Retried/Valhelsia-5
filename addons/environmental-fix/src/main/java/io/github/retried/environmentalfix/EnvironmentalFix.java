package io.github.retried.environmentalfix;

import java.util.Map;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.MissingMappingsEvent;

/** Gives old names to Forge, so items, trades and anything else outside chunk palettes are renamed too. */
@Mod("environmentalfix")
public class EnvironmentalFix {

    private static final Map<String, String> BLOCKS = Map.of(
            "environmental:tall_cattail", "environmental:cattail",
            "environmental:cattail_sprouts", "environmental:cattail_sprout",
            "environmental:tall_dead_bush", "minecraft:dead_bush");

    private static final Map<String, String> ITEMS = Map.of(
            "environmental:tall_cattail", "environmental:cattail",
            "environmental:cattail_seeds", "environmental:cattail",
            "environmental:tall_dead_bush", "minecraft:dead_bush",
            "environmental:apple_pie", "farmersdelight:apple_pie");

    public EnvironmentalFix() {
        MinecraftForge.EVENT_BUS.addListener(this::onMissingMappings);
    }

    private void onMissingMappings(MissingMappingsEvent event) {
        remap(event, ForgeRegistries.BLOCKS, BLOCKS);
        remap(event, ForgeRegistries.ITEMS, ITEMS);
    }

    private static <T> void remap(MissingMappingsEvent event, IForgeRegistry<T> registry, Map<String, String> names) {
        for (MissingMappingsEvent.Mapping<T> mapping : event.getMappings(registry.getRegistryKey(), "environmental")) {
            String name = names.get(mapping.getKey().toString());
            if (name == null) {
                continue;
            }
            ResourceLocation target = new ResourceLocation(name);
            if (registry.containsKey(target)) {
                mapping.remap(registry.getValue(target));
            }
        }
    }
}
