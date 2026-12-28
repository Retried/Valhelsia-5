package io.github.retried.dryguyessentials.orbitair.mixin;

import earth.terrarium.ad_astra.common.util.ModUtils;
import earth.terrarium.ad_astra.common.util.OxygenUtils;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Ad Astra reads "has_oxygen" only for the planet itself, so its data files cannot give an orbit air. */
@Mixin(value = OxygenUtils.class, remap = false)
public abstract class OxygenUtilsMixin {
    @Inject(method = "levelHasOxygen", at = @At("HEAD"), cancellable = true)
    private static void orbitair$airInOrbit(Level level, CallbackInfoReturnable<Boolean> cir) {
        if (ModUtils.isOrbitlevel(level)) {
            cir.setReturnValue(true);
        }
    }
}
