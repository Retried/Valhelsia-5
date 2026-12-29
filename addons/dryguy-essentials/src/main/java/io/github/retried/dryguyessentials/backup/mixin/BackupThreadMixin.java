package io.github.retried.dryguyessentials.backup.mixin;

import io.github.retried.dryguyessentials.backup.RunningBackups;
import net.minecraft.network.chat.Style;
import net.minecraft.server.MinecraftServer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "de.melanx.simplebackups.BackupThread", remap = false)
public class BackupThreadMixin implements RunningBackups.Backup {
    @Shadow
    @Final
    @Mutable
    private MinecraftServer server;

    /**
     * Simple Backups calls saveEverything(suppressLog, flush, forced) with flush off. Smooth Chunk Save cancels chunk
     * saving in that case, so the archive would get chunks up to about five minutes old next to current player data.
     */
    @ModifyArg(
            method = "lambda$makeWorldBackup$2",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/server/MinecraftServer;saveEverything(ZZZ)Z", remap = true),
            index = 1)
    private boolean backupfix$flushChunks(boolean flush) {
        return true;
    }

    @Inject(method = "run", at = @At("HEAD"))
    private void backupfix$started(CallbackInfo ci) {
        RunningBackups.started(this);
    }

    @Inject(method = "run", at = @At("RETURN"))
    private void backupfix$ended(CallbackInfo ci) {
        RunningBackups.ended(this);
    }

    /** The world is closed, so nobody is left to get the message about the end of the backup. It is still logged. */
    @Inject(
            method = "broadcast",
            at = @At(value = "INVOKE", target = "Lde/melanx/simplebackups/config/CommonConfig;sendMessages()Z"),
            cancellable = true)
    private void backupfix$skipClosedWorld(String message, Style style, Object[] parameters, CallbackInfo ci) {
        if (server == null) {
            ci.cancel();
        }
    }

    /** After the first step, which saves the world, the thread only reads files and needs the server just for messages. */
    @Override
    public void dryguy$releaseServer() {
        server = null;
    }
}
