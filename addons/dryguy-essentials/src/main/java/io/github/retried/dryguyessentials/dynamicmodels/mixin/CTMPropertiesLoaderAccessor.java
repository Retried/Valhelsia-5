package io.github.retried.dryguyessentials.dynamicmodels.mixin;

import java.util.List;
import me.pepperbell.continuity.client.resource.CTMLoadingContainer;
import me.pepperbell.continuity.client.resource.CTMPropertiesLoader;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = CTMPropertiesLoader.class, remap = false)
public interface CTMPropertiesLoaderAccessor {
    @Accessor("AFFECTS_BLOCK")
    static List<CTMLoadingContainer<?>> dryguy$getBlockRules() {
        throw new AssertionError();
    }

    @Accessor("IGNORES_BLOCK")
    static List<CTMLoadingContainer<?>> dryguy$getTextureRules() {
        throw new AssertionError();
    }
}
