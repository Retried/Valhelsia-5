package io.github.retried.dryguyessentials.memoryleak.mixin;

import appeng.hooks.ticking.TickHandler;
import com.google.common.collect.Multimap;
import io.github.retried.dryguyessentials.memoryleak.StoppableJob;
import java.util.Map;
import java.util.Queue;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Applied Energistics 2 keeps end-of-tick tasks after the world is closed. The next world opened in the same game
 * runs them on blocks of the closed one, waits forever for its stopped server and hangs on the loading screen.
 */
@Mixin(value = TickHandler.class, remap = false)
public abstract class TickHandlerMixin {

    @Shadow
    @Final
    private Queue<?> serverQueue;

    @Shadow
    @Final
    private Map<?, ?> callQueue;

    @Shadow
    @Final
    private Multimap<?, ?> craftingJobs;

    /** Runs after the world is saved and its server has stopped. */
    @Inject(method = "shutdown", at = @At("RETURN"), remap = false)
    private void leakfix$dropTasksOfClosedWorld(CallbackInfo ci) {
        serverQueue.clear();
        callQueue.clear();
        synchronized (craftingJobs) {
            craftingJobs.values().forEach(job -> ((StoppableJob) job).leakfix$stop());
            craftingJobs.clear();
        }
    }
}
