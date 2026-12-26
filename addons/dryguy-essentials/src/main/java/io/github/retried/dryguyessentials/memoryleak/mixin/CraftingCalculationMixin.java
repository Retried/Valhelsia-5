package io.github.retried.dryguyessentials.memoryleak.mixin;

import appeng.crafting.CraftingCalculation;
import io.github.retried.dryguyessentials.memoryleak.StoppableJob;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Between ticks a calculation sleeps in its own thread. When the world closes no tick comes and it sleeps forever. */
@Mixin(value = CraftingCalculation.class, remap = false)
public abstract class CraftingCalculationMixin implements StoppableJob {

    @Shadow
    @Final
    private Object monitor;

    @Shadow
    private boolean running;

    @Unique
    private volatile boolean leakfix$stopped;

    /** Ends the calculation the same way as an interruption, which it handles itself. */
    @Inject(method = "handlePausing", at = @At("HEAD"), remap = false)
    private void leakfix$endStopped(CallbackInfo ci) throws InterruptedException {
        if (leakfix$stopped) {
            throw new InterruptedException("The world was closed");
        }
    }

    /**
     * Wakes the calculation up. Thread.interrupt() is not safe here: if the thread is just loading a class, it closes
     * the jar file of that mod for the whole game.
     */
    @Override
    public void leakfix$stop() {
        synchronized (monitor) {
            leakfix$stopped = true;
            running = true;
            monitor.notifyAll();
        }
    }
}
