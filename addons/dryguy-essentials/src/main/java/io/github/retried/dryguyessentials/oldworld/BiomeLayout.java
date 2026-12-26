package io.github.retried.dryguyessentials.oldworld;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.datafixers.util.Pair;
import com.teamabnormals.blueprint.common.world.modification.ModdedBiomeSlice;
import com.teamabnormals.blueprint.core.util.BiomeUtil;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.storage.LevelResource;
import net.minecraftforge.event.ModMismatchEvent;
import org.apache.maven.artifact.versioning.ArtifactVersion;
import org.apache.maven.artifact.versioning.DefaultArtifactVersion;
import terrablender.api.Region;

/**
 * Blueprint and TerraBlender split the overworld between mods by weight, so a new weight or a new entry moves borders on
 * the whole map and new terrain in an old world does not fit the old one. Atmospheric 5.1 and Environmental 3.1 changed
 * their Blueprint slices, newer versions of Integrated Dynamics added a TerraBlender region.
 * Worlds last saved with older versions of these mods keep the layout they were made with. New worlds are not touched.
 */
public final class BiomeLayout {

    /** Saved in worlds, so it keeps the name from when this was a separate mod. */
    private static final String FILE = "oldworldfix_biomes.txt";
    private static final String OLD = "old";

    /** Slice name and the first version of its mod with the new layout. */
    private static final Map<String, String> SLICES = Map.of("atmospheric", "5.1.0", "environmental", "3.1.0");

    private static final ResourceLocation NEW_REGION = new ResourceLocation("integrateddynamics", "overworld");

    private BiomeLayout() {
    }

    /** Runs before the game overwrites the list of mods saved in the world, the only trace of the previous versions. */
    static void onModMismatch(ModMismatchEvent event) {
        if (event.getLevelDirectory() == null || SLICES.entrySet().stream().noneMatch(mod -> isOlder(event, mod))) {
            return;
        }
        Path file = event.getLevelDirectory().path().resolve("data").resolve(FILE);
        if (Files.exists(file)) {
            return;
        }
        try {
            Files.createDirectories(file.getParent());
            Files.writeString(file, OLD + "\n\n"
                    + "# Written by Dryguy Essentials: this world was made with older versions of Atmospheric and Environmental.\n"
                    + "# old = keep the old biome layout, so new terrain fits the terrain that already exists\n"
                    + "# new = use the current layout with the new biomes, borders of the old terrain will be visible\n");
        } catch (IOException e) {
            OldWorldFix.LOGGER.error("Cannot write {}, new terrain may not fit the old one", file, e);
        }
    }

    private static boolean isOlder(ModMismatchEvent event, Map.Entry<String, String> mod) {
        ArtifactVersion previous = event.getPreviousVersion(mod.getKey());
        return previous != null && previous.compareTo(new DefaultArtifactVersion(mod.getValue())) < 0;
    }

    /** Blueprint: replaces the changed slices in place. The order of the list has to stay, it decides which slice goes where. */
    public static <T> void restoreSlices(MinecraftServer server, List<Pair<T, ModdedBiomeSlice>> slices) {
        if (!usesOldLayout(server)) {
            return;
        }
        ListIterator<Pair<T, ModdedBiomeSlice>> iterator = slices.listIterator();
        while (iterator.hasNext()) {
            Pair<T, ModdedBiomeSlice> entry = iterator.next();
            ResourceLocation name = entry.getSecond().name();
            if (name.getPath().equals("main") && SLICES.containsKey(name.getNamespace())) {
                iterator.set(Pair.of(entry.getFirst(), oldSlice(entry.getSecond())));
            }
        }
    }

    /** TerraBlender: the regions that take part in the draw for each part of the map. */
    public static List<Region> withoutNewRegions(MinecraftServer server, List<Region> regions) {
        if (server == null || !usesOldLayout(server)) {
            return regions;
        }
        return regions.stream().filter(region -> !region.getName().equals(NEW_REGION)).toList();
    }

    private static boolean usesOldLayout(MinecraftServer server) {
        Path file = server.getWorldPath(LevelResource.ROOT).resolve("data").resolve(FILE);
        if (!Files.exists(file)) {
            return false;
        }
        try (var lines = Files.lines(file)) {
            return lines.findFirst().orElse("").trim().equalsIgnoreCase(OLD);
        } catch (IOException e) {
            throw new IllegalStateException("Cannot read " + file + ", loading the world could mix two biome layouts", e);
        }
    }

    /** Both versions list the same climate points in the same order, only the biomes differ. */
    private static ModdedBiomeSlice oldSlice(ModdedBiomeSlice slice) {
        JsonObject old = read(slice.name().getNamespace());
        if (!(slice.provider() instanceof BiomeUtil.MultiNoiseModdedBiomeProvider provider)
                || provider.biomes().values().size() != old.get("points").getAsInt()) {
            OldWorldFix.LOGGER.error("Unknown version of biome slice {}, new terrain may not fit the old one", slice.name());
            return slice;
        }
        List<ResourceKey<Biome>> biomes = new ArrayList<>();
        old.getAsJsonArray("biomes").forEach(name ->
                biomes.add(ResourceKey.create(Registry.BIOME_REGISTRY, new ResourceLocation(name.getAsString()))));
        JsonArray runs = old.getAsJsonArray("runs");
        List<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> points = new ArrayList<>();
        for (int i = 0; i < runs.size(); i += 2) {
            ResourceKey<Biome> biome = biomes.get(runs.get(i).getAsInt());
            for (int j = runs.get(i + 1).getAsInt(); j > 0; j--) {
                points.add(Pair.of(provider.biomes().values().get(points.size()).getFirst(), biome));
            }
        }
        OldWorldFix.LOGGER.info("Using the old layout of biome slice {}", slice.name());
        return new ModdedBiomeSlice(slice.name(), old.get("weight").getAsInt(),
                new BiomeUtil.MultiNoiseModdedBiomeProvider(new Climate.ParameterList<>(points)));
    }

    private static JsonObject read(String mod) {
        String path = "/data/dryguy_essentials/old_biome_slices/" + mod + ".json";
        try (InputStream stream = BiomeLayout.class.getResourceAsStream(path)) {
            return JsonParser.parseReader(new InputStreamReader(stream, StandardCharsets.UTF_8)).getAsJsonObject();
        } catch (IOException e) {
            throw new IllegalStateException("Cannot read " + path, e);
        }
    }
}
