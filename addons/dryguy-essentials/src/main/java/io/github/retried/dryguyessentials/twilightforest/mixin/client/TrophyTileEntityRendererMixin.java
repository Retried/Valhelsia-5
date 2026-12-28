package io.github.retried.dryguyessentials.twilightforest.mixin.client;

import io.github.retried.dryguyessentials.twilightforest.client.ItemModelCache;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.client.renderer.tileentity.TrophyTileEntityRenderer;

/** The game creates this renderer again on every resource reload, which is when the cached item models expire. */
@Mixin(TrophyTileEntityRenderer.class)
public abstract class TrophyTileEntityRendererMixin {
    @Inject(method = "<init>", at = @At("RETURN"))
    private void twilightforestfix$resourcesReloaded(BlockEntityRendererProvider.Context context, CallbackInfo ci) {
        ItemModelCache.clearModels();
    }
}
