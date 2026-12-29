package io.github.retried.dryguyessentials.chunksending.mixin;

import io.github.retried.dryguyessentials.chunksending.WaitingChunks;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.ChunkPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Chunk Sending keeps chunks in a queue and sends a few per tick, but never takes them back. A chunk that left the
 * view, or a chunk of the dimension that the player has just left, still reached the client.
 */
@Mixin(ServerPlayer.class)
public class ServerPlayerMixin {
    @Inject(method = "untrackChunk", at = @At("HEAD"))
    private void chunksending$forgetChunk(ChunkPos pos, CallbackInfo ci) {
        WaitingChunks.of((ServerPlayer) (Object) this).remove(pos);
    }

    @Inject(method = "setLevel", at = @At("HEAD"))
    private void chunksending$forgetDimension(ServerLevel level, CallbackInfo ci) {
        WaitingChunks.of((ServerPlayer) (Object) this).clear();
    }
}
