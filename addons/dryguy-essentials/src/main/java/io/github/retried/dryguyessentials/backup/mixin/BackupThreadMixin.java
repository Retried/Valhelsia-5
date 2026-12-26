package io.github.retried.dryguyessentials.backup.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/**
 * Simple Backups calls saveEverything(suppressLog, flush, forced) with flush off. Smooth Chunk Save cancels chunk
 * saving in that case, so the archive would get chunks up to about five minutes old next to current player data.
 */
@Mixin(targets = "de.melanx.simplebackups.BackupThread", remap = false)
public class BackupThreadMixin {
    @ModifyArg(
            method = "lambda$makeWorldBackup$2",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/server/MinecraftServer;saveEverything(ZZZ)Z", remap = true),
            index = 1)
    private boolean backupfix$flushChunks(boolean flush) {
        return true;
    }
}
