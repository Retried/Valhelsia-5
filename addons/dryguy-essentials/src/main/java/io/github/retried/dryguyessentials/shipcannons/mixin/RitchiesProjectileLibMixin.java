package io.github.retried.dryguyessentials.shipcannons.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import org.joml.Vector3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.valkyrienskies.core.api.ships.ServerShip;
import org.valkyrienskies.mod.common.VSGameUtilsKt;
import rbasamoyai.ritchiesprojectilelib.RitchiesProjectileLib;

/**
 * Create Big Cannons keeps chunks around a shell loaded. For a cannon on a ship it asked for the chunk where the blocks of
 * the ship are stored, and letting go of that chunk again stopped the ship. Create Big Cannons 5.10.2 fixed the same bug.
 */
@Mixin(value = RitchiesProjectileLib.class, remap = false)
public abstract class RitchiesProjectileLibMixin {

    @Inject(method = "queueForceLoad", at = @At("HEAD"), cancellable = true)
    private static void dryguy$loadChunkUnderShip(ServerLevel level, int chunkX, int chunkZ, CallbackInfo ci) {
        if (!VSGameUtilsKt.isChunkInShipyard(level, chunkX, chunkZ)) {
            return;
        }
        ci.cancel();
        ServerShip ship = VSGameUtilsKt.getShipManagingPos(level, chunkX, chunkZ);
        if (ship == null) {
            return;
        }
        ChunkPos chunk = new ChunkPos(chunkX, chunkZ);
        double y = ship.getTransform().getPositionInShip().y();
        Vector3d inWorld = ship.getTransform().getShipToWorld().transformPosition(chunk.getMinBlockX() + 8.0, y, chunk.getMinBlockZ() + 8.0, new Vector3d());
        RitchiesProjectileLib.queueForceLoad(level, (int) Math.floor(inWorld.x) >> 4, (int) Math.floor(inWorld.z) >> 4);
    }
}
