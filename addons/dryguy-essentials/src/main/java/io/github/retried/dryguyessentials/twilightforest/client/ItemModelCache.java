package io.github.retried.dryguyessentials.twilightforest.client;

import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.world.level.block.SkullBlock;
import twilightforest.client.ISTER;
import twilightforest.client.model.tileentity.GenericTrophyModel;
import twilightforest.client.renderer.tileentity.SkullCandleTileEntityRenderer;
import twilightforest.client.renderer.tileentity.TrophyTileEntityRenderer;
import twilightforest.enums.BossVariant;

import java.util.Map;

/** Keeps what Twilight Forest builds again for every rendered item in every frame. Used on the render thread only. */
public final class ItemModelCache {
    private static ISTER renderer;
    private static Map<BossVariant, GenericTrophyModel> trophies;
    private static Map<SkullBlock.Type, SkullModelBase> skulls;

    private ItemModelCache() {
    }

    public static ISTER renderer() {
        if (renderer == null) {
            renderer = new ISTER();
        }
        return renderer;
    }

    public static Map<BossVariant, GenericTrophyModel> trophies(EntityModelSet models) {
        if (trophies == null) {
            trophies = TrophyTileEntityRenderer.createTrophyRenderers(models);
        }
        // The inventory icon opens the hydra's mouth. A new model has it closed.
        trophies.get(BossVariant.HYDRA).openMouthForTrophy(0.0F);
        return trophies;
    }

    public static Map<SkullBlock.Type, SkullModelBase> skulls(EntityModelSet models) {
        if (skulls == null) {
            skulls = SkullCandleTileEntityRenderer.createSkullRenderers(models);
        }
        return skulls;
    }

    /** Models depend on the resource packs, so they are dropped on every resource reload. */
    public static void clearModels() {
        trophies = null;
        skulls = null;
    }
}
