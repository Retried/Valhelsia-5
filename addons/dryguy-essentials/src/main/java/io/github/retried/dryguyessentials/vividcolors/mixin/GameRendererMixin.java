package io.github.retried.dryguyessentials.vividcolors.mixin;

import io.github.retried.dryguyessentials.vividcolors.VividEffect;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
    @Inject(
        method = "render",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/LevelRenderer;doEntityOutline()V",
            shift = At.Shift.AFTER
        )
    )
    private void vividcolors$recolorWorld(float partialTick, long nanoTime, boolean renderLevel, CallbackInfo ci) {
        VividEffect.apply(partialTick);
    }
}
