package io.github.retried.dryguyessentials.visionenhancement.mixin;

import io.github.retried.dryguyessentials.visionenhancement.HelmetNightVision;
import java.util.Collection;
import mezz.jei.common.gui.InventoryEffectRenderer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** JEI keeps this space next to the inventory free for effects. */
@Mixin(value = InventoryEffectRenderer.class, remap = false)
public abstract class InventoryEffectRendererMixin {

    @Redirect(
            method = "getEffectAreas",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/player/LocalPlayer;getActiveEffects()Ljava/util/Collection;",
                    remap = true
            )
    )
    private static Collection<MobEffectInstance> dryguy$hideHelmetNightVision(LocalPlayer player) {
        return HelmetNightVision.hide(player.getActiveEffects());
    }
}
