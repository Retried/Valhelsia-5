package io.github.retried.dryguyessentials.trackwork.mixin;

import edn.stratodonut.trackwork.tracks.blocks.PhysEntityTrackBlockEntity;
import java.util.function.Supplier;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.valkyrienskies.core.api.ships.Ship;

/**
 * The server tells the client only once that a track now belongs to a vehicle. Right after the vehicle is assembled the
 * client may not have its blocks yet, so it missed that and drew the wheels without the belt. The client can see it itself.
 */
@Mixin(value = PhysEntityTrackBlockEntity.class, remap = false)
public abstract class PhysEntityTrackBlockEntityMixin {
    @Shadow
    private volatile boolean assembled;

    @Shadow
    @Final
    protected Supplier<Ship> ship;

    @Inject(method = "tick", at = @At("HEAD"))
    private void dryguy$seeVehicle(CallbackInfo callback) {
        BlockEntity track = (BlockEntity) (Object) this;
        if (!assembled && track.getLevel() != null && track.getLevel().isClientSide && ship.get() != null) {
            assembled = true;
        }
    }
}
