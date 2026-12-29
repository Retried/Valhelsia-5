package io.github.retried.dryguyessentials.pistons.mixin;

import io.github.retried.dryguyessentials.pistons.PistonLimits;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Quark knows only the list from its config. This adds a tag, which includes the common "do not relocate" tag of Forge. */
@Pseudo
@Mixin(targets = "vazkii.quark.content.automation.module.PistonsMoveTileEntitiesModule", remap = false)
public abstract class PistonsMoveTileEntitiesModuleMixin {

    /** The method answers whether the block has to stay, despite its name. */
    @Inject(method = "shouldMoveTE(Lnet/minecraft/world/level/block/state/BlockState;)Z", at = @At("HEAD"), cancellable = true)
    private static void dryguy$keepInPlace(BlockState state, CallbackInfoReturnable<Boolean> cir) {
        if (state.is(PistonLimits.NOT_PUSHED)) {
            cir.setReturnValue(true);
        }
    }
}
