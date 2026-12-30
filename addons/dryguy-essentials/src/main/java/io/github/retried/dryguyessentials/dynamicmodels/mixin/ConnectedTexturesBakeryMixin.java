package io.github.retried.dryguyessentials.dynamicmodels.mixin;

import com.mojang.datafixers.util.Pair;
import io.github.retried.dryguyessentials.dynamicmodels.ConnectedTextures;
import java.util.Map;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Runs before the mixin of Connectedness, which clears the rules at the same place. */
@Mixin(value = ModelBakery.class, priority = 900)
public abstract class ConnectedTexturesBakeryMixin implements ConnectedTextures.Holder {
    @Shadow
    private Map<ResourceLocation, Pair<TextureAtlas, TextureAtlas.Preparations>> atlasPreparations;

    @Unique
    private ConnectedTextures dryguy$connectedTextures;

    @Inject(method = "<init>(Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/client/color/block/BlockColors;Lnet/minecraft/util/profiling/ProfilerFiller;I)V",
            at = @At("TAIL"))
    private void dryguy$keepRules(CallbackInfo ci) {
        dryguy$connectedTextures = new ConnectedTextures(atlasPreparations);
    }

    @Override
    public ConnectedTextures dryguy$getConnectedTextures() {
        return dryguy$connectedTextures;
    }
}
