package io.github.retried.dryguyessentials.orbitair.mixin;

import earth.terrarium.ad_astra.common.block.machine.entity.OxygenDistributorBlockEntity;
import earth.terrarium.ad_astra.common.util.ModUtils;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Distributors left in orbit no longer search the room for air to fill, which is their slow part. */
@Mixin(value = OxygenDistributorBlockEntity.class, remap = false)
public abstract class OxygenDistributorBlockEntityMixin {
    @Inject(method = "runAlgorithm", at = @At("HEAD"), cancellable = true)
    private void orbitair$idleInOrbit(CallbackInfo ci) {
        if (ModUtils.isOrbitlevel(((BlockEntity) (Object) this).getLevel())) {
            ci.cancel();
        }
    }
}
