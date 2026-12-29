package io.github.retried.dryguyessentials.shipmenus.mixin;

import io.github.retried.dryguyessentials.shipmenus.ShipDistance;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.entity.player.Player;
import rbasamoyai.createbigcannons.munitions.autocannon.ammo_container.AutocannonAmmoContainerBlockEntityContainerWrapper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** The name of stillValid is written as it is in the game, because Mixin does not find it through the interface. */
@Mixin(AutocannonAmmoContainerBlockEntityContainerWrapper.class)
public abstract class AmmoContainerWrapperMixin {

    @Redirect(method = "m_6542_", at = @At(value = "INVOKE", target = "Lnet/minecraft/core/BlockPos;closerThan(Lnet/minecraft/core/Vec3i;D)Z"))
    private boolean dryguy$isCloseToShip(BlockPos pos, Vec3i feet, double distance, Player player) {
        return ShipDistance.isOnShip(player, pos) ? ShipDistance.toBlock(player, pos) < distance * distance : pos.closerThan(feet, distance);
    }
}
