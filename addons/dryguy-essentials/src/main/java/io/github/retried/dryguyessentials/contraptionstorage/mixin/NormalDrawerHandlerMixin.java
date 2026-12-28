package io.github.retried.dryguyessentials.contraptionstorage.mixin;

import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.ItemHandlerHelper;
import net.smartercontraptionstorage.AddStorage.ItemHandler.DrawersHandlerHelper;
import net.smartercontraptionstorage.AddStorage.ItemHandler.StorageHandlerHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** An almost full drawer reported a wrong remainder when asked how much fits, and changed the stack it was given. */
@Mixin(value = DrawersHandlerHelper.NormalDrawerHandler.class, remap = false)
public abstract class NormalDrawerHandlerMixin extends StorageHandlerHelper.HandlerHelper {
    @Shadow
    @Final
    public int[] count;

    private NormalDrawerHandlerMixin(int size) {
        super(size);
    }

    @Shadow
    public abstract boolean canInsert(int slot, ItemStack stack);

    @Inject(method = "insertItem", at = @At("HEAD"), cancellable = true)
    private void dryguy$insert(int slot, ItemStack stack, boolean simulate, CallbackInfoReturnable<ItemStack> cir) {
        if (!canInsert(slot, stack)) {
            cir.setReturnValue(stack);
            return;
        }
        boolean empty = isItemEmpty(slot);
        int stored = empty ? 0 : count[slot];
        int limit = empty ? dryguy$limitFor(slot, stack) : slotLimits[slot];
        int inserted = Math.min(stack.getCount(), Math.max(0, limit - stored));
        if (!simulate && inserted > 0) {
            if (empty) {
                items[slot] = ItemHandlerHelper.copyStackWithSize(stack, 1);
                slotLimits[slot] = limit;
            }
            count[slot] = stored + inserted;
        }
        cir.setReturnValue(ItemHandlerHelper.copyStackWithSize(stack, stack.getCount() - inserted));
    }

    /** A drawer holds fewer items that stack to 16 or 1. The known limit is for the last item, or for 64 if there was none. */
    @Unique
    private int dryguy$limitFor(int slot, ItemStack stack) {
        if (slotLimits[slot] == Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        int lastStackSize = items[slot].isEmpty() ? 64 : items[slot].getMaxStackSize();
        return (int) ((long) slotLimits[slot] * stack.getMaxStackSize() / lastStackSize);
    }
}
