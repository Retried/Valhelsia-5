package io.github.retried.dryguyessentials.shipmenus.mixin;

import io.github.retried.dryguyessentials.shipmenus.ShipDistance;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(targets = "wile.engineersdecor.libmc.Inventories$StorageInventory")
public abstract class StorageInventoryMixin {

    @Redirect(method = "stillValid", at = @At(value = "INVOKE", target = "Lnet/minecraft/core/BlockPos;distSqr(Lnet/minecraft/core/Vec3i;)D"))
    private double dryguy$distanceToShip(BlockPos pos, Vec3i feet, Player player) {
        return ShipDistance.isOnShip(player, pos) ? ShipDistance.toBlock(player, pos) : pos.distSqr(feet);
    }
}
