package io.github.retried.dryguyessentials.oldworld;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.MissingMappingsEvent;

/** Entries that the updated mods removed or renamed without telling Forge, and what replaces them. */
final class RenamedEntries {

    /** Quark's hollow logs from Every Compat. A full log of the same wood keeps the axis, the other choice is a hole. */
    private static final Map<String, String> HOLLOW_LOGS = Map.ofEntries(
            Map.entry("everycomp:q/ad_astra/hollow_aeronos_log", "ad_astra:aeronos_stem"),
            Map.entry("everycomp:q/ad_astra/hollow_strophar_log", "ad_astra:strophar_stem"),
            Map.entry("everycomp:q/ars_nouveau/hollow_archwood_log", "ars_nouveau:blue_archwood_log"),
            Map.entry("everycomp:q/blue_skies/hollow_crystallized_log", "blue_skies:crystallized_log"),
            Map.entry("everycomp:q/domum_ornamentum/hollow_cactus_extra_log", "domum_ornamentum:cactus_extra"),
            Map.entry("everycomp:q/domum_ornamentum/hollow_cactus_log", "domum_ornamentum:green_cactus_extra"),
            Map.entry("everycomp:q/enlightened_end/hollow_cerulean_log", "enlightened_end:cerulean_log"),
            Map.entry("everycomp:q/forbidden_arcanus/hollow_edelwood_log", "forbidden_arcanus:edelwood_log"),
            Map.entry("everycomp:q/forbidden_arcanus/hollow_fungyss_log", "forbidden_arcanus:fungyss_stem"),
            Map.entry("everycomp:q/integrateddynamics/hollow_menril_log", "integrateddynamics:menril_log"),
            Map.entry("everycomp:q/valhelsia_structures/hollow_lapidified_jungle_log",
                    "valhelsia_structures:lapidified_jungle_log"));

    private static final Map<String, String> BLOCKS = with(HOLLOW_LOGS, Map.of(
            "everycomp:q/ecologics/stripped_flowering_azalea_post", "everycomp:q/ecologics/stripped_azalea_post",
            "environmental:cattail_seed_sack", "environmental:cattail_fluff_block",
            "environmental:truffle_crate", "minecraft:barrel"));

    private static final Map<String, String> ITEMS = with(HOLLOW_LOGS, Map.of(
            "everycomp:q/ecologics/stripped_flowering_azalea_post", "everycomp:q/ecologics/stripped_azalea_post",
            "abnormals_delight:passionfruit_glazed_duck", "abnormals_delight:passion_fruit_glazed_duck",
            "atmospheric:passionfruit_crate", "atmospheric:passion_fruit_crate",
            "atmospheric:shimmering_passionfruit_crate", "atmospheric:shimmering_passion_fruit_crate",
            "environmental:cattail_seed_sack", "environmental:cattail_fluff_block",
            "environmental:truffle_crate", "environmental:truffle",
            "environmental:truffle_mash", "environmental:truffle",
            "environmental:truffle_pie", "environmental:truffle",
            "exquisito:battenberg_cake", "exquisito:exquisite_battenberg_cake"));

    private static final Map<String, String> ENTITIES = Map.of(
            "environmental:fennec_fox", "minecraft:fox",
            "environmental:zombie_deer", "environmental:deer",
            "rottencreatures:flying_scarab", "rottencreatures:scarab");

    /** The old potions gave extra hearts. No other potion does that, regeneration is the closest one. */
    private static final Map<String, String> POTIONS = Map.of(
            "environmental:vitality", "minecraft:regeneration",
            "environmental:vitality_strong", "minecraft:strong_regeneration");

    private RenamedEntries() {
    }

    static void onMissingMappings(MissingMappingsEvent event) {
        remap(event, ForgeRegistries.BLOCKS, BLOCKS);
        remap(event, ForgeRegistries.ITEMS, ITEMS);
        remap(event, ForgeRegistries.ENTITY_TYPES, ENTITIES);
        remap(event, ForgeRegistries.POTIONS, POTIONS);
    }

    private static <T> void remap(MissingMappingsEvent event, IForgeRegistry<T> registry, Map<String, String> names) {
        ResourceKey<? extends net.minecraft.core.Registry<T>> key = registry.getRegistryKey();
        for (MissingMappingsEvent.Mapping<T> mapping : event.getAllMappings(key)) {
            String name = names.get(mapping.getKey().toString());
            if (name == null) {
                continue;
            }
            ResourceLocation target = new ResourceLocation(name);
            if (registry.containsKey(target)) {
                mapping.remap(registry.getValue(target));
            } else {
                OldWorldFix.LOGGER.warn("Cannot replace {}, {} does not exist", mapping.getKey(), target);
            }
        }
    }

    private static Map<String, String> with(Map<String, String> first, Map<String, String> second) {
        Map<String, String> all = new HashMap<>(first);
        all.putAll(second);
        return Map.copyOf(all);
    }
}
