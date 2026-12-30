package io.github.retried.dryguyessentials.dynamicmodels;

import com.mojang.datafixers.util.Pair;
import io.github.retried.dryguyessentials.dynamicmodels.mixin.CTMPropertiesLoaderAccessor;
import io.github.retried.dryguyessentials.dynamicmodels.mixin.ModelBakeryAccessor;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import me.pepperbell.continuity.client.mixinterface.SpriteAtlasTextureDataExtension;
import me.pepperbell.continuity.client.model.CTMUnbakedModel;
import me.pepperbell.continuity.client.model.EmissiveUnbakedModel;
import me.pepperbell.continuity.client.resource.CTMLoadingContainer;
import net.minecraft.client.renderer.block.model.BlockModel;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.Material;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.client.resources.model.ModelState;
import net.minecraft.client.resources.model.UnbakedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.BlockState;
import org.embeddedt.modernfix.api.entrypoint.ModernFixClientIntegration;

/**
 * Connected and glowing textures of Connectedness for models that are baked later. Connectedness wraps all models at once while the
 * game loads them and then forgets its rules, so every ModelBakery keeps its own copy. The choice of rules is the same as in
 * ModelWrappingHandler of Connectedness.
 */
public final class ConnectedTextures {
    private final List<CTMLoadingContainer<?>> blockRules;
    private final List<CTMLoadingContainer<?>> textureRules;
    private final Set<Material> glowing = new HashSet<>();

    /** Takes the rules that Connectedness has loaded and has not cleared yet. */
    public ConnectedTextures(Map<ResourceLocation, Pair<TextureAtlas, TextureAtlas.Preparations>> atlases) {
        blockRules = List.copyOf(CTMPropertiesLoaderAccessor.dryguy$getBlockRules());
        textureRules = List.copyOf(CTMPropertiesLoaderAccessor.dryguy$getTextureRules());
        atlases.forEach((atlas, pair) -> {
            Map<ResourceLocation, ResourceLocation> emissive =
                    ((SpriteAtlasTextureDataExtension) pair.getSecond()).continuity$getEmissiveIdMap();
            if (emissive != null) {
                emissive.keySet().forEach(sprite -> glowing.add(new Material(atlas, sprite)));
            }
        });
    }

    /** Adds the textures of the rules, which no model file mentions, to the textures that the game loads. */
    public static void addTextures(Set<Material> materials) {
        Set<CTMLoadingContainer<?>> used = new HashSet<>(CTMPropertiesLoaderAccessor.dryguy$getBlockRules());
        for (CTMLoadingContainer<?> rule : CTMPropertiesLoaderAccessor.dryguy$getTextureRules()) {
            if (affectsAny(rule, materials)) {
                used.add(rule);
            }
        }
        for (CTMLoadingContainer<?> rule : List.copyOf(used)) {
            if (rule.getRecursiveMultipassDependents() != null) {
                used.addAll(rule.getRecursiveMultipassDependents());
            }
        }
        used.forEach(rule -> materials.addAll(rule.getProperties().getTextureDependencies()));
    }

    private static boolean affectsAny(CTMLoadingContainer<?> rule, Collection<Material> materials) {
        for (Material material : materials) {
            if (rule.getProperties().affectsTexture(material.texture())) {
                return true;
            }
        }
        return false;
    }

    private BakedModel wrap(ResourceLocation id, UnbakedModel unbaked, BakedModel baked, ModelState modelState, ModelBakery bakery) {
        boolean ofBlock = id instanceof ModelResourceLocation location && !location.getVariant().equals("inventory");
        boolean connects = ofBlock && !(blockRules.isEmpty() && textureRules.isEmpty());
        if (!connects && glowing.isEmpty() || unbaked == bakery.getModel(ModelBakery.MISSING_MODEL_LOCATION)) {
            return baked;
        }
        Collection<Material> materials = unbaked.getMaterials(bakery::getModel, new HashSet<>());
        boolean glows = !Collections.disjoint(glowing, materials);
        if (!connects && !glows || usesUndeclaredModels(unbaked, bakery)) {
            return baked;
        }
        if (connects) {
            baked = wrapConnected((ModelResourceLocation) id, unbaked, baked, modelState, bakery, materials);
        }
        if (glows) {
            baked = new EmissiveUnbakedModel(unbaked).wrapBaked(baked, bakery, sprites(bakery), modelState, id);
        }
        return baked;
    }

