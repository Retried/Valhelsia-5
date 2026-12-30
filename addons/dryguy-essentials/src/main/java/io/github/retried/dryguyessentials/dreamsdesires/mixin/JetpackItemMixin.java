package io.github.retried.dryguyessentials.dreamsdesires.mixin;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import uwu.lopyluna.create_dd.content.items.equipment.jetpack.JetpackItem;

/**
 * The jetpack leaves players alone who may fly thanks to something else, and tells the client only about real changes.
 * Its tooltip also works without a world. The search in the creative inventory asks for it that way, which closed the game.
 */
@Mixin(value = JetpackItem.class, remap = false)
public abstract class JetpackItemMixin {
    @Inject(method = "activateFlying", at = @At("HEAD"), cancellable = true)
    private void dryguy$keepOtherFlight(ItemStack stack, Player player, boolean jumping, CallbackInfo ci) {
        if (player.getAbilities().mayfly) {
            ci.cancel();
        }
    }

    @Inject(method = "updateFlyingFlag", at = @At("HEAD"), cancellable = true)
    private void dryguy$skipWithoutChange(Player player, CallbackInfo ci) {
        if (!player.getAbilities().flying) {
            ci.cancel();
        }
    }

    @Redirect(method = "appendHoverText", remap = true, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;isClientSide()Z"))
    private boolean dryguy$tooltipWithoutWorld(Level level) {
        return level != null && level.isClientSide();
    }
}
