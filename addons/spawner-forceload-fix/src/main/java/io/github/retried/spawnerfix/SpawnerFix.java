package io.github.retried.spawnerfix;

import java.util.List;
import java.util.UUID;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ChunkPos;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.living.LivingSpawnEvent;
import net.minecraftforge.event.server.ServerStartedEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import xaero.pac.common.claims.player.api.IPlayerChunkClaimAPI;
import xaero.pac.common.server.ServerData;
import xaero.pac.common.server.api.OpenPACServerAPI;
import xaero.pac.common.server.claims.player.api.IServerPlayerClaimInfoAPI;

@Mod("spawnerfix")
public class SpawnerFix {
    private static final Logger LOGGER = LoggerFactory.getLogger("spawnerfix");

    /** How long a mob may outlive the distance rule, in ticks. Keeps mobs that no farm collects from piling up. */
    private static final int PROTECTED_TICKS = 2400;

    public SpawnerFix() {
        MinecraftForge.EVENT_BUS.addListener(this::onServerStarted);
        MinecraftForge.EVENT_BUS.addListener(this::onAllowDespawn);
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
        if (mob.getSpawnType() != MobSpawnType.SPAWNER || mob.f_19797_ >= PROTECTED_TICKS
                || !(mob.f_19853_ instanceof ServerLevel level)) {
            return;
        }
        Player player = level.m_45930_(mob, -1.0);
        int despawnDistance = mob.m_6095_().m_20674_().m_21611_();
        if (player != null && player.m_20280_(mob) > (double) despawnDistance * despawnDistance
                && isForceloaded(level, mob.m_146902_())) {
            event.setResult(Event.Result.DENY);
        }
    }

    private static boolean isForceloaded(ServerLevel level, ChunkPos chunk) {
        if (level.m_8902_().contains(chunk.m_45588_())) {
            return true;
        }
        IPlayerChunkClaimAPI claim = OpenPACServerAPI.get(level.m_7654_()).getServerClaimsManager()
                .get(level.m_46472_().m_135782_(), chunk);
        return claim != null && claim.isForceloadable();
    }
}
