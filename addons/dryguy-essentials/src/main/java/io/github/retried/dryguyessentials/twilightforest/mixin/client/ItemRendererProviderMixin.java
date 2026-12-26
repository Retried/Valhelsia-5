package io.github.retried.dryguyessentials.twilightforest.mixin.client;

import io.github.retried.dryguyessentials.twilightforest.client.ItemModelCache;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Every call created a new renderer with nine block entities. Port of Twilight Forest commit be0d81119. */
@Mixin(targets = {
        "twilightforest.init.TFBlockItems$1$1",
        "twilightforest.init.TFBlockItems$2$1",
        "twilightforest.init.TFBlockItems$3$1",
        "twilightforest.init.TFBlockItems$4$1",
        "twilightforest.init.TFBlockItems$5$1"
}, remap = false)
public abstract class ItemRendererProviderMixin {
    @Inject(method = "getCustomRenderer", at = @At("HEAD"), cancellable = true, remap = false)
    private void twilightforestfix$reuseRenderer(CallbackInfoReturnable<BlockEntityWithoutLevelRenderer> cir) {
        cir.setReturnValue(ItemModelCache.renderer());
    }
}
