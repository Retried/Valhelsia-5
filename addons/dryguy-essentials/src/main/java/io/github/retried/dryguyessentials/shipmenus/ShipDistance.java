package io.github.retried.dryguyessentials.shipmenus;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3d;
import org.valkyrienskies.core.api.ships.Ship;
import org.valkyrienskies.mod.common.VSGameUtilsKt;

/**
 * Valkyrien Skies corrects the distance to a ship only when it is measured from the player. These menus measure it on
 * their own and close at once, because the blocks of a ship are stored far away from the place where the ship is.
 */
public final class ShipDistance {
    private ShipDistance() {
    }

    /** @return the square of the distance between the player and the middle of the block */
    public static double toBlock(Player player, BlockPos pos) {
        Vec3 feet = player.position();
        return VSGameUtilsKt.squaredDistanceBetweenInclShips(player.level, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, feet.x, feet.y, feet.z);
    }

    public static boolean isOnShip(Player player, BlockPos pos) {
        return VSGameUtilsKt.getShipManagingPos(player.level, pos) != null;
    }

    /** @return the bounding box of the player, moved to where the player is among the stored blocks of the ship */
    public static AABB playerBoxAt(Player player, BlockPos pos, AABB playerBox) {
        Ship ship = VSGameUtilsKt.getShipManagingPos(player.level, pos);
        if (ship == null) {
            return playerBox;
        }
        Vec3 middle = playerBox.getCenter();
        Vector3d inShip = ship.getTransform().getWorldToShip().transformPosition(middle.x, middle.y, middle.z, new Vector3d());
        return playerBox.move(inShip.x - middle.x, inShip.y - middle.y, inShip.z - middle.z);
    }
}
