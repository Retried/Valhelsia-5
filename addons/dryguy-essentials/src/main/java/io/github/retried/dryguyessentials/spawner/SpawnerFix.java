package io.github.retried.dryguyessentials.spawner;

import java.lang.ref.WeakReference;
import java.util.List;
import java.util.UUID;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.living.LivingSpawnEvent;
import net.minecraftforge.event.server.ServerStartedEvent;
import net.minecraftforge.eventbus.api.Event;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import xaero.pac.common.claims.player.api.IPlayerChunkClaimAPI;
import xaero.pac.common.server.ServerData;
import xaero.pac.common.server.api.OpenPACServerAPI;
import xaero.pac.common.server.claims.player.api.IServerPlayerClaimInfoAPI;

public final class SpawnerFix {
    private static final Logger LOGGER = LoggerFactory.getLogger("Dryguy Essentials/spawner");

    /** How long a mob may outlive the distance rule, in ticks. Keeps mobs that no farm collects from piling up. */
    private static final int PROTECTED_TICKS = 2400;

    /** No spawner adds a mob when this many mobs from spawners are already in any 3x3 chunk square around it. */
    private static final int MAX_SPAWNER_MOBS = 100;

    /**
     * Marks mobs already let into the world, so a portal or a released mob jar never deletes them.
     * Saved in worlds, so it keeps the name from when this was a separate mod.
     */
    private static final String ADMITTED_TAG = "spawnerfix:admitted";

    private WeakReference<Entity> lastRejected = new WeakReference<>(null);

    public SpawnerFix() {
        MinecraftForge.EVENT_BUS.addListener(this::onServerStarted);
        MinecraftForge.EVENT_BUS.addListener(this::onAllowDespawn);
        MinecraftForge.EVENT_BUS.addListener(this::onEntityJoin);
    }

    /**
     * Open Parties and Claims 0.34.1 reads the claims before the dimensions exist, so it cannot add their chunk tickets.
     * It only tries again when the owner logs in, which leaves offline and server forceloads off after a restart.
     */
    private void onServerStarted(ServerStartedEvent event) {
        MinecraftServer server = event.getServer();
        List<UUID> owners = OpenPACServerAPI.get(server).getServerClaimsManager().getPlayerInfoStream()
                .filter(info -> info.getForceloadCount() > 0)
                .map(IServerPlayerClaimInfoAPI::getPlayerId)
                .toList();
        for (UUID owner : owners) {
            ServerData.from(server).getForceLoadManager().updateTicketsFor(owner, false);
        }
        LOGGER.info("Refreshed forceloaded chunks of {} claim owners", owners.size());
    }

    /**
     * Vanilla removes a mob on its first tick when the nearest player is beyond the despawn distance (128 blocks for
     * monsters). Closer than that, and once the time is up, the normal rules apply.
     */
    private void onAllowDespawn(LivingSpawnEvent.AllowDespawn event) {
        Mob mob = event.getEntity();
        if (mob.getSpawnType() != MobSpawnType.SPAWNER || mob.tickCount >= PROTECTED_TICKS
                || !(mob.level instanceof ServerLevel level)) {
            return;
        }
        Player player = level.getNearestPlayer(mob, -1.0);
        int despawnDistance = mob.getType().getCategory().getDespawnDistance();
        if (player != null && player.distanceToSqr(mob) > (double) despawnDistance * despawnDistance
                && isForceloaded(level, mob.chunkPosition())) {
            event.setResult(Event.Result.DENY);
        }
    }

    /** Spawners only count mobs right next to them, so a farm that moves mobs away could fill up without end. */
    private void onEntityJoin(EntityJoinLevelEvent event) {
        if (!(event.getLevel() instanceof ServerLevel level) || !(event.getEntity() instanceof Mob mob)) {
            return;
        }
        Entity vehicle = mob.getRootVehicle();
        if (vehicle != mob && vehicle == lastRejected.get()) {
            event.setCanceled(true); // The rider of a rejected mob would stay in the world without ever ticking.
            return;
        }
        if (mob.getSpawnType() != MobSpawnType.SPAWNER || mob.getPersistentData().getBoolean(ADMITTED_TAG)) {
            return;
        }
        if (!event.loadedFromDisk() && isFull(level, mob.chunkPosition())) {
            lastRejected = new WeakReference<>(mob);
            mob.stopRiding();
            event.setCanceled(true);
            return;
        }
        mob.getPersistentData().putBoolean(ADMITTED_TAG, true);
    }

    /** Checks every 3x3 chunk square that contains the given chunk, so none of them can end up over the limit. */
    private static boolean isFull(ServerLevel level, ChunkPos chunk) {
        int minX = chunk.getMinBlockX() - 32;
        int minZ = chunk.getMinBlockZ() - 32;
        AABB area = new AABB(minX, level.getMinBuildHeight(), minZ, minX + 80, level.getMaxBuildHeight(), minZ + 80);
        int[][] squares = new int[3][3];
        for (Mob mob : level.getEntitiesOfClass(Mob.class, area, mob -> mob.getSpawnType() == MobSpawnType.SPAWNER)) {
            int column = (mob.chunkPosition().getMinBlockX() - minX) / 16;
            int row = (mob.chunkPosition().getMinBlockZ() - minZ) / 16;
            for (int x = Math.max(0, column - 2); x <= Math.min(2, column); x++) {
                for (int z = Math.max(0, row - 2); z <= Math.min(2, row); z++) {
                    if (++squares[x][z] >= MAX_SPAWNER_MOBS) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private static boolean isForceloaded(ServerLevel level, ChunkPos chunk) {
        if (level.getForcedChunks().contains(chunk.toLong())) {
            return true;
        }
        IPlayerChunkClaimAPI claim = OpenPACServerAPI.get(level.getServer()).getServerClaimsManager()
                .get(level.dimension().location(), chunk);
        return claim != null && claim.isForceloadable();
    }
}
