package io.github.retried.dryguyessentials.vmodsurvival;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import xaero.pac.common.server.api.OpenPACServerAPI;

/** Used only when Open Parties and Claims is installed. */
final class ClaimedLand {
    private ClaimedLand() {
    }

    /**
     * Asks if the player may break the block, because using some blocks is allowed to everyone.
     *
     * @param position for a ship, its position in the blocks of the ship. The part SHIP_CLAIMS finds the land under the ship.
     */
    static boolean isProtected(ServerLevel level, ServerPlayer player, BlockPos position) {
        return OpenPACServerAPI.get(level.getServer()).getChunkProtection().onBlockInteraction(
                player, InteractionHand.MAIN_HAND, player.getMainHandItem(), level, position, Direction.UP, true, false);
    }
}
