package io.github.retried.dryguyessentials.voidstorage.mixin;

import com.simibubi.create.content.contraptions.Contraption;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Create Utilities forgets that the chest of a minecart is not a part of the contraption, so taking the contraption
 * apart emptied the minecart. The lower priority makes this check run before the one of Create Utilities.
 */
@Mixin(value = Contraption.ContraptionInvWrapper.class, remap = false, priority = 900)
public abstract class SlotExternalMixin {
    @Shadow
    @Final
    protected boolean isExternal;

    @Inject(method = "isSlotExternal", at = @At("HEAD"), cancellable = true)
    private void dryguy$keepExternal(int slot, CallbackInfoReturnable<Boolean> cir) {
        if (isExternal) {
            cir.setReturnValue(true);
        }
    }
}
