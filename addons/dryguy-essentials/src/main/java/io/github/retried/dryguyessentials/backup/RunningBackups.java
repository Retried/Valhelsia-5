package io.github.retried.dryguyessentials.backup;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.server.ServerStoppedEvent;

/**
 * A backup of a big world takes minutes and goes on after the player leaves the world. Its thread keeps the whole
 * server until it ends, so opening a world again in the meantime needs memory for two worlds.
 */
public final class RunningBackups {
    private static final Set<Backup> RUNNING = ConcurrentHashMap.newKeySet();

    private RunningBackups() {
    }

    /** Implemented by the backup thread of Simple Backups. */
    public interface Backup {
        void dryguy$releaseServer();
    }

    public static void register() {
        MinecraftForge.EVENT_BUS.addListener((ServerStoppedEvent event) -> RUNNING.forEach(Backup::dryguy$releaseServer));
    }

    public static void started(Backup backup) {
        RUNNING.add(backup);
    }

    public static void ended(Backup backup) {
        RUNNING.remove(backup);
    }
}
