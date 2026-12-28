package io.github.retried.dryguyessentials.voidstorage.mixin;

import me.duquee.createutilities.CreateUtilities;
import me.duquee.createutilities.blocks.voidtypes.chest.VoidChestContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Items added to an existing stack with a shift-click did not mark the Void Chest as changed, so they were not saved. */
@Mixin(VoidChestContainer.class)
public abstract class VoidChestContainerMixin {
    @Inject(method = "quickMoveStack", at = @At("RETURN"))
    private void dryguy$markChanged(Player player, int index, CallbackInfoReturnable<ItemStack> cir) {
        if (!player.level.isClientSide && CreateUtilities.VOID_CHEST_INVENTORIES_DATA != null) {
            CreateUtilities.VOID_CHEST_INVENTORIES_DATA.setDirty();
        }
    }
}
