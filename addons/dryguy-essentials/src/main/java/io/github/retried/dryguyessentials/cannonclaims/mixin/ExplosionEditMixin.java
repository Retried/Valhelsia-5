package io.github.retried.dryguyessentials.cannonclaims.mixin;

import io.github.retried.dryguyessentials.cannonclaims.CannonClaims;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import rbasamoyai.createbigcannons.munitions.ImpactExplosion;
import rbasamoyai.createbigcannons.munitions.ShellExplosion;
import rbasamoyai.createbigcannons.munitions.big_cannon.mortar_stone.MortarStoneExplosion;

/** Explosions of shells crack the blocks around them before Open Parties and Claims is asked which blocks to spare. */
@Mixin(value = {ImpactExplosion.class, ShellExplosion.class, MortarStoneExplosion.class}, remap = false)
public abstract class ExplosionEditMixin {

    @Inject(method = "editBlock", at = @At("HEAD"), cancellable = true)
    private void dryguy$checkClaim(Level level, BlockPos pos, BlockState state, FluidState fluid, float power, CallbackInfo ci) {
        if (CannonClaims.isProtected(level, pos)) {
            ci.cancel();
        }
    }
}
