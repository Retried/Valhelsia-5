package io.github.retried.dryguyessentials.ferritecore.mixin.client;

import io.github.retried.dryguyessentials.ferritecore.IdentityKeyPair;
import malte0811.ferritecore.impl.KeyValueConditionImpl;
import org.apache.commons.lang3.tuple.Pair;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * Models of two blocks shared a condition when their properties only looked the same. Minecraft tells properties apart
 * by the object, so the same is done here.
 */
@Mixin(value = KeyValueConditionImpl.class, remap = false)
public abstract class KeyValueConditionImplMixin {
    @Redirect(method = "getBlockStatePredicate", at = @At(value = "INVOKE",
            target = "Lorg/apache/commons/lang3/tuple/Pair;of(Ljava/lang/Object;Ljava/lang/Object;)Lorg/apache/commons/lang3/tuple/Pair;"))
    private static Pair<Object, Object> ferritecorefix$compareByObject(Object property, Object value) {
        return new IdentityKeyPair<>(property, value);
    }
}
