package io.github.retried.dryguyessentials.cannonclaims.mixin;

import io.github.retried.dryguyessentials.cannonclaims.CannonClaims;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import rbasamoyai.createbigcannons.munitions.big_cannon.shrapnel.ShrapnelBurst;
import rbasamoyai.ritchiesprojectilelib.projectile_burst.ProjectileBurst;

@Mixin(value = ShrapnelBurst.class, remap = false)
public abstract class ShrapnelBurstMixin {

    @Redirect(
            method = "onSubProjectileHitBlock",
            at = @At(value = "INVOKE", target = "Lrbasamoyai/createbigcannons/munitions/big_cannon/shrapnel/ShrapnelBurst;canDestroyBlock(Lnet/minecraft/world/level/block/state/BlockState;)Z"))
    private boolean dryguy$checkClaim(ShrapnelBurst burst, BlockState state, BlockHitResult hit, ProjectileBurst.SubProjectile part) {
        return canDestroyBlock(state) && !CannonClaims.isProtected(burst.level, hit.getBlockPos());
    }

    @Shadow
    protected abstract boolean canDestroyBlock(BlockState state);
}
