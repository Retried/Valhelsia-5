package io.github.retried.dryguyessentials.dynamicmodels.mixin;

import com.google.gson.JsonElement;
import io.github.retried.dryguyessentials.dynamicmodels.ConnectedTextures;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.client.renderer.block.model.BlockModel;
import net.minecraft.client.resources.model.Material;
import net.minecraft.client.resources.model.UnbakedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.resources.ResourceManager;
import org.embeddedt.modernfix.dynamicresources.ModelBakeryHelpers;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ModelBakeryHelpers.class, remap = false)
public abstract class ModelBakeryHelpersMixin {
    @Inject(method = "gatherModelMaterials", at = @At("RETURN"))
    private static void dryguy$addConnectedTextures(ResourceManager manager, Predicate<PackResources> isTrustedPack,
            Set<Material> materials, Set<ResourceLocation> blockStateFiles, Set<ResourceLocation> modelFiles, UnbakedModel missingModel,
            Function<JsonElement, BlockModel> modelDeserializer, Function<ResourceLocation, UnbakedModel> bakeryModelGetter,
            CallbackInfo ci) {
        ConnectedTextures.addTextures(materials);
    }
}
