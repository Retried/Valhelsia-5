package io.github.retried.dryguyessentials.vmodsurvival.mixin;

import net.spaceeye.vmod.limits.FloatLimit;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/** The toolgun menu accepts "NaN" as a number, and no limit stops it. It must not get to the physics. */
@Mixin(value = FloatLimit.class, remap = false)
public class FloatLimitMixin {

    @ModifyVariable(method = "get", at = @At("HEAD"), argsOnly = true)
    private float dryguy$replaceNaN(float value) {
        return Float.isNaN(value) ? -1f : value;
    }
}
