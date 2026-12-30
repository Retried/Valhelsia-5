package io.github.retried.dryguyessentials.dynamicmodels;

import io.github.retried.dryguyessentials.dynamicmodels.mixin.ModelBakeryAccessor;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.client.resources.model.ModelState;
import net.minecraft.client.resources.model.UnbakedModel;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import org.embeddedt.modernfix.api.entrypoint.ModernFixClientIntegration;
import snownee.snow.client.SnowClient;
import snownee.snow.client.model.ModelDefinition;
import snownee.snow.client.model.SnowConnectedModel;
import snownee.snow.client.model.SnowVariantModel;

/**
 * Snowy plants of Snow! Real Magic!, which sets them at the end of ModelBakery.bake and in BlockModelShaper.rebuildCache.
 * With dynamic resources the first is never reached and the second has no effect.
 */
final class SnowVariants implements ModernFixClientIntegration {
    @Override
    public BakedModel onBakedModelLoad(ResourceLocation id, UnbakedModel unbaked, BakedModel baked, ModelState state,
                                       ModelBakery bakery) {
        if (id instanceof ModelResourceLocation location) {
            return hasSnowyTop(location) ? new SnowConnectedModel(baked) : baked;
        }
        ModelDefinition definition = SnowClient.snowVariantMapping.get(id);
        if (definition != null && baked instanceof SnowVariantModel model) {
            model.setSnowVariant(bakery.bake(definition.model, state, ((ModelBakeryAccessor) bakery).dryguy$getAtlasSet()::getSprite));
        }
        return baked;
    }

    /** True for the upper half of a plant whose snowy model depends on the block under the lower half. */
    private static boolean hasSnowyTop(ModelResourceLocation id) {
        for (ModelDefinition definition : SnowClient.snowVariantMapping.values()) {
            if (definition.overrideBlock == null) {
                continue;
            }
            for (ResourceLocation block : definition.overrideBlock) {
                if (block.getNamespace().equals(id.getNamespace()) && block.getPath().equals(id.getPath())
                        && Registry.BLOCK.containsKey(block)) {
                    BlockState state = DynamicModels.findState(id);
                    return state != null && state.hasProperty(DoublePlantBlock.HALF)
                            && state.getValue(DoublePlantBlock.HALF) == DoubleBlockHalf.UPPER;
                }
            }
        }
        return false;
    }
}
