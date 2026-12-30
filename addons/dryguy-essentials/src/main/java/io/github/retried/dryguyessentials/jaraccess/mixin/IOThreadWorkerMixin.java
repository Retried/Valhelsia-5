package io.github.retried.dryguyessentials.jaraccess.mixin;

import java.util.concurrent.locks.LockSupport;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import xaero.pac.common.server.io.IOThreadWorker;

/**
 * Open Parties and Claims interrupts its file thread to wake it up for every new task, also while the thread is busy
 * reading a file or loading a class. Java then closes that file, and for a class it is the jar of a mod, see
 * WorldMapSessionMixin. Parking and unparking wakes the thread just as fast and closes nothing.
 */
@Mixin(value = IOThreadWorker.class, remap = false)
public abstract class IOThreadWorkerMixin {

    @Redirect(method = "run", at = @At(value = "INVOKE", target = "Ljava/lang/Thread;sleep(J)V"))
    private void dryguy$park(long millis) {
        LockSupport.parkNanos(this, millis * 1_000_000L);
    }

    @Redirect(method = "enqueueInternal", at = @At(value = "INVOKE", target = "Ljava/lang/Thread;interrupt()V"))
    private void dryguy$unpark(Thread thread) {
        LockSupport.unpark(thread);
    }
}
