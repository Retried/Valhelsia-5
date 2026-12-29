package io.github.retried.dryguyessentials.vmodsurvival.mixin;

import net.minecraft.server.level.ServerPlayer;
import net.spaceeye.vmod.toolgun.PlayerAccessManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Every use of the toolgun asks for a permission here, also undoing the last connection. Outside creative mode nobody has any, not even operators. */
@Mixin(value = PlayerAccessManager.class, remap = false)
public class PlayerAccessManagerMixin {

    @Inject(method = "hasPermission", at = @At("HEAD"), cancellable = true)
    private void dryguy$onlyInCreative(ServerPlayer player, String permission, CallbackInfoReturnable<Boolean> callback) {
        if (!player.isCreative()) {
            callback.setReturnValue(false);
        }
    }
}
