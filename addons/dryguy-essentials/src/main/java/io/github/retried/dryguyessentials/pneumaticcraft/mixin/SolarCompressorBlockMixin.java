package io.github.retried.dryguyessentials.pneumaticcraft.mixin;

import me.desht.pneumaticcraft.common.block.SolarCompressorBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Pouring water into the machine rebuilt its blocks, which duplicated it. This also removes its waterlogged property. */
@Mixin(value = SolarCompressorBlock.class, remap = false)
public abstract class SolarCompressorBlockMixin {
    @Inject(method = "isWaterloggable", at = @At("HEAD"), cancellable = true)
    private void pneumaticcraftfix$keepWaterOut(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(false);
    }
}
