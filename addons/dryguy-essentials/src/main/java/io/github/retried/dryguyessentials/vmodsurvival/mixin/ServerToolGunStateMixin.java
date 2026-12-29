package io.github.retried.dryguyessentials.vmodsurvival.mixin;

import kotlin.jvm.functions.Function0;
import net.minecraft.server.level.ServerPlayer;
import net.spaceeye.vmod.toolgun.ServerToolGunState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Tells the player why the click did nothing. VMod would only say that they have no permission. */
@Mixin(value = ServerToolGunState.class, remap = false)
public class ServerToolGunStateMixin {

    @Inject(method = "verifyPlayerAccessLevel(Lnet/minecraft/server/level/ServerPlayer;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V",
            at = @At("HEAD"), cancellable = true)
    private void dryguy$explainCreativeOnly(ServerPlayer player, String permission, Function0<?> action, CallbackInfo callback) {
        if (!player.isCreative()) {
            ((ServerToolGunState) (Object) this).sendErrorTo(player, "dryguy_essentials.toolgun.creative_only", true, false);
            callback.cancel();
        }
    }
}
