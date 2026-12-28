package io.github.retried.dryguyessentials.soulbound.mixin;

import cofh.ensorcellation.event.SoulboundEvents;
import io.github.retried.dryguyessentials.soulbound.SoulboundItems;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.player.PlayerEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Ensorcellation put soulbound items back in the inventory of the dead player, where they could be taken twice. */
@Mixin(value = SoulboundEvents.class, remap = false)
public class SoulboundEventsMixin {
    @Redirect(
            method = "handlePlayerDropsEvent",
            at = @At(
                    value = "INVOKE",
                    target = "Lcofh/lib/util/Utils;addToPlayerInventory(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)Z"))
    private static boolean dryguy$storeOutsideInventory(Player player, ItemStack stack) {
        return SoulboundItems.store(player, stack);
    }

    @Inject(method = "handlePlayerCloneEvent", at = @At("HEAD"))
    private static void dryguy$restore(PlayerEvent.Clone event, CallbackInfo ci) {
        if (event.isWasDeath()) {
            SoulboundItems.restore(event.getOriginal(), event.getEntity());
        }
    }
}
