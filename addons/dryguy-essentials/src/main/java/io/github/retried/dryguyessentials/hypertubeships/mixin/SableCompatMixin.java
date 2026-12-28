package io.github.retried.dryguyessentials.hypertubeships.mixin;

import com.mojang.datafixers.util.Pair;
import com.pedrorok.hypertube.core.compat.sable.SableCompat;
import io.github.retried.dryguyessentials.hypertubeships.ShipTubes;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * On a turned ship, travellers faced the wrong way in a tube and were thrown out of it sideways, because the direction
 * of the tube was not turned with the ship.
 */
@Mixin(value = SableCompat.class, remap = false)
public abstract class SableCompatMixin {
    @Inject(method = "transformToWorld(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Z)Lcom/mojang/datafixers/util/Pair;",
            at = @At("HEAD"), cancellable = true)
    private static void dryguy$toWorld(Level level, Vec3 position, Vec3 direction, boolean lastPose,
                                       CallbackInfoReturnable<Pair<Vec3, Vec3>> cir) {
        cir.setReturnValue(ShipTubes.toWorld(level, position, direction, false));
    }
}
