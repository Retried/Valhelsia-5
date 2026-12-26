package io.github.retried.dryguyessentials.memoryleak.mixin;

import com.simibubi.create.content.trains.schedule.ScheduleRuntime;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.nbt.CompoundTag;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * At every station Create adds one context per wait condition, but it clears only conditionProgress. The list of
 * contexts grows forever and is saved with the world. Both lists should describe only the current stop.
 */
@Mixin(value = ScheduleRuntime.class, remap = false)
public abstract class ScheduleRuntimeMixin {

    @Shadow
    List<Integer> conditionProgress;

    @Shadow
    List<CompoundTag> conditionContext;

    /** Runs only after the check that the train is in transit, right where conditionProgress is cleared. */
    @Inject(
            method = "destinationReached",
            at = @At(value = "INVOKE", target = "Ljava/util/List;clear()V", ordinal = 0),
            remap = false
    )
    private void leakfix$clearContext(CallbackInfo ci) {
        conditionContext.clear();
    }

    /** Drops what an existing world has already collected. Only the first entries are ever read. */
    @Inject(method = "read", at = @At("RETURN"), remap = false)
    private void leakfix$trimSavedContext(CompoundTag tag, CallbackInfo ci) {
        int used = conditionProgress.size();
        if (conditionContext.size() > used) {
            conditionContext = new ArrayList<>(conditionContext.subList(0, used));
        }
    }
}
