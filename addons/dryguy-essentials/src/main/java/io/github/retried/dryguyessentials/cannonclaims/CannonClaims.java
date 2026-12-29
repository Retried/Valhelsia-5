package io.github.retried.dryguyessentials.cannonclaims;

import io.github.retried.dryguyessentials.Fix;
import io.github.retried.dryguyessentials.shipclaims.ShipClaims;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import xaero.pac.common.server.api.OpenPACServerAPI;
import xaero.pac.common.server.claims.protection.api.IChunkProtectionAPI;
import xaero.pac.common.server.player.config.api.v2.IPlayerConfigAPI;
import xaero.pac.common.server.player.config.api.v2.PlayerConfigOptions;

/** Asks Open Parties and Claims about blocks that a shell changes. A shell may do as much as an explosion may. */
public final class CannonClaims {
    private CannonClaims() {
    }

    public static boolean isProtected(Level level, BlockPos pos) {
        if (!(level instanceof ServerLevel serverLevel)) {
            return false;
        }
        OpenPACServerAPI api = OpenPACServerAPI.get(serverLevel.getServer());
        IChunkProtectionAPI protection = api.getChunkProtection();
        ResourceLocation dimension = level.dimension().location();
        ChunkPos chunk = new ChunkPos(pos);
        if (Fix.SHIP_CLAIMS.isActive()) {
            chunk = ShipClaims.claimedChunk(dimension, chunk);
        }
        IPlayerConfigAPI config = protection.getConfig(api.getServerClaimsManager().get(dimension, chunk), dimension);
        return config.getEffective(PlayerConfigOptions.PROTECT_CLAIMED_CHUNKS)
                && !config.getEffective(PlayerConfigOptions.CLAIM_EXCEPTION_BLOCKS_BY_EXPLOSIONS);
    }
}
