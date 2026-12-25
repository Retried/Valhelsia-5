package io.github.retried.leakfix.mixin;

import io.github.retried.leakfix.WheelModelCache;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraftforge.fml.ModList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Tetra keeps its item models in a static list and swaps the list in a reload listener that never runs. After a
 * resource reload the previous models stay in memory together with every block and item model of the game. Eureka
 * keeps the models of the first load, see WheelModelCache.
 */
@Mixin(value = ModelManager.class, remap = false)
public abstract class ModelManagerMixin {

    /** ModelManager.apply: the new models are ready, so the previous ones can go. */
    @Inject(
            method = "m_5787_(Lnet/minecraft/client/resources/model/ModelBakery;Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/util/profiling/ProfilerFiller;)V",
            at = @At("RETURN"),
            remap = false
    )
    private void leakfix$forgetOldModels(
            ModelBakery bakery, ResourceManager resources, ProfilerFiller profiler, CallbackInfo ci) {
        if (ModList.get().isLoaded("tetra")) {
            ModularModelLoaderInvoker.leakfix$shuffle();
        }
        if (ModList.get().isLoaded("vs_eureka")) {
            WheelModelCache.resolve();
        }
    }
}
