package io.github.retried.dryguyessentials.ferritecore.mixin.client;

import io.github.retried.dryguyessentials.ferritecore.SmallFaceLists;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.SimpleBakedModel;
import net.minecraft.core.Direction;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Simple models keep their faces in lists without spare room. */
@Mixin(SimpleBakedModel.class)
public abstract class SimpleBakedModelMixin {
    @Shadow
    @Final
    @Mutable
    protected Map<Direction, List<BakedQuad>> culledFaces;

    @Shadow
    @Final
    @Mutable
    protected List<BakedQuad> unculledFaces;

    // Forge adds a second constructor, both are needed.
    @Inject(method = "/<init>/", at = @At("TAIL"))
    private void ferritecorefix$shrinkFaceLists(CallbackInfo ci) {
        unculledFaces = List.copyOf(unculledFaces);
        culledFaces = SmallFaceLists.shrink(culledFaces);
    }
}
