package io.github.retried.dryguyessentials.shipmenus.mixin;

import io.github.retried.dryguyessentials.shipmenus.ShipDistance;
import flaxbeard.immersivepetroleum.common.gui.MultiblockAwareGuiContainer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(MultiblockAwareGuiContainer.class)
public abstract class MultiblockAwareGuiContainerMixin {

    @Redirect(method = "stillValid", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/phys/AABB;intersects(Lnet/minecraft/world/phys/AABB;)Z"))
    private boolean dryguy$isCloseToShip(AABB machine, AABB playerBox, Player player) {
        return machine.intersects(ShipDistance.playerBoxAt(player, new BlockPos(machine.getCenter()), playerBox));
    }
}
