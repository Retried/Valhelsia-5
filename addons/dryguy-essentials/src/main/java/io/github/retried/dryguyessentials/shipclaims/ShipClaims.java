package io.github.retried.dryguyessentials.shipclaims;

import io.github.retried.dryguyessentials.DryguyEssentials;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.server.ServerLifecycleHooks;
import org.joml.Vector3dc;
import org.valkyrienskies.core.api.ships.Ship;
import org.valkyrienskies.mod.common.VSGameUtilsKt;

/**
 * The blocks of a Valkyrien Skies ship are stored in chunks far away from the place where the ship is. For claims, all
 * blocks of a ship count as the chunk that the middle of the ship is over.
 */
public final class ShipClaims {
    /** What a pilot needs. These work with an empty hand in any claim, or flying over one would trap the pilot. */
    public static final TagKey<Block> CONTROLS =
            TagKey.create(Registry.BLOCK_REGISTRY, new ResourceLocation(DryguyEssentials.ID, "ship_controls"));

    private ShipClaims() {
    }

    public static ChunkPos claimedChunk(ResourceLocation dimension, ChunkPos chunk) {
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        ServerLevel level = server == null ? null : server.getLevel(ResourceKey.create(Registry.DIMENSION_REGISTRY, dimension));
        if (level == null || !VSGameUtilsKt.isChunkInShipyard(level, chunk.x, chunk.z)) {
            return chunk;
        }
        Ship ship = VSGameUtilsKt.getShipManagingPos(level, chunk);
        if (ship == null) {
            return chunk;
        }
        Vector3dc middle = ship.getTransform().getPositionInWorld();
        return new ChunkPos(new BlockPos(middle.x(), middle.y(), middle.z()));
    }

    public static boolean isOnShip(ServerLevel level, BlockPos pos) {
        return VSGameUtilsKt.getShipManagingPos(level, pos) != null;
    }
}
