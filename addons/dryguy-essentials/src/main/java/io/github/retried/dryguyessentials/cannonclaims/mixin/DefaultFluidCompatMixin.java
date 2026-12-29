package io.github.retried.dryguyessentials.cannonclaims.mixin;

import io.github.retried.dryguyessentials.cannonclaims.CannonClaims;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import rbasamoyai.createbigcannons.munitions.big_cannon.fluid_shell.DefaultFluidCompat;

/** Fluid shells start or put out fires. In a protected claim they see only bedrock, which neither can change. */
@Mixin(value = DefaultFluidCompat.class, remap = false)
public abstract class DefaultFluidCompatMixin {

    @Redirect(
            method = {"douseFire", "spawnFire"},
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;getBlockState(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;", remap = true))
    private static BlockState dryguy$checkClaim(Level level, BlockPos pos) {
        return CannonClaims.isProtected(level, pos) ? Blocks.BEDROCK.defaultBlockState() : level.getBlockState(pos);
    }

    @Redirect(
            method = "spawnFire",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;isEmptyBlock(Lnet/minecraft/core/BlockPos;)Z", remap = true))
    private static boolean dryguy$checkClaimForFire(Level level, BlockPos pos) {
        return level.isEmptyBlock(pos) && !CannonClaims.isProtected(level, pos);
    }
}
