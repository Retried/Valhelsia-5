package io.github.retried.dryguyessentials.fancymenu.mixin;

import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * FancyMenu divides by the tile size when it draws a button background. A button that is 0 or 1 pixel wide
 * gives a tile size of 0, and the game crashes. There is nothing to draw in that case, so skip the call.
 * Reported to the author: https://github.com/Keksuccino/FancyMenu/issues/1951
 */
@Pseudo
@Mixin(targets = "de.keksuccino.fancymenu.util.rendering.gui.GuiGraphics", remap = false)
public abstract class GuiGraphicsMixin {

    @Inject(
            method = "blitRepeating(Lnet/minecraft/resources/ResourceLocation;IIIIIIII)V",
            at = @At("HEAD"),
            cancellable = true,
            remap = false
    )
    private void fancymenufix$skipEmptyArea(ResourceLocation texture, int x, int y, int width, int height, int u, int v,
                                            int tileWidth, int tileHeight, CallbackInfo ci) {
        if (width <= 0 || height <= 0 || tileWidth <= 0 || tileHeight <= 0) {
            ci.cancel();
        }
    }
}
