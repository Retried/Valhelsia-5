package io.github.retried.dryguyessentials.hypertubeships.mixin;

import com.pedrorok.hypertube.core.compat.Mods;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Create Hypertube already asks another ship mod, Sable, where a tube on a ship is. Sable does not exist for this version
 * of Minecraft, so its place is free: with this and {@link SableCompatMixin}, Valkyrien Skies answers instead.
 */
@Mixin(value = Mods.class, remap = false)
public abstract class ModsMixin {
    @Inject(method = "isLoaded", at = @At("HEAD"), cancellable = true)
    private void dryguy$askAboutShips(CallbackInfoReturnable<Boolean> cir) {
        if ((Object) this == Mods.SABLE) {
            cir.setReturnValue(true);
        }
    }
}
