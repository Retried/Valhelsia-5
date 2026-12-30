package io.github.retried.dryguyessentials.visionenhancement.mixin;

import io.github.retried.dryguyessentials.visionenhancement.HelmetNightVision;
import java.util.Collection;
import dlovin.inventoryhud.gui.renderers.PotionRenderer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** The list with timers that Inventory HUD draws on the screen. */
@Mixin(value = PotionRenderer.class, remap = false)
public abstract class PotionRendererMixin {

    @Redirect(
            method = "filteredEffects",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/player/LocalPlayer;getActiveEffects()Ljava/util/Collection;",
                    remap = true
            )
    )
    private Collection<MobEffectInstance> dryguy$hideHelmetNightVision(LocalPlayer player) {
        return HelmetNightVision.hide(player.getActiveEffects());
    }
}
