package io.github.retried.dryguyessentials.cannonclaims.mixin;

import io.github.retried.dryguyessentials.cannonclaims.CannonClaims;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import rbasamoyai.createbigcannons.config.CBCCfgMunitions.GriefState;
import rbasamoyai.createbigcannons.munitions.ProjectileContext;
import rbasamoyai.createbigcannons.munitions.autocannon.AbstractAutocannonProjectile;

/** In a protected claim, a block that is hit cannot be broken, as if the damage of shells was turned off in the config. */
@Mixin(value = AbstractAutocannonProjectile.class, remap = false)
public abstract class AbstractAutocannonProjectileMixin {

    @Redirect(
            method = "calculateBlockPenetration",
            at = @At(value = "INVOKE", target = "Lrbasamoyai/createbigcannons/munitions/ProjectileContext;griefState()Lrbasamoyai/createbigcannons/config/CBCCfgMunitions$GriefState;"))
    private GriefState dryguy$checkClaim(ProjectileContext context, ProjectileContext sameContext, BlockState state, BlockHitResult hit) {
        return CannonClaims.isProtected(((Projectile) (Object) this).level, hit.getBlockPos()) ? GriefState.NO_DAMAGE : context.griefState();
    }
}
