package io.github.retried.dryguyessentials.memoryleak.mixin;

import io.github.retried.dryguyessentials.memoryleak.ClosedWorld;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.server.ServerLifecycleHooks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ServerLifecycleHooks.class, remap = false)
public abstract class ServerLifecycleHooksMixin {

    /** The world is saved, its levels are closed and all mods have been told. */
    @Inject(method = "handleServerStopped", at = @At("RETURN"), remap = false)
    private static void leakfix$forgetClosedWorld(MinecraftServer server, CallbackInfo ci) {
        ClosedWorld.forget();
    }
}
