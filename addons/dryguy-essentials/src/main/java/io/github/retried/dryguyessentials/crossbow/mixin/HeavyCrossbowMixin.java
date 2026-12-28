package io.github.retried.dryguyessentials.crossbow.mixin;

import immersive_aircraft.entity.weapons.HeavyCrossbow;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Arrow;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** One arrow gives two shots, and both shot arrows could be picked up. Newer versions do not let you pick them up. */
@Mixin(value = HeavyCrossbow.class, remap = false)
public class HeavyCrossbowMixin {
    @Redirect(
            method = "getBullet",
            at = @At(
                    value = "FIELD",
                    target = "Lnet/minecraft/world/entity/projectile/Arrow;pickup:Lnet/minecraft/world/entity/projectile/AbstractArrow$Pickup;",
                    remap = true))
    private void dryguy$noPickup(Arrow arrow, AbstractArrow.Pickup pickup) {
        arrow.pickup = AbstractArrow.Pickup.CREATIVE_ONLY;
    }
}
