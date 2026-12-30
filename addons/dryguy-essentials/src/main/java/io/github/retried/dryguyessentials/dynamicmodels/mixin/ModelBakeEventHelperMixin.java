package io.github.retried.dryguyessentials.dynamicmodels.mixin;

import io.github.retried.dryguyessentials.dynamicmodels.ModelsOfMod;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.resources.ResourceLocation;
import org.embeddedt.modernfix.forge.dynresources.ModelBakeEventHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = ModelBakeEventHelper.class, remap = false)
public abstract class ModelBakeEventHelperMixin {
    @Shadow
    @Final
    private Map<ResourceLocation, BakedModel> modelRegistry;

    @Shadow
    @Final
    private Set<ResourceLocation> topLevelModelLocations;

    @Inject(method = "wrapRegistry", at = @At("HEAD"), cancellable = true)
    private void dryguy$listModelsOfMod(String mod, CallbackInfoReturnable<Map<ResourceLocation, BakedModel>> cir) {
        if (ModelsOfMod.MODS.contains(mod)) {
            Set<ResourceLocation> locations = new HashSet<>();
            for (ResourceLocation location : topLevelModelLocations) {
                if (location.getNamespace().equals(mod)) {
                    locations.add(location);
                }
            }
            cir.setReturnValue(new ModelsOfMod(modelRegistry, locations));
        }
    }
}
