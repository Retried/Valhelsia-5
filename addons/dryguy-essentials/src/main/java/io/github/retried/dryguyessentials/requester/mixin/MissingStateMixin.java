package io.github.retried.dryguyessentials.requester.mixin;

import appeng.api.stacks.AEKey;
import com.almostreliable.merequester.requester.RequesterBlockEntity;
import com.almostreliable.merequester.requester.Requests;
import com.almostreliable.merequester.requester.status.MissingState;
import com.almostreliable.merequester.requester.status.PlanState;
import com.almostreliable.merequester.requester.status.RequestStatus;
import com.almostreliable.merequester.requester.status.StatusState;
import java.util.Objects;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** A request without ingredients planned its crafting again all the time. Now it waits 1 second, then up to 30. */
@Mixin(value = MissingState.class, remap = false)
public class MissingStateMixin {
    @Unique
    private static final int DRYGUY$FIRST_DELAY = 20;

    @Unique
    private static final int DRYGUY$LAST_DELAY = 600;

    @Unique
    private int dryguy$delay = DRYGUY$FIRST_DELAY;

    @Unique
    private long dryguy$nextTry = -1;

    @Unique
    private PlanState dryguy$plan;

    @Unique
    private AEKey dryguy$key;

    @Unique
    private long dryguy$batch;

    @Inject(method = "handle", at = @At("HEAD"), cancellable = true)
    private void dryguy$wait(RequesterBlockEntity host, int slot, CallbackInfoReturnable<StatusState> cir) {
        cir.setReturnValue(dryguy$next(host, slot));
    }

    @Unique
    private StatusState dryguy$next(RequesterBlockEntity host, int slot) {
        StatusState self = (StatusState) this;
        Level level = host.getLevel();
        if (level == null) {
            return self;
        }
        Requests.Request request = host.getRequests().get(slot);
        if (dryguy$key == null) {
            dryguy$key = request.getKey();
            dryguy$batch = request.getBatch();
        } else if (!Objects.equals(dryguy$key, request.getKey()) || dryguy$batch != request.getBatch()) {
            // The player changed the request, so it starts again at once.
            return StatusState.IDLE;
        }
        if (dryguy$plan != null) {
            if (!((PlanStateAccessor) (Object) dryguy$plan).dryguy$getFuture().isDone()) {
                return self;
            }
            StatusState result = dryguy$plan.handle(host, slot);
            dryguy$plan = null;
            if (result.type() != RequestStatus.MISSING) {
                return result;
            }
            dryguy$delay = Math.min(dryguy$delay * 2, DRYGUY$LAST_DELAY);
            dryguy$nextTry = level.getGameTime() + dryguy$delay;
            return self;
        }
        if (StatusState.IDLE.handle(host, slot) != StatusState.REQUEST) {
            return StatusState.IDLE;
        }
        if (dryguy$nextTry < 0) {
            dryguy$nextTry = level.getGameTime() + dryguy$delay;
        }
        if (level.getGameTime() < dryguy$nextTry) {
            return self;
        }
        StatusState result = StatusState.REQUEST.handle(host, slot);
        if (result instanceof PlanState plan) {
            dryguy$plan = plan;
            return self;
        }
        return result;
    }
}
