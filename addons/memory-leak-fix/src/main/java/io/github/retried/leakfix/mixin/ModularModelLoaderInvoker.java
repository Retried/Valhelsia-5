package io.github.retried.leakfix.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;
import se.mickelus.tetra.client.model.ModularModelLoader;

@Mixin(value = ModularModelLoader.class, remap = false)
public interface ModularModelLoaderInvoker {

    @Invoker(value = "shuffle", remap = false)
    static void leakfix$shuffle() {
        throw new AssertionError();
    }
}
