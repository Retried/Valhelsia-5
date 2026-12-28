package io.github.retried.dryguyessentials.everycompat.mixin;

import net.mehvahdjukaar.every_compat.api.CompatModule;
import net.mehvahdjukaar.moonlight.api.set.BlockType;
import net.mehvahdjukaar.moonlight.api.set.leaves.LeavesType;
import net.mehvahdjukaar.moonlight.api.set.wood.WoodType;
import net.minecraft.core.Registry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Every Compat asks this method whether a block already exists and can be skipped. Version 2.5.32 rewrote it and lost
 * two exceptions, so blocks that only share a name with a different block are no longer added.
 */
@Mixin(value = CompatModule.class, remap = false)
public abstract class CompatModuleMixin {

    @Inject(method = "isEntryAlreadyRegistered", at = @At("HEAD"), cancellable = true)
    private void everycompfix$restoreExceptions(String blockId, BlockType type, Registry<?> registry, CallbackInfoReturnable<Boolean> cir) {
        String module = ((CompatModule) (Object) this).shortenedId();

        // "vs" is Valhelsia Structures. Its posts are not the Quark-style posts that many wood mods add themselves.
        if (module.equals("vs") && type instanceof WoodType && !type.isVanilla()
                && !type.getNamespace().equals("valhelsia_structures")) {
            cir.setReturnValue(false);
        }

        // Quark and Woodworks have hedges, carpets and leaf piles for the vanilla mangrove, which is a different tree.
        if (type instanceof LeavesType && type.getId().toString().equals("twilightforest:mangrove")) {
            cir.setReturnValue(false);
        }
    }
}
