package io.github.retried.dryguyessentials.vmodsurvival;

import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.fml.ModList;
import net.spaceeye.vmod.toolgun.ToolgunItem;
import net.spaceeye.vmod.toolgun.modes.BaseMode;
import net.spaceeye.vmod.toolgun.modes.ExtendableToolgunMode;
import net.spaceeye.vmod.toolgun.modes.extensions.SnapModeExtension;
import net.spaceeye.vmod.toolgun.modes.extensions.ThreeClicksActivationSteps;
import net.spaceeye.vmod.toolgun.modes.state.ConnectionMode;
import net.spaceeye.vmod.toolgun.modes.state.HydraulicsMode;
import net.spaceeye.vmod.toolgun.modes.state.PhysRopeMode;
import net.spaceeye.vmod.toolgun.modes.state.RopeMode;
import net.spaceeye.vmod.toolgun.modes.state.SliderMode;
import net.spaceeye.vmod.toolgun.modes.state.SyncRotation;
import net.spaceeye.vmod.utils.EmptyPacket;
import net.spaceeye.vmod.utils.RaycastFunctions.RaycastResult;
import net.spaceeye.vmod.utils.Vector3d;
import org.valkyrienskies.mod.common.VSGameUtilsKt;

/** What the toolgun must not do for creative players who are not operators, on top of the permissions and limits that VMod has. Operators can do everything. */
public final class ToolgunRules {
    /** Without it a player could click a ship, walk away and pull the ship across the whole world. */
    private static final int MAX_LINK_LENGTH = 64;
    /** The snap mode teleports the first ship to the second point. */
    private static final int MAX_SNAP_DISTANCE = 32;

    private ToolgunRules() {
    }

    public static boolean allow(BaseMode mode, ServerLevel level, ServerPlayer player, RaycastResult clicked) {
        if (player.hasPermissions(4)) {
            return true;
        }
        if (!(player.getMainHandItem().getItem() instanceof ToolgunItem)) {
            return refuse(mode, player, "not_held");
        }
        if (clicked.getState().isAir()) {
            return true;
        }
        if (ModList.get().isLoaded("openpartiesandclaims")
                && ClaimedLand.isProtected(level, player, clicked.getBlockPosition())) {
            return refuse(mode, player, "claimed");
        }
        SnapModeExtension snap = snapMode(mode);
        if (snap != null && !isNear(level, snapPoints(snap, clicked), MAX_SNAP_DISTANCE)) {
            return refuse(mode, player, "too_far", MAX_SNAP_DISTANCE);
        }
        if (!isNear(level, linkPoints(mode, snap, clicked), MAX_LINK_LENGTH)) {
            return refuse(mode, player, "too_far", MAX_LINK_LENGTH);
        }
        return true;
    }

    /** Also forgets the points chosen so far, on both sides. */
    private static boolean refuse(BaseMode mode, ServerPlayer player, String reason, Object... arguments) {
        mode.resetState();
        mode.getInstance().getServer().getS2cToolgunWasReset().sendToClient(player, new EmptyPacket());
        player.displayClientMessage(Component.translatable("dryguy_essentials.toolgun." + reason, arguments), true);
        return false;
    }

    @Nullable
    private static SnapModeExtension snapMode(BaseMode mode) {
        return mode instanceof ExtendableToolgunMode extendable
                ? extendable.getExtensions().stream().filter(SnapModeExtension.class::isInstance)
                        .map(SnapModeExtension.class::cast).findFirst().orElse(null)
                : null;
    }

    /** The client sends the step that comes after the click. The ship moves after the third click, to where the second one was. */
    private static Stream<RaycastResult> snapPoints(SnapModeExtension snap, RaycastResult clicked) {
        if (snap.getPaStage() == ThreeClicksActivationSteps.SECOND_RAYCAST) {
            return Stream.empty();
        }
        return Stream.of(snap.getPaFirstResult(),
                snap.getPaStage() == ThreeClicksActivationSteps.FINALIZATION ? clicked : snap.getPaSecondResult());
    }

    /** The points that this click connects. Empty if it only chooses the first one. */
    private static Stream<RaycastResult> linkPoints(BaseMode mode, @Nullable SnapModeExtension snap, RaycastResult clicked) {
        if (mode instanceof SliderMode slider) {
            return Stream.of(slider.getShipRes1(), slider.getShipRes2(), slider.getAxisRes1(), clicked);
        }
        Stream<RaycastResult> previous = Stream.empty();
        if (mode instanceof ConnectionMode connection && !connection.getPrimaryFirstRaycast()) {
            previous = Stream.ofNullable(connection.getPreviousResult());
        } else if (mode instanceof HydraulicsMode hydraulics && !hydraulics.getPrimaryFirstRaycast()) {
            previous = Stream.ofNullable(hydraulics.getPreviousResult());
        } else if (mode instanceof RopeMode rope && !rope.getPrimaryFirstRaycast()) {
            previous = Stream.ofNullable(rope.getPreviousResult());
        } else if (mode instanceof PhysRopeMode rope && !rope.getPrimaryFirstRaycast()) {
            previous = Stream.ofNullable(rope.getPreviousResult());
        } else if (mode instanceof SyncRotation rotation && !rotation.getPrimaryFirstRaycast()) {
            previous = Stream.ofNullable(rotation.getPreviousResult());
        }
        if (snap != null && !snap.getMiddleFirstRaycast()) {
            previous = Stream.concat(previous, Stream.ofNullable(snap.getPreviousResult()));
        }
        return Stream.concat(previous, Stream.of(clicked));
    }

    private static boolean isNear(ServerLevel level, Stream<RaycastResult> points, int distance) {
        List<Vec3> positions = points.filter(Objects::nonNull).map(point -> position(level, point)).toList();
        return positions.stream().allMatch(position ->
                positions.stream().allMatch(other -> position.closerThan(other, distance)));
    }

    /** Where the point is now. Its ship may have moved since the click. */
    private static Vec3 position(ServerLevel level, RaycastResult point) {
        Vector3d hit = point.getGlobalHitPos();
        return VSGameUtilsKt.toWorldCoordinates(level, new Vec3(hit.x, hit.y, hit.z));
    }
}
