package io.github.retried.dryguyessentials.jaraccess.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import xaero.map.MapProcessor;
import xaero.map.WorldMapSession;

/**
 * When the player leaves a world, Xaero's World Map interrupts its map thread to end sooner. Java closes a file that an
 * interrupted thread is reading. The map thread reads block models from the jars of mods and of the game, so the whole
 * jar became unreadable until the game was restarted: the next resource reload crashed, and so did the next use of a
 * class or a texture that was not loaded yet.
 */
@Mixin(value = WorldMapSession.class, remap = false)
public abstract class WorldMapSessionMixin {

    @Shadow
    private MapProcessor mapProcessor;

    /**
     * The map thread checks by itself whether it should end, at least every 100 ms and after every map region. Only a
     * thread that is stuck is interrupted, as before.
     */
    @Redirect(method = "cleanup", at = @At(value = "INVOKE", target = "Ljava/lang/Thread;interrupt()V"))
    private void dryguy$waitInstead(Thread mapThread) {
        long end = System.nanoTime() + 15_000_000_000L;
        while (!mapProcessor.isFinished()) {
            if (System.nanoTime() - end > 0) {
                mapThread.interrupt();
                return;
            }
            // Runs the tasks that the map thread waits for. The original loop after this call does the same.
            mapProcessor.waitForLoadingToFinish(() -> {
            });
            try {
                Thread.sleep(5L);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
