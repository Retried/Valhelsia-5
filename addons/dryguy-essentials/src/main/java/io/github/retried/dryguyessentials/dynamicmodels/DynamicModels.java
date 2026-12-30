package io.github.retried.dryguyessentials.dynamicmodels;

import io.github.retried.dryguyessentials.Fix;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.fml.loading.LoadingModList;
import org.embeddedt.modernfix.ModernFixClient;
import org.embeddedt.modernfix.core.ModernFixMixinPlugin;
import org.embeddedt.modernfix.dynamicresources.ModelBakeryHelpers;

/** Dynamic resources of ModernFix: models are baked when they are first drawn. Mods that change models while the game starts miss them. */
public final class DynamicModels {

    private DynamicModels() {
    }

    /** Works before mods are constructed too, when mixins are chosen. */
    public static boolean isEnabled() {
        return Fix.DYNAMIC_MODELS.isActive()
                && ModernFixMixinPlugin.instance.isOptionEnabled("perf.dynamic_resources.DryguyEssentials");
    }

    public static void register() {
        if (!isEnabled()) {
            return;
        }
        // Snow variants come first: they are set on the model itself, which the other two wrap.
        if (LoadingModList.get().getModFileById("snowrealmagic") != null) {
            ModernFixClient.CLIENT_INTEGRATIONS.add(new SnowVariants());
        }
        if (LoadingModList.get().getModFileById("connectedness") != null) {
            ModernFixClient.CLIENT_INTEGRATIONS.add(new ConnectedTextures.Integration());
        }
    }

    /** Null for models that belong to no block state, such as the one of the item frame. */
    static BlockState findState(ModelResourceLocation id) {
        return Registry.BLOCK.getOptional(new ResourceLocation(id.getNamespace(), id.getPath())).map(block -> {
            try {
                return ModelBakeryHelpers.getBlockStatesForMRL(block.getStateDefinition(), id).get(0);
            } catch (RuntimeException e) {
                return null; // a variant that is not made of the properties of the block
            }
        }).orElse(null);
    }
}
