package io.github.retried.dryguyessentials.ferritecore.mixin;

import com.google.common.collect.ImmutableTable;
import java.util.Map;
import malte0811.ferritecore.ducks.FastMapStateHolder;
import malte0811.ferritecore.impl.StateHolderImpl;
import net.minecraft.world.level.block.state.properties.Property;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Blocks and fluids with a single state have no other state to look up, so they need no lookup table. */
@Mixin(value = StateHolderImpl.class, remap = false)
public abstract class StateHolderImplMixin {
    @Inject(method = "populateNeighbors", at = @At("HEAD"), cancellable = true)
    private static <S> void ferritecorefix$skipSingleState(
            Map<Map<Property<?>, Comparable<?>>, S> states, FastMapStateHolder<S> holder, CallbackInfo ci) {
        if (states.size() == 1) {
            holder.setNeighborTable(ImmutableTable.of());
            ci.cancel();
        }
    }
}
