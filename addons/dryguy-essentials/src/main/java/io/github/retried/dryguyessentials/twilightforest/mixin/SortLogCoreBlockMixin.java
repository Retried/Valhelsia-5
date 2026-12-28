package io.github.retried.dryguyessentials.twilightforest.mixin;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.items.IItemHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import twilightforest.block.SortLogCoreBlock;

/**
 * The sorting core picked slots that do not accept the item, such as a furnace's fuel slot, and then moved nothing.
 * Port of Twilight Forest commit 87dfada32.
 */
@Mixin(SortLogCoreBlock.class)
public abstract class SortLogCoreBlockMixin {
    @Unique
    private ItemStack twilightforestfix$input = ItemStack.EMPTY;
    @Unique
    private ItemStack twilightforestfix$occupied;

    // The first call only simulates taking the item. The second one really takes it.
    @Redirect(method = "performTreeEffect", remap = false, at = @At(value = "INVOKE", ordinal = 0, remap = false,
            target = "Lnet/minecraftforge/items/IItemHandler;extractItem(IIZ)Lnet/minecraft/world/item/ItemStack;"))
    private ItemStack twilightforestfix$rememberInput(IItemHandler input, int slot, int amount, boolean simulate) {
        return this.twilightforestfix$input = input.extractItem(slot, amount, simulate);
    }

    // The first call counts items in the outputs. The second one looks for a slot.
    @Redirect(method = "performTreeEffect", remap = false, at = @At(value = "INVOKE", ordinal = 1, remap = false,
            target = "Lnet/minecraftforge/items/IItemHandler;getStackInSlot(I)Lnet/minecraft/world/item/ItemStack;"))
    private ItemStack twilightforestfix$skipInvalidSlots(IItemHandler output, int slot) {
        if (output.isItemValid(slot, this.twilightforestfix$input)) {
            return output.getStackInSlot(slot);
        }
        // Neither empty nor equal to any real item, so the slot is passed over.
        if (this.twilightforestfix$occupied == null) {
            CompoundTag tag = new CompoundTag();
            tag.putBoolean("twilightforestfix", true);
            this.twilightforestfix$occupied = new ItemStack(Items.BARRIER);
            this.twilightforestfix$occupied.setTag(tag);
        }
        return this.twilightforestfix$occupied;
    }
}
