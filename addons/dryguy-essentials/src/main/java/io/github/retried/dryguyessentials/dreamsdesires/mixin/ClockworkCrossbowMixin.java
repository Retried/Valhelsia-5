package io.github.retried.dryguyessentials.dreamsdesires.mixin;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import uwu.lopyluna.create_dd.content.items.equipment.clockwork_crossbow.ClockworkCrossbow;

/** The crossbow crashed the game when a mod let it tick for anything but a player. */
@Mixin(ClockworkCrossbow.class)
public abstract class ClockworkCrossbowMixin {
    @Inject(method = "inventoryTick", at = @At("HEAD"), cancellable = true)
    private void dryguy$onlyPlayers(ItemStack stack, Level level, Entity entity, int slot, boolean selected, CallbackInfo ci) {
        if (!(entity instanceof Player)) {
            ci.cancel();
        }
    }
}
