package io.github.retried.dryguyessentials.hypertubeships.mixin;

import com.pedrorok.hypertube.core.travel.client.ClientTravelPathMover;
import io.github.retried.dryguyessentials.hypertubeships.ShipTubes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * Accelerators and detectors work when the traveller reaches their block. The blocks of a ship are far away from the place
 * where players see them, so on a ship they were never reached.
 */
@Mixin(value = ClientTravelPathMover.PathData.class, remap = false)
public abstract class PathDataMixin {
    @Shadow
    private Vec3 currentLogicalPos;

    @Redirect(method = "handleActionPoint", at = @At(value = "INVOKE", remap = true,
            target = "Lnet/minecraft/world/entity/LivingEntity;getOnPos()Lnet/minecraft/core/BlockPos;"))
    private BlockPos dryguy$blockInShip(LivingEntity entity) {
        Vec3 position = entity.position();
        Vec3 inShip = ShipTubes.toShip(entity.level, currentLogicalPos, position, Vec3.ZERO, true).getFirst();
        return inShip == position ? entity.getOnPos() : new BlockPos(inShip.x, inShip.y - 0.2, inShip.z);
    }
}
