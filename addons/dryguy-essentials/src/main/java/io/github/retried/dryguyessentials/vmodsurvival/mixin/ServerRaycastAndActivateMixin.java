package io.github.retried.dryguyessentials.vmodsurvival.mixin;

import io.github.retried.dryguyessentials.vmodsurvival.ToolgunRules;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.spaceeye.vmod.toolgun.modes.BaseMode;
import net.spaceeye.vmod.toolgun.modes.util.ServerRaycastAndActivateKt;
import net.spaceeye.vmod.utils.RaycastFunctions.RaycastResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** Every click with the toolgun goes through this method, after VMod checks the player's permission and finds the clicked block. */
@Mixin(value = ServerRaycastAndActivateKt.class, remap = false)
public class ServerRaycastAndActivateMixin {

    @Redirect(method = "serverRaycastAndActivate$lambda$3", at = @At(value = "INVOKE",
            target = "Lkotlin/jvm/functions/Function4;invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"))
    private static Object dryguy$checkRules(Function4<Object, Object, Object, Object, Object> action,
            Object mode, Object level, Object player, Object clicked) {
        if (ToolgunRules.allow((BaseMode) mode, (ServerLevel) level, (ServerPlayer) player, (RaycastResult) clicked)) {
            return action.invoke(mode, level, player, clicked);
        }
        return Unit.INSTANCE;
    }
}
