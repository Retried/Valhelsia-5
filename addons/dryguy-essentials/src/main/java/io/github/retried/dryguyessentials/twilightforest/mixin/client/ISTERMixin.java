package io.github.retried.dryguyessentials.twilightforest.mixin.client;

import io.github.retried.dryguyessentials.twilightforest.client.ItemModelCache;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.world.level.block.SkullBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import twilightforest.client.ISTER;
import twilightforest.client.model.tileentity.GenericTrophyModel;
import twilightforest.enums.BossVariant;

import java.util.Map;

/** Trophies and skull candles baked all their models again for every item in every frame. Port of commit 4a4b586e2. */
@Mixin(ISTER.class)
public abstract class ISTERMixin {
    @Redirect(method = "renderByItem", at = @At(value = "INVOKE", remap = false,
            target = "Ltwilightforest/client/renderer/tileentity/TrophyTileEntityRenderer;createTrophyRenderers(Lnet/minecraft/client/model/geom/EntityModelSet;)Ljava/util/Map;"))
    private Map<BossVariant, GenericTrophyModel> twilightforestfix$cachedTrophies(EntityModelSet models) {
        return ItemModelCache.trophies(models);
    }

    @Redirect(method = "renderByItem", at = @At(value = "INVOKE", remap = false,
            target = "Ltwilightforest/client/renderer/tileentity/SkullCandleTileEntityRenderer;createSkullRenderers(Lnet/minecraft/client/model/geom/EntityModelSet;)Ljava/util/Map;"))
    private Map<SkullBlock.Type, SkullModelBase> twilightforestfix$cachedSkulls(EntityModelSet models) {
        return ItemModelCache.skulls(models);
    }
}
