package io.github.retried.dryguyessentials.mekanism.mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import mekanism.client.render.transmitter.RenderPressurizedTube;
import mekanism.common.content.network.BoxedChemicalNetwork;
import mekanism.common.tile.transmitter.TileEntityPressurizedTube;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.util.profiling.ProfilerFiller;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

/** Skips a tube that lost its network just before it is drawn, for example on a ship. The game used to crash. */
@Mixin(value = RenderPressurizedTube.class, remap = false)
public abstract class RenderPressurizedTubeMixin {
    @Inject(
            method = "render(Lmekanism/common/tile/transmitter/TileEntityPressurizedTube;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IILnet/minecraft/util/profiling/ProfilerFiller;)V",
            at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;pushPose()V", ordinal = 0, remap = true),
            locals = LocalCapture.CAPTURE_FAILHARD, cancellable = true)
    private void mekanismfix$skipWithoutNetwork(TileEntityPressurizedTube tile, float partialTick, PoseStack matrix,
            MultiBufferSource renderer, int light, int overlayLight, ProfilerFiller profiler, CallbackInfo ci, BoxedChemicalNetwork network) {
        if (network == null) {
            ci.cancel();
        }
    }
}
