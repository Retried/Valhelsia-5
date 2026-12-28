package io.github.retried.dryguyessentials.dragonfruit.mixin;

import com.teamabnormals.atmospheric.common.entity.projectile.DragonFruit;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Atmospheric swapped the bodies of the two save methods, so saving the world reset a rolling fruit to direction
 * "down". A flowering fruit then crashed the game while placing its roots, which only have horizontal directions.
 */
@Mixin(DragonFruit.class)
public class DragonFruitMixin {
    @Shadow(remap = false)
    public int rollingTicks;

    @Shadow(remap = false)
    private Direction rollingDirection;

    @Inject(method = "addAdditionalSaveData", at = @At("HEAD"), cancellable = true)
    private void dryguy$save(CompoundTag tag, CallbackInfo ci) {
        tag.putInt("RollingTicks", rollingTicks);
        if (rollingDirection != null) {
            tag.putInt("RollingDirection", rollingDirection.get3DDataValue());
        }
        ci.cancel();
    }

    @Inject(method = "readAdditionalSaveData", at = @At("HEAD"), cancellable = true)
    private void dryguy$load(CompoundTag tag, CallbackInfo ci) {
        if (tag.contains("RollingTicks")) {
            rollingTicks = tag.getInt("RollingTicks");
        }
        if (tag.contains("RollingDirection")) {
            rollingDirection = Direction.from3DDataValue(tag.getInt("RollingDirection"));
        }
        ci.cancel();
    }

    /** Covers fruits without a direction, for example made with /summon. */
    @Inject(method = "getRollingDirection", at = @At("HEAD"), cancellable = true, remap = false)
    private void dryguy$horizontalDirection(CallbackInfoReturnable<Direction> cir) {
        if (rollingDirection == null || rollingDirection.getAxis().isVertical()) {
            cir.setReturnValue(Direction.NORTH);
        }
    }
}
