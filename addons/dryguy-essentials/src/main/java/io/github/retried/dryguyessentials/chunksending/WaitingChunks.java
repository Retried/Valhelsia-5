package io.github.retried.dryguyessentials.chunksending;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.ChunkPos;

/** Access to the queue that the mixin of Chunk Sending adds to players. A mixin can't shadow a field of another mixin. */
public final class WaitingChunks {
    private static final Field QUEUE;

    static {
        try {
            QUEUE = ServerPlayer.class.getDeclaredField("chunksToSend");
            QUEUE.setAccessible(true);
        } catch (NoSuchFieldException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private WaitingChunks() {
    }

    /** Empty while the player is being constructed. */
    @SuppressWarnings("unchecked")
    public static Map<ChunkPos, ?> of(ServerPlayer player) {
        try {
            Map<ChunkPos, ?> queue = (Map<ChunkPos, ?>) QUEUE.get(player);
            return queue == null ? new HashMap<>() : queue;
        } catch (IllegalAccessException e) {
            throw new IllegalStateException(e);
        }
    }
}
