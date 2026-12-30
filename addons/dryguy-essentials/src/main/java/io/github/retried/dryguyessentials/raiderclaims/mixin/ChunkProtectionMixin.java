package io.github.retried.dryguyessentials.raiderclaims.mixin;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.raid.Raider;
import net.minecraft.world.level.ChunkPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import xaero.pac.common.claims.player.IPlayerChunkClaim;
import xaero.pac.common.claims.player.api.IPlayerChunkClaimAPI;
import xaero.pac.common.server.IServerData;
import xaero.pac.common.server.api.OpenPACServerAPI;
import xaero.pac.common.server.claims.protection.ChunkProtection;
import xaero.pac.common.server.player.config.IPlayerConfig;
import xaero.pac.common.server.player.config.IPlayerConfigManager;

/** Lets witches and illagers from spawners walk between chunks of the claim they are already in. */
@Mixin(value = ChunkProtection.class, remap = false)
public abstract class ChunkProtectionMixin {

    /**
     * The claim option against raids stops every mob that could ever join a raid at the edge of every claimed chunk, even
     * between two chunks of one claim. Mobs of a raid in progress and mobs that come from outside are still stopped.
     */
    @Redirect(
            method = "shouldPreventEntityChunkEntry",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/raid/Raider;canJoinRaid()Z", remap = true))
    private boolean dryguy$stopOnlyAtClaimEdge(Raider raider, IServerData<?, ?> serverData, IPlayerConfigManager playerConfigs,
            IPlayerChunkClaim toClaim, IPlayerChunkClaim fromClaim, IPlayerConfig config, IPlayerConfig fromConfig, Entity entity,
            ChunkPos newChunk, ChunkPos oldChunk) {
        if (!raider.canJoinRaid()) {
            return false;
        }
        if (raider.hasActiveRaid()) {
            return true;
        }
        var claims = OpenPACServerAPI.get(raider.getServer()).getServerClaimsManager();
        var dimension = entity.level.dimension().location();
        IPlayerChunkClaimAPI from = claims.get(dimension, oldChunk);
        IPlayerChunkClaimAPI to = claims.get(dimension, newChunk);
        return from == null || to == null || !from.isSameClaimType(to);
    }
}
