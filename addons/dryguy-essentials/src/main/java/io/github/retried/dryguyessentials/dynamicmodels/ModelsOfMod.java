package io.github.retried.dryguyessentials.dynamicmodels;

import com.google.common.collect.ForwardingMap;
import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.resources.ResourceLocation;

/**
 * The model registry for a mod that goes through all models to find its own. It lists the models of that mod only, and bakes one
 * when its value is read. The registry of ModernFix lists the few models that are already baked.
 */
public final class ModelsOfMod extends ForwardingMap<ResourceLocation, BakedModel> {
    /** The mods in the pack that go through keySet or entrySet to replace their models. */
    public static final Set<String> MODS = Set.of("ae2", "aether", "alexsmobs", "elevatorid", "twilightforest");

    private final Map<ResourceLocation, BakedModel> registry;
    private final Set<ResourceLocation> locations;

    /** @param locations a copy, because mods add models while they go through it */
    public ModelsOfMod(Map<ResourceLocation, BakedModel> registry, Set<ResourceLocation> locations) {
        this.registry = registry;
        this.locations = locations;
    }

    @Override
    protected Map<ResourceLocation, BakedModel> delegate() {
        return registry;
    }

    @Override
    public BakedModel get(Object key) {
        BakedModel model = registry.get(key);
        return model == null && locations.contains(key) ? registry.get(ModelBakery.MISSING_MODEL_LOCATION) : model;
    }

    @Override
    public boolean containsKey(Object key) {
        return locations.contains(key) || registry.containsKey(key);
    }

    @Override
    public Set<ResourceLocation> keySet() {
        return locations;
    }

    @Override
    public Set<Map.Entry<ResourceLocation, BakedModel>> entrySet() {
        return Maps.asMap(locations, this::get).entrySet();
    }

    @Override
    public Collection<BakedModel> values() {
        return Maps.asMap(locations, this::get).values();
    }

    @Override
    public int size() {
        return locations.size();
    }

    @Override
    public boolean isEmpty() {
        return locations.isEmpty();
    }
}
