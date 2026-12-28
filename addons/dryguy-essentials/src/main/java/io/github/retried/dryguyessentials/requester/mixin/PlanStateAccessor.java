package io.github.retried.dryguyessentials.requester.mixin;

import appeng.api.networking.crafting.ICraftingPlan;
import com.almostreliable.merequester.requester.status.PlanState;
import java.util.concurrent.Future;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = PlanState.class, remap = false)
public interface PlanStateAccessor {
    @Accessor("future")
    Future<ICraftingPlan> dryguy$getFuture();
}
