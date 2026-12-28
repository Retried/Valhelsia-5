package io.github.retried.dryguyessentials.mekanism.mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import mekanism.client.render.transmitter.RenderUniversalCable;
import mekanism.common.content.network.EnergyNetwork;
import mekanism.common.tile.transmitter.TileEntityUniversalCable;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.util.profiling.ProfilerFiller;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

/** Skips a cable that lost its network just before it is drawn, for example on a ship. The game used to crash. */
@Mixin(value = RenderUniversalCable.class, remap = false)
public abstract class RenderUniversalCableMixin {
    @Inject(
            method = "render(Lmekanism/common/tile/transmitter/TileEntityUniversalCable;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IILnet/minecraft/util/profiling/ProfilerFiller;)V",
            at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;pushPose()V", ordinal = 0, remap = true),
            locals = LocalCapture.CAPTURE_FAILHARD, cancellable = true)
    private void mekanismfix$skipWithoutNetwork(TileEntityUniversalCable tile, float partialTick, PoseStack matrix,
            MultiBufferSource renderer, int light, int overlayLight, ProfilerFiller profiler, CallbackInfo ci, EnergyNetwork network) {
        if (network == null) {
            ci.cancel();
        }
    }
}
