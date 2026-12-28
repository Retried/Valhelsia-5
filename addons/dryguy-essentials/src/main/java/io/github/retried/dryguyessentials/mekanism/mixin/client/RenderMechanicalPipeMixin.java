package io.github.retried.dryguyessentials.mekanism.mixin.client;

import mekanism.client.render.transmitter.RenderMechanicalPipe;
import mekanism.common.content.network.FluidNetwork;
import net.minecraftforge.fluids.FluidStack;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** Like RenderUniversalCableMixin. A pipe without fluid is not drawn, so a pipe without a network counts as empty. */
@Mixin(value = RenderMechanicalPipe.class, remap = false)
public abstract class RenderMechanicalPipeMixin {
    @Redirect(
            method = "render(Lmekanism/common/tile/transmitter/TileEntityMechanicalPipe;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IILnet/minecraft/util/profiling/ProfilerFiller;)V",
            at = @At(value = "FIELD", opcode = Opcodes.GETFIELD,
                    target = "Lmekanism/common/content/network/FluidNetwork;lastFluid:Lnet/minecraftforge/fluids/FluidStack;"))
    private FluidStack mekanismfix$emptyWithoutNetwork(FluidNetwork network) {
        return network == null ? FluidStack.EMPTY : network.lastFluid;
    }
}
