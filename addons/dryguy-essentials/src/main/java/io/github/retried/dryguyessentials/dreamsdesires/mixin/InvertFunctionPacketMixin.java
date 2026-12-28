package io.github.retried.dryguyessentials.dreamsdesires.mixin;

import io.github.retried.dryguyessentials.dreamsdesires.InvertedTools;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import uwu.lopyluna.create_dd.content.items.equipment.InvertFunctionPacket;

/** The packet was empty and read the client config on the server. Now it carries the options of the player. */
@Mixin(value = InvertFunctionPacket.class, remap = false)
public abstract class InvertFunctionPacketMixin {
    @Unique
    private InvertedTools.Options dryguy$options;

    @Inject(method = "<init>(Lnet/minecraft/network/FriendlyByteBuf;)V", at = @At("RETURN"))
    private void dryguy$read(FriendlyByteBuf buffer, CallbackInfo ci) {
        dryguy$options = new InvertedTools.Options(buffer.readBoolean(), buffer.readBoolean());
    }

    @Inject(method = "write", at = @At("HEAD"))
    private void dryguy$write(FriendlyByteBuf buffer, CallbackInfo ci) {
        InvertedTools.Options options = InvertedTools.ofThisClient();
        buffer.writeBoolean(options.drill());
        buffer.writeBoolean(options.saw());
    }

    @Inject(method = "handle", at = @At("HEAD"), cancellable = true)
    private void dryguy$handle(NetworkEvent.Context context, CallbackInfoReturnable<Boolean> cir) {
        ServerPlayer player = context.getSender();
        if (context.getDirection() == NetworkDirection.PLAY_TO_SERVER && player != null && dryguy$options != null) {
            context.enqueueWork(() -> InvertedTools.set(player, dryguy$options));
        }
        cir.setReturnValue(true);
    }
}
