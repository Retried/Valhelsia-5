package io.github.retried.dryguyessentials.holoremote.mixin;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** The method that More Minecarts uses to say "Height limit for building is ..." was removed in Minecraft 1.19.1. */
@Pseudo
@Mixin(targets = "com.alc.moreminecarts.items.HoloRemoteItem", remap = false)
public abstract class HoloRemoteItemMixin {

    @Redirect(
            method = "updatePlacementContext",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerPlayer;m_215098_(Lnet/minecraft/network/chat/Component;Lnet/minecraft/resources/ResourceKey;)V"))
    private void dryguy$showHeightLimit(ServerPlayer player, Component message, ResourceKey<?> chatType) {
        player.sendSystemMessage(message, true);
    }

    /** The type of the message is gone too. It is only passed to the method above, which does not use it. */
    @Redirect(
            method = "updatePlacementContext",
            at = @At(value = "FIELD", target = "Lnet/minecraft/network/chat/ChatType;f_130600_:Lnet/minecraft/resources/ResourceKey;", opcode = Opcodes.GETSTATIC))
    private ResourceKey<?> dryguy$noChatType() {
        return null;
    }
}
