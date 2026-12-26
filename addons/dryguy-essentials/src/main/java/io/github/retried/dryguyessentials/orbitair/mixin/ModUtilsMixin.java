package io.github.retried.dryguyessentials.orbitair.mixin;

import earth.terrarium.ad_astra.common.util.ModUtils;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Orbits are at -270 degrees, and only the bubble of an oxygen distributor protects from that. */
@Mixin(value = ModUtils.class, remap = false)
public abstract class ModUtilsMixin {
    /** The temperature Ad Astra uses inside such a bubble. */
    private static final float ROOM_TEMPERATURE = 20.0F;

    @Inject(method = "getWorldTemperature", at = @At("HEAD"), cancellable = true)
    private static void orbitair$warmOrbit(Level level, CallbackInfoReturnable<Float> cir) {
        if (ModUtils.isOrbitlevel(level)) {
            cir.setReturnValue(ROOM_TEMPERATURE);
        }
    }
}
