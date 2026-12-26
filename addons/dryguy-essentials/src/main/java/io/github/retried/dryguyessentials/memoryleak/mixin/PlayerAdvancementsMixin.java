package io.github.retried.dryguyessentials.memoryleak.mixin;

import io.github.retried.dryguyessentials.memoryleak.ClosedWorld;
import net.minecraft.server.PlayerAdvancements;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = PlayerAdvancements.class, remap = false)
public abstract class PlayerAdvancementsMixin {

    @Inject(method = "<init>", at = @At("RETURN"), remap = false)
    private void leakfix$track(CallbackInfo ci) {
        ClosedWorld.track((PlayerAdvancements) (Object) this);
    }
}
