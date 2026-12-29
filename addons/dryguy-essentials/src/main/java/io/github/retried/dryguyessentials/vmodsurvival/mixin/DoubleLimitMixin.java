package io.github.retried.dryguyessentials.vmodsurvival.mixin;

import net.spaceeye.vmod.limits.DoubleLimit;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/** The toolgun menu accepts "NaN" as a number, and no limit stops it. It must not get to the physics. */
@Mixin(value = DoubleLimit.class, remap = false)
public class DoubleLimitMixin {

    @ModifyVariable(method = "get", at = @At("HEAD"), argsOnly = true)
    private double dryguy$replaceNaN(double value) {
        return Double.isNaN(value) ? -1 : value;
    }
}