    /**
     * True for a model that uses models it does not declare, such as floating flowers of Botania and cables of AE2. When all models
     * are loaded at once, Connectedness does not find those and leaves the model alone.
     */
    private static boolean usesUndeclaredModels(UnbakedModel model, ModelBakery bakery) {
        Map<ResourceLocation, UnbakedModel> declared = new HashMap<>();
        List<BlockModel> customModels = new ArrayList<>();
        Deque<UnbakedModel> queue = new ArrayDeque<>(List.of(model));
        while (!queue.isEmpty()) {
            UnbakedModel next = queue.remove();
            if (next instanceof BlockModel blockModel && blockModel.customData.hasCustomGeometry()) {
                customModels.add(blockModel);
            }
            for (ResourceLocation id : next.getDependencies()) {
                if (!declared.containsKey(id)) {
                    UnbakedModel dependency = bakery.getModel(id);
                    declared.put(id, dependency);
                    queue.add(dependency);
                }
            }
        }
        // ModernFix remembers the result of getMaterials of vanilla models, so the geometry of the mods has to be asked directly.
        boolean[] undeclared = {false};
        for (BlockModel customModel : customModels) {
            customModel.customData.getTextureDependencies(id -> {
                undeclared[0] |= !declared.containsKey(id) && !id.equals(ModelBakery.MISSING_MODEL_LOCATION);
                return bakery.getModel(id);
            }, new HashSet<>());
        }
        return undeclared[0];
    }

    private BakedModel wrapConnected(ModelResourceLocation id, UnbakedModel unbaked, BakedModel baked, ModelState modelState,
                                     ModelBakery bakery, Collection<Material> materials) {
        BlockState state = DynamicModels.findState(id);
        List<CTMLoadingContainer<?>> rules = new ArrayList<>();
        if (state != null) {
            for (CTMLoadingContainer<?> rule : blockRules) {
                if (rule.getProperties().affectsBlockState(state)) {
                    rules.add(rule);
                }
            }
        }
        for (CTMLoadingContainer<?> rule : textureRules) {
            if (affectsAny(rule, materials)) {
                rules.add(rule);
            }
        }
        if (rules.isEmpty()) {
            return baked;
        }
        rules.sort(Collections.reverseOrder());

        Set<CTMLoadingContainer<?>> dependents = new HashSet<>();
        for (CTMLoadingContainer<?> rule : rules) {
            if (rule.getRecursiveMultipassDependents() != null) {
                dependents.addAll(rule.getRecursiveMultipassDependents());
            }
        }
        dependents.removeIf(rule -> rule.getProperties().affectsBlockStates()
                && (state == null || !rule.getProperties().affectsBlockState(state)));
        List<CTMLoadingContainer<?>> multipassRules = null;
        if (!dependents.isEmpty()) {
            multipassRules = new ArrayList<>(dependents);
            multipassRules.sort(Collections.reverseOrder());
        }
        return new CTMUnbakedModel(unbaked, rules, multipassRules)
                .wrapBaked(baked, bakery, sprites(bakery), modelState, id);
    }

    private static Function<Material, TextureAtlasSprite> sprites(ModelBakery bakery) {
        return ((ModelBakeryAccessor) bakery).dryguy$getAtlasSet()::getSprite;
    }

    /** Implemented by ModelBakery. */
    public interface Holder {
        ConnectedTextures dryguy$getConnectedTextures();
    }

    static final class Integration implements ModernFixClientIntegration {
        @Override
        public BakedModel onBakedModelLoad(ResourceLocation id, UnbakedModel unbaked, BakedModel baked, ModelState state,
                                           ModelBakery bakery) {
            ConnectedTextures textures = ((Holder) bakery).dryguy$getConnectedTextures();
            return textures == null || baked == null ? baked : textures.wrap(id, unbaked, baked, state, bakery);
        }
    }
}
