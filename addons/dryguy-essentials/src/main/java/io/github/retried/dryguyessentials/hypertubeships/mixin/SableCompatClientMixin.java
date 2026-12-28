package io.github.retried.dryguyessentials.hypertubeships.mixin;

import com.mojang.datafixers.util.Pair;
import com.pedrorok.hypertube.core.compat.sable.SableCompat;
import io.github.retried.dryguyessentials.hypertubeships.ShipTubes;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** The client side of {@link SableCompatMixin}. */
@Mixin(value = SableCompat.Client.class, remap = false)
public abstract class SableCompatClientMixin {
    /** @param drawing true when the place is needed to draw a frame */
    @Inject(method = "transformToWorld(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Z)Lcom/mojang/datafixers/util/Pair;",
            at = @At("HEAD"), cancellable = true)
    private static void dryguy$toWorld(Vec3 position, Vec3 direction, boolean drawing, CallbackInfoReturnable<Pair<Vec3, Vec3>> cir) {
        cir.setReturnValue(ShipTubes.toWorld(Minecraft.getInstance().level, position, direction, drawing));
    }

    @Inject(method = "transformToSubLevel(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Z)Lcom/mojang/datafixers/util/Pair;",
            at = @At("HEAD"), cancellable = true)
    private static void dryguy$toShip(Vec3 shipPosition, Vec3 position, Vec3 direction, boolean drawing,
                                      CallbackInfoReturnable<Pair<Vec3, Vec3>> cir) {
        cir.setReturnValue(ShipTubes.toShip(Minecraft.getInstance().level, shipPosition, position, direction, drawing));
    }
}
