package io.github.retried.dryguyessentials.dreamsdesires.mixin;

import net.minecraft.client.Minecraft;
import net.minecraftforge.event.TickEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import uwu.lopyluna.create_dd.events.JetpackHandler;

/**
 * The client told the server about the jetpack of every player it could see as if it were its own, so a player without a
 * jetpack nearby switched off yours. In singleplayer the message was also sent twice.
 */
@Mixin(value = JetpackHandler.class, remap = false)
public abstract class JetpackHandlerMixin {
    @Inject(method = "onPlayerTick", at = @At("HEAD"), cancellable = true)
    private static void dryguy$onlyThisPlayer(TickEvent.PlayerTickEvent event, CallbackInfo ci) {
        if (event.player != Minecraft.getInstance().player) {
            ci.cancel();
        }
    }
}
