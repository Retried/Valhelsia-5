package io.github.retried.dryguyessentials.requester.mixin;

import com.almostreliable.merequester.requester.status.MissingState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value = MissingState.class, remap = false)
public interface MissingStateInvoker {
    @Invoker("<init>")
    static MissingState dryguy$create() {
        throw new AssertionError();
    }
}
