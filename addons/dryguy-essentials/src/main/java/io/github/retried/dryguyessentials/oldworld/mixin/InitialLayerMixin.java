package io.github.retried.dryguyessentials.oldworld.mixin;

import io.github.retried.dryguyessentials.oldworld.BiomeLayout;
import java.util.List;
import net.minecraftforge.server.ServerLifecycleHooks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import terrablender.api.Region;
import terrablender.api.RegionType;
import terrablender.api.Regions;
import terrablender.worldgen.noise.InitialLayer;

@Mixin(value = InitialLayer.class, remap = false)
public abstract class InitialLayerMixin {

    @Redirect(method = "<init>", at = @At(value = "INVOKE",
            target = "Lterrablender/api/Regions;get(Lterrablender/api/RegionType;)Ljava/util/List;"))
    private List<Region> oldworldfix$drawFromOldRegions(RegionType type) {
        return BiomeLayout.withoutNewRegions(ServerLifecycleHooks.getCurrentServer(), Regions.get(type));
    }
}
