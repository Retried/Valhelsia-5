package io.github.retried.dryguyessentials.dynamicmodels.mixin;

import net.minecraft.client.renderer.texture.AtlasSet;
import net.minecraft.client.resources.model.ModelBakery;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ModelBakery.class)
public interface ModelBakeryAccessor {
    /** Set before the first model is baked. */
    @Accessor("atlasSet")
    AtlasSet dryguy$getAtlasSet();
}
