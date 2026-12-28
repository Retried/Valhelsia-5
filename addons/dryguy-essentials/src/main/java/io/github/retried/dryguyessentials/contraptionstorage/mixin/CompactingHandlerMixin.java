package io.github.retried.dryguyessentials.contraptionstorage.mixin;

import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.ItemHandlerHelper;
import net.smartercontraptionstorage.AddStorage.ItemHandler.CompactingHandlerHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;

/** A compacting drawer on a contraption held one stack of its smallest item instead of its real capacity. */
@Mixin(value = CompactingHandlerHelper.CompactingHandler.class, remap = false)
public abstract class CompactingHandlerMixin {
    @Redirect(
            method = "<init>(Lcom/jaquadro/minecraft/storagedrawers/api/storage/IDrawerGroup;Lcom/jaquadro/minecraft/storagedrawers/block/tile/tiledata/UpgradeData;)V",
            at = @At(value = "INVOKE", target = "Lcom/jaquadro/minecraft/storagedrawers/api/storage/IDrawer;getStoredItemStackSize()I"))
    private int dryguy$realCapacity(IDrawer drawer) {
        return drawer.getMaxCapacity();
    }

    /** The code below shrinks the stack, even when it only checks how much fits. */
    @ModifyVariable(method = "insertItem", at = @At("HEAD"), argsOnly = true)
    private ItemStack dryguy$keepGivenStack(ItemStack stack) {
        return ItemHandlerHelper.copyStackWithSize(stack, stack.getCount());
    }
}
