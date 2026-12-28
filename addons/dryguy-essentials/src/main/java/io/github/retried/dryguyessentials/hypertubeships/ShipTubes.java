package io.github.retried.dryguyessentials.hypertubeships;

import com.mojang.datafixers.util.Pair;
import javax.annotation.Nullable;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3d;
import org.valkyrienskies.core.api.ships.ClientShip;
import org.valkyrienskies.core.api.ships.Ship;
import org.valkyrienskies.core.api.ships.properties.ShipTransform;
import org.valkyrienskies.mod.common.VSGameUtilsKt;

/** Moves positions and directions between a Valkyrien Skies ship and the world. */
public final class ShipTubes {
    private ShipTubes() {
    }

    /**
     * @param position a position in the blocks of a ship. Anywhere else, both values come back unchanged.
     * @param drawn    use the place where the ship is drawn in this frame, not where it is in this tick
     */
    public static Pair<Vec3, Vec3> toWorld(@Nullable Level level, Vec3 position, Vec3 direction, boolean drawn) {
        ShipTransform transform = transform(level, position, drawn);
        if (transform == null) {
            return Pair.of(position, direction);
        }
        Vector3d worldPosition = transform.getShipToWorld().transformPosition(position.x, position.y, position.z, new Vector3d());
        Vector3d worldDirection = transform.getShipToWorldRotation().transform(direction.x, direction.y, direction.z, new Vector3d());
        return Pair.of(toMinecraft(worldPosition), toMinecraft(worldDirection));
    }

    /** @param shipPosition any position in the blocks of the ship, which tells which ship it is */
    public static Pair<Vec3, Vec3> toShip(@Nullable Level level, Vec3 shipPosition, Vec3 position, Vec3 direction, boolean drawn) {
        ShipTransform transform = transform(level, shipPosition, drawn);
        if (transform == null) {
            return Pair.of(position, direction);
        }
        Vector3d inShip = transform.getWorldToShip().transformPosition(position.x, position.y, position.z, new Vector3d());
        Vector3d directionInShip = transform.getShipToWorldRotation()
                .transformInverse(direction.x, direction.y, direction.z, new Vector3d());
        return Pair.of(toMinecraft(inShip), toMinecraft(directionInShip));
    }

    @Nullable
    private static ShipTransform transform(@Nullable Level level, Vec3 position, boolean drawn) {
        Ship ship = level == null ? null : VSGameUtilsKt.getShipManagingPos(level, position.x, position.y, position.z);
        if (ship == null) {
            return null;
        }
        return drawn && ship instanceof ClientShip clientShip ? clientShip.getRenderTransform() : ship.getTransform();
    }

    private static Vec3 toMinecraft(Vector3d vector) {
        return new Vec3(vector.x, vector.y, vector.z);
    }
}
