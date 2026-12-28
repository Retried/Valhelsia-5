package io.github.retried.dryguyessentials.requester.mixin;

import com.almostreliable.merequester.requester.status.PlanState;
import com.almostreliable.merequester.requester.status.StatusState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** All requests shared one "missing" state and could take each other's crafting plan. Now each has its own. */
@Mixin(value = PlanState.class, remap = false)
public class PlanStateMixin {
    @Redirect(
            method = "handle",
            at = @At(
                    value = "FIELD",
                    target = "Lcom/almostreliable/merequester/requester/status/StatusState;MISSING:Lcom/almostreliable/merequester/requester/status/StatusState;"))
    private StatusState dryguy$ownMissingState() {
        return MissingStateInvoker.dryguy$create();
    }
}
