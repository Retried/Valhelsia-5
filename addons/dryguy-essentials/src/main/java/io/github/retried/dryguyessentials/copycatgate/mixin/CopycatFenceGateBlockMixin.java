package io.github.retried.dryguyessentials.copycatgate.mixin;

import com.hlysine.create_connected.content.copycat.fencegate.CopycatFenceGateBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * With Copycats+ installed, Create: Connected places the gate of that mod instead of its own. That gate cannot hold
 * water, so asking it whether it does crashed the game. Now only the properties that both gates have are copied.
 */
@Mixin(value = CopycatFenceGateBlock.class, remap = false)
public abstract class CopycatFenceGateBlockMixin {
    @Inject(method = "copyState", at = @At("HEAD"), cancellable = true)
    private static void copycatgatefix$skipWater(
            BlockState from, BlockState to, boolean includeWaterlogged, CallbackInfoReturnable<BlockState> cir) {
        if (!to.hasProperty(BlockStateProperties.WATERLOGGED)) {
            cir.setReturnValue(to
                    .setValue(FenceGateBlock.OPEN, from.getValue(FenceGateBlock.OPEN))
                    .setValue(FenceGateBlock.POWERED, from.getValue(FenceGateBlock.POWERED))
                    .setValue(FenceGateBlock.IN_WALL, from.getValue(FenceGateBlock.IN_WALL))
                    .setValue(FenceGateBlock.FACING, from.getValue(FenceGateBlock.FACING)));
        }
    }
}
