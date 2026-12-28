package io.github.retried.dryguyessentials.ferritecore.mixin.client;

import it.unimi.dsi.fastutil.HashCommon;
import java.util.function.ToIntFunction;
import malte0811.ferritecore.impl.Deduplicator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/** Many models have almost the same data and got the same hash, which made loading slow. This hash tells them apart. */
@Mixin(value = Deduplicator.class, remap = false)
public abstract class DeduplicatorMixin {
    @ModifyArg(method = "<clinit>", index = 0, at = @At(value = "INVOKE",
            target = "Lmalte0811/ferritecore/hash/LambdaBasedHash;<init>(Ljava/util/function/ToIntFunction;Ljava/util/function/BiPredicate;)V"))
    private static ToIntFunction<int[]> ferritecorefix$betterHash(ToIntFunction<int[]> original) {
        return vertices -> {
            int hash = 0;
            for (int value : vertices) {
                hash = 31 * hash + HashCommon.murmurHash3(value);
            }
            return hash;
        };
    }
}
