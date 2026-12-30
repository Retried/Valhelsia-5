package io.github.retried.dryguyessentials.visionenhancement.mixin;

import io.github.retried.dryguyessentials.visionenhancement.HelmetNightVision;
import java.util.Collection;
import net.minecraft.client.gui.screens.inventory.EffectRenderingInventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** The list in the inventory. EMI adds the second method for effects above the inventory, so this has to apply after EMI. */
@Mixin(value = EffectRenderingInventoryScreen.class, priority = 1100)
public abstract class EffectScreenMixin {

    @Redirect(
            method = {"renderEffects", "emi$drawCenteredEffects"},
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/player/LocalPlayer;getActiveEffects()Ljava/util/Collection;"
            )
    )
    private Collection<MobEffectInstance> dryguy$hideHelmetNightVision(LocalPlayer player) {
        return HelmetNightVision.hide(player.getActiveEffects());
    }
}
