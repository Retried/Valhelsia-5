package io.github.retried.dryguyessentials.contraptionstorage.mixin;

import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerGroup;
import com.jaquadro.minecraft.storagedrawers.block.tile.BlockEntityDrawers;
import com.jaquadro.minecraft.storagedrawers.block.tile.BlockEntityDrawersStandard;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.items.ItemStackHandler;
import net.smartercontraptionstorage.AddStorage.ItemHandler.DrawersHandlerHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * The amount was set before the item. A drawer without an item ignores the amount, so everything that a contraption put
 * into an empty drawer was lost. Now the amount is set again when the item and the upgrades are in place.
 */
@Mixin(value = DrawersHandlerHelper.class, remap = false)
public abstract class DrawersHandlerHelperMixin {
    @Inject(method = "addStorageToWorld", at = @At("TAIL"))
    private void dryguy$setAmounts(BlockEntity entity, ItemStackHandler handler, CallbackInfo ci) {
        // Compacting drawers share one amount between their slots and set it on their own.
        if (entity instanceof BlockEntityDrawersStandard) {
            IDrawerGroup group = ((BlockEntityDrawers) entity).getGroup();
            for (int slot = 0; slot < handler.getSlots(); slot++) {
                group.getDrawer(slot).setStoredItemCount(handler.getStackInSlot(slot).getCount());
            }
        }
    }
}
