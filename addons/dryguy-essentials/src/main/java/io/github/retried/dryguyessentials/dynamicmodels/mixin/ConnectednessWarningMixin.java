package io.github.retried.dryguyessentials.dynamicmodels.mixin;

import net.minecraftforge.fml.ModList;
import org.embeddedt.modernfix.forge.init.ModernFixClientForge;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** ModernFix warns at startup that it does not work with Connectedness. With this fix it does. */
@Mixin(value = ModernFixClientForge.class, remap = false)
public abstract class ConnectednessWarningMixin {
    @Redirect(method = "onClientSetup", at = @At(value = "INVOKE", target = "Lnet/minecraftforge/fml/ModList;isLoaded(Ljava/lang/String;)Z"))
    private boolean dryguy$connectednessWorks(ModList mods, String id) {
        return !id.equals("connectedness") && mods.isLoaded(id);
    }
}
