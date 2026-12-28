package io.github.retried.dryguyessentials.ferritecore.mixin;

import io.github.retried.dryguyessentials.ferritecore.SharedArrays;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Block states with the same solid sides share one array. */
@Mixin(targets = "net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase$Cache")
public abstract class BlockStateCacheMixin {
    @Shadow
    @Final
    @Mutable
    private boolean[] faceSturdy;

    @Inject(method = "<init>", at = @At("RETURN"))
    private void ferritecorefix$shareFaceSturdy(CallbackInfo ci) {
        faceSturdy = SharedArrays.share(faceSturdy);
    }
}
