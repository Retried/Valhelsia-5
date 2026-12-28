package io.github.retried.dryguyessentials.wirelessterminal.mixin;

import de.mari_023.ae2wtlib.AE2wtlibForge;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Restocking keeps half a stack in the hand. For an item that does not stack, half a stack is 0, so the used item was
 * moved to the ME system. After a drink or a stew that item is a copy made before use, so it came back for free.
 */
@Mixin(value = AE2wtlibForge.class, remap = false)
public class AE2wtlibForgeMixin {
    @Inject(
            method = "restock(Lnet/minecraft/server/level/ServerPlayer;Lnet/minecraft/world/item/ItemStack;I)Z",
            at = @At("HEAD"),
            cancellable = true)
    private static void dryguy$skipUnstackable(
            ServerPlayer player, ItemStack item, int count, CallbackInfoReturnable<Boolean> cir) {
        if (item.getMaxStackSize() < 2) {
            cir.setReturnValue(true);
        }
    }

    /** Using the last item can leave another one, such as a bowl. It must not be replaced or counted as the used one. */
    @Inject(
            method = "handle(Lnet/minecraftforge/event/entity/living/LivingEntityUseItemEvent$Finish;)V",
            at = @At("HEAD"),
            cancellable = true)
    private static void dryguy$keepRemainder(LivingEntityUseItemEvent.Finish event, CallbackInfo ci) {
        ItemStack result = event.getResultStack();
        if (!result.isEmpty() && !ItemStack.isSameItemSameTags(result, event.getItem())) {
            ci.cancel();
        }
    }
}
