package io.github.retried.dryguyessentials.dreamsdesires.mixin;

import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import uwu.lopyluna.create_dd.content.blocks.kinetics.giant_gear.GiantGearBlock;
import uwu.lopyluna.create_dd.content.blocks.kinetics.giant_gear.GiantGearStructuralBlock;

/** The Giant Gear dropped its item only in creative mode, and in survival it was lost. */
@Mixin({GiantGearBlock.class, GiantGearStructuralBlock.class})
public abstract class GiantGearMixin {
    @Redirect(method = "playerWillDestroy", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/player/Player;isCreative()Z"))
    private boolean dryguy$dropInSurvival(Player player) {
        return !player.isCreative();
    }
}
