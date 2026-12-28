package io.github.retried.dryguyessentials.dreamsdesires.mixin;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import uwu.lopyluna.create_dd.infrastructure.utility.BoreMining;

/**
 * The Excavation Drill looks for the side of the block that the player mines. Blocks without a collision, such as grass,
 * have none, and the missing answer threw an error.
 */
@Mixin(value = BoreMining.class, remap = false)
public abstract class BoreMiningMixin {
    @Inject(method = "getBlocksToBeDestroyed", at = @At("RETURN"), cancellable = true)
    private static void dryguy$mineOneBlock(int range, BlockPos pos, ServerPlayer player,
                                            CallbackInfoReturnable<List<BlockPos>> cir) {
        if (cir.getReturnValue() == null) {
            cir.setReturnValue(List.of());
        }
    }
}
